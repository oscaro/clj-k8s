(ns clj-k8s.models
  (:require [clojure.spec.alpha :as s]))

;;; ==========================================
;;;                 Models
;;; ==========================================

(s/def ::token string?)
(s/def ::base-url string?)
(s/def ::namespace string?)
(s/def ::auths (s/map-of string? string?))

(s/def ::kube-client-spec
  (s/keys :req-un [::token ::base-url]
          :opt-un [::namespace]))

(s/def ::kube-client
  (s/keys :req-un [::base-url ::auths ::namespace]))

(defn validate
  "Returns `value` if it conforms to `spec`, throws an ex-info otherwise.
   The message leaves values out, as they may hold credentials."
  [spec value]
  (if-let [error (s/explain-data spec value)]
    (throw (ex-info (str "Invalid " spec ": "
                         (pr-str (mapv #(select-keys % [:in :pred])
                                       (::s/problems error))))
                    error))
    value))
