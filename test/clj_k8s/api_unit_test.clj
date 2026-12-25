(ns clj-k8s.api-unit-test
  "Tests that do not need a running cluster: API stubs are redefined."
  (:require [clj-k8s.api :as k]
            [clojure.test :refer :all]
            [kubernetes.api.core-v- :as kc]))

(def spec {:base-url "https://localhost:8443" :auths {} :namespace "default"})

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
    (with-redefs [kc/create-core-v1-namespaced-endpoints (fn [& args] (vec args))]
      (testing "The endpoint is created in the default namespace"
        (is (= ["default" ep-spec {}] (k/create-endpoint spec ep-spec))))

      (testing "The endpoint is created in the given namespace"
        (is (= ["foo" ep-spec {:namespace "foo"}]
               (k/create-endpoint spec ep-spec {:namespace "foo"})))))))
