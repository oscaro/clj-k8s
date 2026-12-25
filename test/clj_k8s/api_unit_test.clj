(ns clj-k8s.api-unit-test
  "Tests that do not need a running cluster: API stubs are redefined."
  (:require [clj-http.client :as http]
            [clj-k8s.api :as k]
            [clojure.test :refer :all]
            [kubernetes.api.batch-v- :as kb]
            [kubernetes.api.core-v- :as kc]
            [kubernetes.core :as core])
  (:import (clojure.lang ExceptionInfo)
           (java.io File)))

(def spec {:base-url "https://localhost:8443" :auths {} :namespace "default"})
(def foo-spec (assoc spec :namespace "foo"))

(defn- stub [& args] (vec args))
(defn- not-found [& _] (throw (ex-info "404" {:status 404})))

(deftest delete-pod-test
  (with-redefs [kc/read-core-v1-namespaced-pod   (fn [& args] (into [:read] args))
                kc/delete-core-v1-namespaced-pod (fn [& args] (into [:delete] args))]
    (testing "The pod is deleted from the default namespace"
      (is (= [:delete "pod" "default" {}] (k/delete-pod spec "pod"))))

    (testing "The pod is deleted from the given namespace"
      (is (= [:delete "pod" "foo" {:namespace "foo"}]
             (k/delete-pod spec "pod" {:namespace "foo"}))))))

(deftest create-endpoint-test
  (let [ep-spec {:metadata {:name "ep"}}]
    (with-redefs [kc/create-core-v1-namespaced-endpoints stub]
      (testing "The endpoint is created in the default namespace"
        (is (= ["default" ep-spec {}] (k/create-endpoint spec ep-spec))))

      (testing "The endpoint is created in the given namespace"
        (is (= ["foo" ep-spec {:namespace "foo"}]
               (k/create-endpoint spec ep-spec {:namespace "foo"})))))

    (testing "Creating in a missing namespace is an error"
      (with-redefs [kc/create-core-v1-namespaced-endpoints not-found]
        (is (thrown? ExceptionInfo (k/create-endpoint spec ep-spec)))))))

(deftest namespace-resolution-test
  (with-redefs [kc/read-core-v1-namespaced-endpoints   stub
                kc/create-core-v1-namespaced-endpoints stub
                kc/read-core-v1-namespaced-pod         stub
                kc/delete-core-v1-namespaced-pod       stub
                kc/read-core-v1-namespaced-pod-log     stub
                kc/list-core-v1-namespaced-pod         (fn [n _] {:items [n]})
                kb/list-batch-v1-namespaced-job        (fn [n _] {:items [n]})
                kb/read-batch-v1-namespaced-job        stub
                kb/create-batch-v1-namespaced-job      stub
                kb/delete-batch-v1-namespaced-job      stub]
    (testing "The namespace of the client is used"
      (doseq [f [k/get-endpoints k/get-pod k/delete-pod k/pod-logs k/get-job k/delete-job]]
        (is (= "foo" (second (f foo-spec "x"))))
        (is (= "bar" (second (f foo-spec "x" {:namespace "bar"})))))
      (doseq [f [k/list-pods k/list-jobs]]
        (is (= ["foo"] (f foo-spec)))
        (is (= ["bar"] (f foo-spec {:namespace "bar"})))))

    (testing "Options win over the manifest, which wins over the client"
      (let [manifest {:metadata {:namespace "baz"}}]
        (doseq [f [k/create-endpoint k/submit-job]]
          (is (= "foo" (first (f foo-spec {}))))
          (is (= "baz" (first (f foo-spec manifest))))
          (is (= "bar" (first (f foo-spec manifest {:namespace "bar"})))))))))

(deftest delete-job-test
  (testing "Deleting a missing job returns nil"
    (with-redefs [kb/delete-batch-v1-namespaced-job not-found]
      (is (nil? (k/delete-job spec "nop"))))))

(deftest list-test
  (with-redefs [kc/list-core-v1-namespaced-pod
                (fn [& _] {:metadata {:continue "abc"} :items [{:metadata {:name "a"}}]})]
    (testing "List metadata is kept, for pagination"
      (let [pods (k/list-pods spec {:limit 1})]
        (is (= [{:metadata {:name "a"}}] pods))
        (is (= "abc" (:continue (meta pods))))))

    (testing "Watching is not supported"
      (is (thrown? IllegalArgumentException (k/list-pods spec {:watch true})))
      (is (thrown? IllegalArgumentException (k/list-jobs spec {:watch true}))))))

(deftest env-base-url-test
  (is (= "https://10.96.0.1:443" (#'k/env-base-url "10.96.0.1" "443")))
  (is (= "https://[fd00::1]:443" (#'k/env-base-url "fd00::1" "443"))))

(deftest kube-config-test
  (let [file (doto (File/createTempFile "kubeconfig" ".yaml") .deleteOnExit)
        config #(str "current-context: " % "\n"
                     "clusters: [{name: c, cluster: {server: 'https://localhost:1'}}]\n"
                     "contexts: [{name: x, context: {cluster: c, namespace: foo}}]\n")]
    (testing "Client is read from the current context"
      (spit file (config "x"))
      (is (= {:base-url "https://localhost:1" :auths {"BearerToken" "Bearer t"} :namespace "foo"}
             (k/mk-client (str file) "t"))))

    (testing "Unknown contexts are rejected"
      (spit file (config "nop"))
      (is (thrown-with-msg? ExceptionInfo #"base-url" (k/mk-client (str file) "t"))))))

(deftest patch-stub-test
  (let [request (atom nil)
        patch   #(kc/patch-core-v1-namespaced-pod "p" "default" %)]
    (with-redefs [http/request (fn [r] (reset! request r) {:status 200 :body "{}"})]
      (testing "Patch stubs send JSON patches by default"
        (patch [{:op "remove" :path "/a"}])
        (is (= "application/json-patch+json" (:content-type @request)))
        (is (= "[{\"op\":\"remove\",\"path\":\"/a\"}]" (:body @request))))

      (testing "Content type can be set from the context"
        (doseq [mime ["application/strategic-merge-patch+json" "application/apply-patch+yaml"]]
          (core/with-api-context {:content-type mime} (patch {:a 1}))
          (is (= mime (:content-type @request)))
          (is (= "{\"a\":1}" (:body @request))))))))

(deftest error-body-test
  (let [call (fn [body]
               (with-redefs [http/request (fn [_] (throw (ex-info "status 502" {:status 502 :body body})))]
                 (try (k/get-pod spec "p") (catch ExceptionInfo e e))))]
    (testing "Non JSON error bodies are kept as is"
      (let [e (call "<html>Bad Gateway</html>")]
        (is (= "status 502" (ex-message e)))
        (is (= 502 (:status (ex-data e))))
        (is (= "<html>Bad Gateway</html>" (:body (ex-data e))))
        (is (some? (ex-cause e)))))

    (testing "JSON error bodies are parsed"
      (is (= {"reason" "Nop"} (:body (ex-data (call "{\"reason\":\"Nop\"}"))))))))
