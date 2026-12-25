(ns clj-k8s.resources-test
  "Lifecycle of the resources on a running cluster. Nothing is really started: workloads
   have no replica or cannot be scheduled."
  (:require [clj-k8s.api :as k]
            [clojure.test :refer :all]
            [test-helper :refer :all])
  (:import (clojure.lang ExceptionInfo)
           (java.util UUID)))

(use-fixtures
  :each
  with-client
  with-namespace
  with-namespaced-client)

(def labels {:app "test"})

(def pod-spec
  {:nodeSelector {:clj-k8s-test "no-such-node"}
   :containers   [{:name "main" :image "alpine" :command ["true"]}]})

(def template {:metadata {:labels labels} :spec pod-spec})

(defn- update-with
  "Updates the resource, again if a controller changed it in the meantime"
  [get-fn update-fn n f]
  (loop [retries 5]
    (let [result (try
                   (update-fn *client* (f (get-fn *client* n)))
                   (catch ExceptionInfo e
                     (if (and (pos? retries) (= 409 (:status (ex-data e))))
                       ::conflict
                       (throw e))))]
      (if (= ::conflict result)
        (recur (dec retries))
        result))))

(defn- check-update-and-patch
  [n get-fn update-fn patch-fn]
  (testing "update"
    (is (= "yes" (-> (update-with get-fn update-fn n #(assoc-in % [:metadata :labels :updated] "yes"))
                     (get-in [:metadata :labels :updated])))))
  (testing "patch"
    (is (= {:updated "yes" :patched "yes"}
           (-> (patch-fn *client* n {:metadata {:labels {:patched "yes"}}})
               (get-in [:metadata :labels])
               (select-keys [:updated :patched]))))))

(defn- check-lifecycle
  [manifest {:keys [list-fn get-fn create-fn update-fn patch-fn delete-fn]}]
  (let [n (get-in manifest [:metadata :name])]
    (testing "missing"
      (is (nil? (get-fn *client* n)))
      (is (nil? (delete-fn *client* n))))
    (testing "create"
      (is (= n (get-in (create-fn *client* manifest) [:metadata :name]))))
    (testing "get and list"
      (is (= n (get-in (get-fn *client* n) [:metadata :name])))
      (is (some #{n} (map #(get-in % [:metadata :name]) (list-fn *client*)))))
    (check-update-and-patch n get-fn update-fn patch-fn)
    (testing "delete"
      (is (some? (delete-fn *client* n)))
      (is (wait-for (nil? (get-fn *client* n)) :timeout 30)))))

(defmacro ^:private lifecycle
  "Checks every function of a resource"
  [kind plural manifest & {:keys [create]}]
  (let [f #(symbol "clj-k8s.api" (str % "-" kind))]
    `(testing ~kind
       (check-lifecycle (assoc-in ~manifest [:metadata :name] ~(str "test-" kind))
                        {:list-fn   ~(symbol "clj-k8s.api" (str "list-" plural))
                         :get-fn    ~(f "get")
                         :create-fn ~(or create (f "create"))
                         :update-fn ~(f "update")
                         :patch-fn  ~(f "patch")
                         :delete-fn ~(f "delete")}))))

(deftest core-resources-test
  (lifecycle "pod" "pods" {:spec pod-spec})
  (lifecycle "service" "services" {:spec {:selector labels :ports [{:port 80}]}})
  (lifecycle "endpoints" "endpoints" {:subsets [{:addresses [{:ip "10.1.2.3"}] :ports [{:port 80}]}]})
  (lifecycle "config-map" "config-maps" {:data {:a "1"}})
  (lifecycle "secret" "secrets" {:stringData {:a "1"}})
  (lifecycle "service-account" "service-accounts" {})
  (lifecycle "resource-quota" "resource-quotas" {:spec {:hard {:configmaps "100"}}})
  (lifecycle "limit-range" "limit-ranges" {:spec {:limits [{:type "Container" :max {:memory "1Gi"}}]}})
  ;; Without storage class, no volume is provisioned
  (lifecycle "persistent-volume-claim" "persistent-volume-claims"
             {:spec {:storageClassName ""
                     :accessModes      ["ReadWriteOnce"]
                     :resources        {:requests {:storage "1Mi"}}}}))

(deftest workload-resources-test
  (lifecycle "deployment" "deployments"
             {:spec {:replicas 0 :selector {:matchLabels labels} :template template}})
  (lifecycle "replica-set" "replica-sets"
             {:spec {:replicas 0 :selector {:matchLabels labels} :template template}})
  (lifecycle "stateful-set" "stateful-sets"
             {:spec {:replicas 0 :serviceName "test" :selector {:matchLabels labels} :template template}})
  (lifecycle "daemon-set" "daemon-sets"
             {:spec {:selector {:matchLabels labels} :template template}})
  (let [job-spec {:suspend true :template (assoc-in template [:spec :restartPolicy] "Never")}]
    (lifecycle "job" "jobs" {:spec job-spec} :create k/submit-job)
    (lifecycle "cron-job" "cron-jobs"
               {:spec {:suspend true :schedule "0 0 1 1 *" :jobTemplate {:spec job-spec}}}))
  (lifecycle "ingress" "ingresses"
             {:spec {:defaultBackend {:service {:name "test" :port {:number 80}}}}}))

(deftest cluster-resources-test
  (testing "persistent volume"
    (let [n (str "clj-k8s-test-" (UUID/randomUUID))]
      (try
        (check-lifecycle {:metadata {:name n}
                          :spec     {:storageClassName "clj-k8s-test"
                                     :capacity         {:storage "1Mi"}
                                     :accessModes      ["ReadWriteOnce"]
                                     :hostPath         {:path "/tmp/clj-k8s-test"}}}
                         {:list-fn   k/list-persistent-volumes
                          :get-fn    k/get-persistent-volume
                          :create-fn k/create-persistent-volume
                          :update-fn k/update-persistent-volume
                          :patch-fn  k/patch-persistent-volume
                          :delete-fn k/delete-persistent-volume})
        (finally
          (k/delete-persistent-volume *client* n)))))

  (testing "namespace"
    (is (some #{*namespace*} (map #(get-in % [:metadata :name]) (k/list-namespaces *client*))))
    (check-update-and-patch *namespace* k/get-namespace k/update-namespace k/patch-namespace))

  (testing "nodes are readable"
    (let [n (get-in (first (k/list-nodes *client*)) [:metadata :name])]
      (is (= n (get-in (k/get-node *client* n) [:metadata :name])))
      (is (nil? (k/get-node *client* "no-such-node"))))))

(deftest events-test
  (k/create-pod *client* {:metadata {:name "test-events"} :spec pod-spec})
  (let [n (get-in (wait-for (first (k/list-events *client*))) [:metadata :name])]
    (is (some? n))
    (is (= n (get-in (k/get-event *client* n) [:metadata :name])))))

(deftest patch-types-test
  (k/create-config-map *client* {:metadata {:name "test"} :data {:a "1" :b "2"}})
  (let [patch (fn [& args] (:data (apply k/patch-config-map *client* "test" args)))]
    (is (= {:a "1" :b "2" :c "3"} (patch {:data {:c "3"}})))
    (is (= {:b "2" :c "3"} (patch {:data {:a nil}} {:patch-type :merge})))
    (is (= {:c "3"} (patch [{:op "remove" :path "/data/b"}] {:patch-type :json})))
    (is (= {:c "3" :d "4"} (patch {:apiVersion "v1" :kind "ConfigMap" :data {:d "4"}}
                                  {:patch-type :apply :field-manager "clj-k8s-test"}))))

  (testing "Lists are merged by strategic patches, and replaced by merge patches"
    (k/create-deployment *client* {:metadata {:name "test"}
                                   :spec     {:replicas 0 :selector {:matchLabels labels} :template template}})
    (let [patch   {:spec {:template {:spec {:containers [{:name "main" :image "busybox"}]}}}}
          command #(-> (k/patch-deployment *client* "test" patch %)
                       (get-in [:spec :template :spec :containers 0])
                       (select-keys [:image :command]))]
      (is (= {:image "busybox" :command ["true"]} (command {})))
      (is (= {:image "busybox"} (command {:patch-type :merge}))))))

(deftest pagination-test
  (doseq [n ["a" "b"]]
    (k/create-config-map *client* {:metadata {:name n :labels labels}}))
  (let [opts   {:limit 1 :label-selector labels}
        page-1 (k/list-config-maps *client* opts)
        page-2 (k/list-config-maps *client* (assoc opts :continue (:continue (meta page-1))))]
    (is (= [["a"] ["b"]] (map (partial map #(get-in % [:metadata :name])) [page-1 page-2])))))
