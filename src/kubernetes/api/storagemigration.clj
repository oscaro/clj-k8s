(ns kubernetes.api.storagemigration
  (:require [kubernetes.core :refer [call-api check-required-params with-collection-format]])
  (:import (java.io File)))

(defn get-storagemigration-api-group-with-http-info
  "
  get information of a group"
  []
  (call-api "/apis/storagemigration.k8s.io/" :get
            {:path-params   {}
             :header-params {}
             :query-params  {}
             :form-params   {}
             :content-types ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
             :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
             :auth-names    ["BearerToken"]}))

(defn get-storagemigration-api-group
  "
  get information of a group"
  []
  (:data (get-storagemigration-api-group-with-http-info)))

