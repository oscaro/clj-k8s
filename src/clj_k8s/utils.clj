(ns clj-k8s.utils
  (:require [clojure.string :as str]))

;;; =====================================
;;;  Utils
;;; ====================================

(defn find-named [x xs]
  (some #(when (= (:name %) x) %) xs))


(defmacro not-found->nil
  [& body]
  `(try
     ~@body
     (catch Throwable t#
       (if (= 404 (-> t# ex-data :status))
         nil
         (throw t#)))))


(defn- label-key
  "Renders a label key"
  [k]
  (if (keyword? k)
    (subs (str k) 1)
    (str k)))


(defn ->label-selector
  [labels]
  (if (string? labels)
    labels
    (->> labels
         (map (fn [[k v]] (format "%s=%s" (label-key k) v)))
         (str/join ","))))

;;; Kubernetes Related Predicates

(defn- condition?
  "True if one of the given condition types currently holds"
  [{:keys [conditions]} & types]
  (boolean (some #(and (= (:status %) "True") (contains? (set types) (:type %)))
                 conditions)))


(defn running?
  "Returns true if the job is still running"
  [{:keys [status]}]
  (and (some? status) (not (condition? status "Complete" "Failed" "Suspended"))))


(defn succeeded?
  "Returns true if the job was successful"
  [{:keys [status]}]
  (condition? status "Complete"))


(defn failed?
  "Returns true if the job failed"
  [{:keys [status]}]
  (or (nil? status) (condition? status "Failed")))
