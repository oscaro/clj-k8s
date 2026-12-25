(ns clj-k8s.models-test
  (:require [clj-k8s.api :as k]
            [clj-k8s.models :as models]
            [clojure.spec.alpha :as s]
            [clojure.string :as str]
            [clojure.test :refer :all])
  (:import (clojure.lang ExceptionInfo)))

(def client-spec {:token "t0k3n" :base-url "https://localhost:8443"})
(def client {:base-url  "https://localhost:8443"
             :auths     {"BearerToken" "Bearer t0k3n"}
             :namespace "default"})

(deftest mk-client-from-map-test
  (testing "Valid specs build a client"
    (is (= client (k/mk-client client-spec)))
    (is (= (assoc client :namespace "foo")
           (k/mk-client (assoc client-spec :namespace "foo")))))

  (testing "Invalid specs are rejected"
    (doseq [spec [{}
                  (dissoc client-spec :token)
                  (dissoc client-spec :base-url)
                  (assoc client-spec :token nil)
                  (assoc client-spec :base-url 42)
                  (assoc client-spec :namespace nil)]]
      (is (thrown? ExceptionInfo (k/mk-client spec)) (pr-str spec)))))

(deftest validate-test
  (testing "Valid values are returned as is"
    (is (= client (models/validate ::models/kube-client client))))

  (testing "Invalid clients are rejected"
    (doseq [value [nil
                   "client"
                   (dissoc client :namespace)
                   (assoc client :auths nil)
                   (assoc client :auths {"BearerToken" nil})
                   (assoc client :auths {:BearerToken "Bearer t0k3n"})]]
      (is (thrown? ExceptionInfo (models/validate ::models/kube-client value))
          (pr-str value))))

  (testing "Errors are explained without leaking the token"
    (let [e (try
              (models/validate ::models/kube-client-spec (dissoc client-spec :base-url))
              (catch ExceptionInfo e e))]
      (is (str/includes? (ex-message e) ":base-url"))
      (is (not (str/includes? (ex-message e) "t0k3n")))
      (is (seq (::s/problems (ex-data e)))))))
