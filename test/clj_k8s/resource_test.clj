(ns clj-k8s.resource-test
  "Tests that do not need a running cluster: API stubs are redefined."
  (:require [clj-http.client :as http]
            [clj-k8s.api :as k]
            [clj-k8s.resource :as r]
            [clojure.test :refer :all]
            [kubernetes.api.apps-v- :as ka]
            [kubernetes.api.batch-v- :as kb]
            [kubernetes.api.core-v- :as kc])
  (:import (clojure.lang ExceptionInfo)))

(def spec {:base-url "https://localhost:8443" :auths {} :namespace "foo"})

(def ^:private all-verbs #{:list :get :create :update :patch :delete})

(def ^:private functions
  "Verbs of every resource, by singular and plural names"
  {["namespace" "namespaces"]                             all-verbs
   ["pod" "pods"]                                         all-verbs
   ["endpoints" "endpoints"]                              all-verbs
   ["service" "services"]                                 all-verbs
   ["config-map" "config-maps"]                           all-verbs
   ["secret" "secrets"]                                   all-verbs
   ["service-account" "service-accounts"]                 all-verbs
   ["persistent-volume-claim" "persistent-volume-claims"] all-verbs
   ["persistent-volume" "persistent-volumes"]             all-verbs
   ["resource-quota" "resource-quotas"]                   all-verbs
   ["limit-range" "limit-ranges"]                         all-verbs
   ["node" "nodes"]                                       (disj all-verbs :create)
   ["event" "events"]                                     #{:list :get}
   ["deployment" "deployments"]                           all-verbs
   ["stateful-set" "stateful-sets"]                       all-verbs
   ["daemon-set" "daemon-sets"]                           all-verbs
   ["replica-set" "replica-sets"]                         all-verbs
   ["job" "jobs"]                                         all-verbs
   ["cron-job" "cron-jobs"]                               all-verbs
   ["ingress" "ingresses"]                                all-verbs})

(deftest functions-test
  (doseq [[[singular plural] verbs] functions
          verb                      all-verbs
          :let [f (str (name verb) "-" (if (= :list verb) plural singular))
                v (ns-resolve 'clj-k8s.api (symbol f))]]
    (if (verbs verb)
      (is (and v (:doc (meta v)) (:arglists (meta v)) (:added (meta v))) f)
      (is (nil? v) f))))

(defn- stub [& args] (vec args))
(defn- not-found [& _] (throw (ex-info "404" {:status 404})))

(deftest namespaced-resource-test
  (with-redefs [ka/read-apps-v1-namespaced-deployment            stub
                ka/create-apps-v1-namespaced-deployment          stub
                ka/replace-apps-v1-namespaced-deployment         stub
                ka/patch-apps-v1-namespaced-deployment           stub
                ka/delete-apps-v1-namespaced-deployment          stub
                ka/list-apps-v1-namespaced-deployment            (fn [& args] {:items [args] :metadata {:continue "c"}})
                ka/list-apps-v1-deployment-for-all-namespaces    (fn [& _] {:items [:all]})]
    (let [manifest {:metadata {:name "web"}}
          in-baz   (assoc-in manifest [:metadata :namespace] "baz")
          bar      {:namespace "bar"}]
      (testing "Arguments are given to the stubs, in the namespace of the client"
        (is (= ["web" "foo" {}] (k/get-deployment spec "web")))
        (is (= ["web" "foo" {}] (k/delete-deployment spec "web")))
        (is (= ["web" "foo" {:a 1} {}] (k/patch-deployment spec "web" {:a 1})))
        (is (= ["foo" manifest {}] (k/create-deployment spec manifest)))
        (is (= ["web" "foo" manifest {}] (k/update-deployment spec manifest)))
        (is (= [["foo" {:label-selector "a=b"}]]
               (k/list-deployments spec {:label-selector {:a "b"}}))))

      (testing "Namespace of the manifest is used"
        (is (= "baz" (first (k/create-deployment spec in-baz))))
        (is (= "baz" (second (k/update-deployment spec in-baz)))))

      (testing "Namespace of the options wins"
        (is (= "bar" (second (k/get-deployment spec "web" bar))))
        (is (= "bar" (second (k/delete-deployment spec "web" bar))))
        (is (= "bar" (second (k/patch-deployment spec "web" {} bar))))
        (is (= "bar" (first (k/create-deployment spec in-baz bar))))
        (is (= "bar" (second (k/update-deployment spec in-baz bar))))
        (is (= "bar" (ffirst (k/list-deployments spec bar)))))

      (testing "Lists"
        (is (= "c" (:continue (meta (k/list-deployments spec)))))
        (is (= [:all] (k/list-deployments spec {:all-namespaces true})))
        (is (thrown? IllegalArgumentException (k/list-deployments spec {:watch true}))))

      (testing "Updates need a name"
        (is (thrown-with-msg? IllegalArgumentException #"no name" (k/update-deployment spec {})))))))

(deftest cluster-resource-test
  (with-redefs [kc/read-core-v1-persistent-volume    stub
                kc/create-core-v1-persistent-volume  stub
                kc/replace-core-v1-persistent-volume stub
                kc/patch-core-v1-persistent-volume   stub
                kc/delete-core-v1-persistent-volume  stub
                kc/list-core-v1-persistent-volume    (fn [& args] {:items [(count args)]})]
    (let [manifest {:metadata {:name "pv"}}]
      (is (= ["pv" {}] (k/get-persistent-volume spec "pv")))
      (is (= ["pv" {}] (k/delete-persistent-volume spec "pv")))
      (is (= ["pv" {:a 1} {}] (k/patch-persistent-volume spec "pv" {:a 1})))
      (is (= [manifest {}] (k/create-persistent-volume spec manifest)))
      (is (= ["pv" manifest {}] (k/update-persistent-volume spec manifest)))
      (is (= [1] (k/list-persistent-volumes spec))))))

(deftest not-found-test
  (with-redefs [kc/read-core-v1-namespaced-secret    not-found
                kc/delete-core-v1-namespaced-secret  not-found
                kc/create-core-v1-namespaced-secret  not-found
                kc/replace-core-v1-namespaced-secret not-found
                kc/patch-core-v1-namespaced-secret   not-found]
    (is (nil? (k/get-secret spec "s")))
    (is (nil? (k/delete-secret spec "s")))
    (is (thrown? ExceptionInfo (k/create-secret spec {})))
    (is (thrown? ExceptionInfo (k/update-secret spec {:metadata {:name "s"}})))
    (is (thrown? ExceptionInfo (k/patch-secret spec "s" {})))))

(deftest patch-type-test
  (let [request (atom nil)]
    (with-redefs [http/request (fn [r] (reset! request r) {:status 200 :body "{}"})]
      (doseq [[opts mime] {{}                                         "application/strategic-merge-patch+json"
                           {:patch-type :strategic}                   "application/strategic-merge-patch+json"
                           {:patch-type :merge}                       "application/merge-patch+json"
                           {:patch-type :json}                        "application/json-patch+json"
                           {:patch-type :apply :field-manager "test"} "application/apply-patch+yaml"}]
        (k/patch-config-map spec "c" {:data {:a "1"}} opts)
        (is (= mime (:content-type @request)))
        (is (= "{\"data\":{\"a\":\"1\"}}" (:body @request)))))

    (testing "Invalid options are rejected"
      (is (thrown-with-msg? IllegalArgumentException #"field-manager"
                            (k/patch-config-map spec "c" {} {:patch-type :apply})))
      (is (thrown-with-msg? IllegalArgumentException #"Unknown patch type :nop"
                            (k/patch-config-map spec "c" {} {:patch-type :nop}))))))

(deftest unknown-stub-test
  (testing "Missing stubs are detected at compile time"
    (is (thrown? Exception
                 (macroexpand-1 `(r/defresource {:api   kubernetes.api.core-v-
                                                 :group "core-v1"
                                                 :kind  "nop"}))))))

(deftest added-test
  (let [added #(:added (meta (ns-resolve 'clj-k8s.api %)))]
    (is (= "1.25.8.2" (added 'get-pod)))
    (is (= "1.31.14.1" (added 'patch-pod)))))

(deftest defaults-test
  (with-redefs [kb/delete-batch-v1-namespaced-job stub]
    (testing "Default options are sent"
      (is (= ["j" "foo" {:propagation-policy "Foreground"}] (k/delete-job spec "j")))
      (is (= ["j" "bar" {:propagation-policy "Foreground" :namespace "bar"}]
             (k/delete-job spec "j" {:namespace "bar"}))))
    (testing "Default options can be replaced"
      (is (= ["j" "foo" {:propagation-policy "Orphan"}]
             (k/delete-job spec "j" {:propagation-policy "Orphan"}))))))

(deftest alias-test
  (with-redefs [kb/create-batch-v1-namespaced-job      stub
                kc/create-core-v1-namespaced-endpoints stub]
    (doseq [[old new] [[k/submit-job k/create-job]
                       [k/create-endpoint k/create-endpoints]]
            args      [[{:a 1}] [{:a 1} {:namespace "bar"}]]]
      (is (= (apply old spec args) (apply new spec args))))
    (is (= ["foo" {:a 1} {}] (k/submit-job spec {:a 1}) (k/create-endpoint spec {:a 1})))))
