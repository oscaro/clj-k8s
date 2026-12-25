(ns clj-k8s.utils-test
  (:require [clj-k8s.utils :refer :all]
            [clojure.test :refer :all]))

(deftest job-status-test
  (let [job {:spec {:parallelism 1}}]

    (testing "Nil job"
      (is (false? (running? nil)))
      (is (false? (succeeded? nil)))
      (is (true? (failed? nil))))

    (testing "Job is running"
      (let [job (assoc job :status {:startTime "2019-10-11T14:09:08Z" :active 1})]
        (is (true? (running? job)))
        (is (false? (succeeded? job)))
        (is (false? (failed? job)))))

    (testing "Job is successful"
      (let [job (assoc job :status {:conditions     [{:type               "Complete"
                                                      :status             "True"
                                                      :lastProbeTime      "2019-10-11T14:09:11Z"
                                                      :lastTransitionTime "2019-10-11T14:09:11Z"}]
                                    :startTime      "2019-10-11T14:09:08Z"
                                    :completionTime "2019-10-11T14:09:11Z"
                                    :succeeded      1})]
        (is (false? (running? job)))
        (is (true? (succeeded? job)))
        (is (false? (failed? job)))))

    (testing "Job is unsuccessful"
      (let [job (assoc job :status {:conditions [{:lastProbeTime      "2019-10-15T13:34:14Z"
                                                  :lastTransitionTime "2019-10-15T13:34:14Z"
                                                  :message            "Job has reached the specified backoff limit"
                                                  :reason             "BackoffLimitExceeded"
                                                  :status             "True"
                                                  :type               "Failed"}]
                                    :startTime  "2019-10-11T14:09:08Z"
                                    :failed     6})]
        (is (false? (running? job)))
        (is (false? (succeeded? job)))
        (is (true? (failed? job)))))))


(deftest label-selector-test
  (testing "Strings are passed through"
    (is (= "a=b" (->label-selector "a=b"))))

  (testing "Label prefixes are kept"
    (is (= "env=test,batch.kubernetes.io/controller-uid=1234"
           (->label-selector (array-map :env "test"
                                        :batch.kubernetes.io/controller-uid "1234"))))
    (is (= "app.kubernetes.io/name=foo"
           (->label-selector {"app.kubernetes.io/name" "foo"})))))


(deftest job-interim-conditions-test
  (let [job (fn [& types] {:status {:conditions (map #(hash-map :type % :status "True") types)}})
        states (juxt running? succeeded? failed?)]
    (testing "Final condition is found after the interim one (Kubernetes >= 1.31)"
      (is (= [false true false] (states (job "SuccessCriteriaMet" "Complete"))))
      (is (= [false false true] (states (job "FailureTarget" "Failed")))))

    (testing "Job is still running while its pods terminate"
      (is (= [true false false] (states (job "SuccessCriteriaMet"))))
      (is (= [true false false] (states (job "FailureTarget")))))

    (testing "Suspended job is not running"
      (is (= [false false false] (states (job "Suspended")))))))
