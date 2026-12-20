(ns kubernetes.api.networking-v-alpha-
  (:require [kubernetes.core :refer [call-api check-required-params with-collection-format]])
  (:import (java.io File)))

(defn create-networking-v1alpha1-ip-address-with-http-info
  "
  create an IPAddress"
  ([body ] (create-networking-v1alpha1-ip-address-with-http-info body nil))
  ([body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/ipaddresses" :post
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn create-networking-v1alpha1-ip-address
  "
  create an IPAddress"
  ([body ] (create-networking-v1alpha1-ip-address body nil))
  ([body optional-params]
   (:data (create-networking-v1alpha1-ip-address-with-http-info body optional-params))))

(defn create-networking-v1alpha1-service-cidr-with-http-info
  "
  create a ServiceCIDR"
  ([body ] (create-networking-v1alpha1-service-cidr-with-http-info body nil))
  ([body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/servicecidrs" :post
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn create-networking-v1alpha1-service-cidr
  "
  create a ServiceCIDR"
  ([body ] (create-networking-v1alpha1-service-cidr body nil))
  ([body optional-params]
   (:data (create-networking-v1alpha1-service-cidr-with-http-info body optional-params))))

(defn delete-networking-v1alpha1-collection-ip-address-with-http-info
  "
  delete collection of IPAddress"
  ([] (delete-networking-v1alpha1-collection-ip-address-with-http-info nil))
  ([{:keys [pretty body continue dry-run field-selector grace-period-seconds label-selector limit orphan-dependents propagation-policy resource-version resource-version-match send-initial-events timeout-seconds ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/ipaddresses" :delete
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "continue" continue "dryRun" dry-run "fieldSelector" field-selector "gracePeriodSeconds" grace-period-seconds "labelSelector" label-selector "limit" limit "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-networking-v1alpha1-collection-ip-address
  "
  delete collection of IPAddress"
  ([] (delete-networking-v1alpha1-collection-ip-address nil))
  ([optional-params]
   (:data (delete-networking-v1alpha1-collection-ip-address-with-http-info optional-params))))

(defn delete-networking-v1alpha1-collection-service-cidr-with-http-info
  "
  delete collection of ServiceCIDR"
  ([] (delete-networking-v1alpha1-collection-service-cidr-with-http-info nil))
  ([{:keys [pretty body continue dry-run field-selector grace-period-seconds label-selector limit orphan-dependents propagation-policy resource-version resource-version-match send-initial-events timeout-seconds ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/servicecidrs" :delete
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "continue" continue "dryRun" dry-run "fieldSelector" field-selector "gracePeriodSeconds" grace-period-seconds "labelSelector" label-selector "limit" limit "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-networking-v1alpha1-collection-service-cidr
  "
  delete collection of ServiceCIDR"
  ([] (delete-networking-v1alpha1-collection-service-cidr nil))
  ([optional-params]
   (:data (delete-networking-v1alpha1-collection-service-cidr-with-http-info optional-params))))

(defn delete-networking-v1alpha1-ip-address-with-http-info
  "
  delete an IPAddress"
  ([name ] (delete-networking-v1alpha1-ip-address-with-http-info name nil))
  ([name {:keys [pretty body dry-run grace-period-seconds orphan-dependents propagation-policy ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/ipaddresses/{name}" :delete
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "gracePeriodSeconds" grace-period-seconds "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-networking-v1alpha1-ip-address
  "
  delete an IPAddress"
  ([name ] (delete-networking-v1alpha1-ip-address name nil))
  ([name optional-params]
   (:data (delete-networking-v1alpha1-ip-address-with-http-info name optional-params))))

(defn delete-networking-v1alpha1-service-cidr-with-http-info
  "
  delete a ServiceCIDR"
  ([name ] (delete-networking-v1alpha1-service-cidr-with-http-info name nil))
  ([name {:keys [pretty body dry-run grace-period-seconds orphan-dependents propagation-policy ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/servicecidrs/{name}" :delete
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "gracePeriodSeconds" grace-period-seconds "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-networking-v1alpha1-service-cidr
  "
  delete a ServiceCIDR"
  ([name ] (delete-networking-v1alpha1-service-cidr name nil))
  ([name optional-params]
   (:data (delete-networking-v1alpha1-service-cidr-with-http-info name optional-params))))

(defn get-networking-v1alpha1-api-resources-with-http-info
  "
  get available resources"
  []
  (call-api "/apis/networking.k8s.io/v1alpha1/" :get
            {:path-params   {}
             :header-params {}
             :query-params  {}
             :form-params   {}
             :content-types ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
             :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
             :auth-names    ["BearerToken"]}))

(defn get-networking-v1alpha1-api-resources
  "
  get available resources"
  []
  (:data (get-networking-v1alpha1-api-resources-with-http-info)))

(defn list-networking-v1alpha1-ip-address-with-http-info
  "
  list or watch objects of kind IPAddress"
  ([] (list-networking-v1alpha1-ip-address-with-http-info nil))
  ([{:keys [pretty allow-watch-bookmarks continue field-selector label-selector limit resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/ipaddresses" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-networking-v1alpha1-ip-address
  "
  list or watch objects of kind IPAddress"
  ([] (list-networking-v1alpha1-ip-address nil))
  ([optional-params]
   (:data (list-networking-v1alpha1-ip-address-with-http-info optional-params))))

(defn list-networking-v1alpha1-service-cidr-with-http-info
  "
  list or watch objects of kind ServiceCIDR"
  ([] (list-networking-v1alpha1-service-cidr-with-http-info nil))
  ([{:keys [pretty allow-watch-bookmarks continue field-selector label-selector limit resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/servicecidrs" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-networking-v1alpha1-service-cidr
  "
  list or watch objects of kind ServiceCIDR"
  ([] (list-networking-v1alpha1-service-cidr nil))
  ([optional-params]
   (:data (list-networking-v1alpha1-service-cidr-with-http-info optional-params))))

(defn patch-networking-v1alpha1-ip-address-with-http-info
  "
  partially update the specified IPAddress"
  ([name body ] (patch-networking-v1alpha1-ip-address-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/ipaddresses/{name}" :patch
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-networking-v1alpha1-ip-address
  "
  partially update the specified IPAddress"
  ([name body ] (patch-networking-v1alpha1-ip-address name body nil))
  ([name body optional-params]
   (:data (patch-networking-v1alpha1-ip-address-with-http-info name body optional-params))))

(defn patch-networking-v1alpha1-service-cidr-with-http-info
  "
  partially update the specified ServiceCIDR"
  ([name body ] (patch-networking-v1alpha1-service-cidr-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/servicecidrs/{name}" :patch
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-networking-v1alpha1-service-cidr
  "
  partially update the specified ServiceCIDR"
  ([name body ] (patch-networking-v1alpha1-service-cidr name body nil))
  ([name body optional-params]
   (:data (patch-networking-v1alpha1-service-cidr-with-http-info name body optional-params))))

(defn patch-networking-v1alpha1-service-cidr-status-with-http-info
  "
  partially update status of the specified ServiceCIDR"
  ([name body ] (patch-networking-v1alpha1-service-cidr-status-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/servicecidrs/{name}/status" :patch
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-networking-v1alpha1-service-cidr-status
  "
  partially update status of the specified ServiceCIDR"
  ([name body ] (patch-networking-v1alpha1-service-cidr-status name body nil))
  ([name body optional-params]
   (:data (patch-networking-v1alpha1-service-cidr-status-with-http-info name body optional-params))))

(defn read-networking-v1alpha1-ip-address-with-http-info
  "
  read the specified IPAddress"
  ([name ] (read-networking-v1alpha1-ip-address-with-http-info name nil))
  ([name {:keys [pretty ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/ipaddresses/{name}" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-networking-v1alpha1-ip-address
  "
  read the specified IPAddress"
  ([name ] (read-networking-v1alpha1-ip-address name nil))
  ([name optional-params]
   (:data (read-networking-v1alpha1-ip-address-with-http-info name optional-params))))

(defn read-networking-v1alpha1-service-cidr-with-http-info
  "
  read the specified ServiceCIDR"
  ([name ] (read-networking-v1alpha1-service-cidr-with-http-info name nil))
  ([name {:keys [pretty ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/servicecidrs/{name}" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-networking-v1alpha1-service-cidr
  "
  read the specified ServiceCIDR"
  ([name ] (read-networking-v1alpha1-service-cidr name nil))
  ([name optional-params]
   (:data (read-networking-v1alpha1-service-cidr-with-http-info name optional-params))))

(defn read-networking-v1alpha1-service-cidr-status-with-http-info
  "
  read status of the specified ServiceCIDR"
  ([name ] (read-networking-v1alpha1-service-cidr-status-with-http-info name nil))
  ([name {:keys [pretty ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/servicecidrs/{name}/status" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-networking-v1alpha1-service-cidr-status
  "
  read status of the specified ServiceCIDR"
  ([name ] (read-networking-v1alpha1-service-cidr-status name nil))
  ([name optional-params]
   (:data (read-networking-v1alpha1-service-cidr-status-with-http-info name optional-params))))

(defn replace-networking-v1alpha1-ip-address-with-http-info
  "
  replace the specified IPAddress"
  ([name body ] (replace-networking-v1alpha1-ip-address-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/ipaddresses/{name}" :put
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-networking-v1alpha1-ip-address
  "
  replace the specified IPAddress"
  ([name body ] (replace-networking-v1alpha1-ip-address name body nil))
  ([name body optional-params]
   (:data (replace-networking-v1alpha1-ip-address-with-http-info name body optional-params))))

(defn replace-networking-v1alpha1-service-cidr-with-http-info
  "
  replace the specified ServiceCIDR"
  ([name body ] (replace-networking-v1alpha1-service-cidr-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/servicecidrs/{name}" :put
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-networking-v1alpha1-service-cidr
  "
  replace the specified ServiceCIDR"
  ([name body ] (replace-networking-v1alpha1-service-cidr name body nil))
  ([name body optional-params]
   (:data (replace-networking-v1alpha1-service-cidr-with-http-info name body optional-params))))

(defn replace-networking-v1alpha1-service-cidr-status-with-http-info
  "
  replace status of the specified ServiceCIDR"
  ([name body ] (replace-networking-v1alpha1-service-cidr-status-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/servicecidrs/{name}/status" :put
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-networking-v1alpha1-service-cidr-status
  "
  replace status of the specified ServiceCIDR"
  ([name body ] (replace-networking-v1alpha1-service-cidr-status name body nil))
  ([name body optional-params]
   (:data (replace-networking-v1alpha1-service-cidr-status-with-http-info name body optional-params))))

(defn watch-networking-v1alpha1-ip-address-with-http-info
  "
  watch changes to an object of kind IPAddress. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name ] (watch-networking-v1alpha1-ip-address-with-http-info name nil))
  ([name {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/watch/ipaddresses/{name}" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-networking-v1alpha1-ip-address
  "
  watch changes to an object of kind IPAddress. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name ] (watch-networking-v1alpha1-ip-address name nil))
  ([name optional-params]
   (:data (watch-networking-v1alpha1-ip-address-with-http-info name optional-params))))

(defn watch-networking-v1alpha1-ip-address-list-with-http-info
  "
  watch individual changes to a list of IPAddress. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-networking-v1alpha1-ip-address-list-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/watch/ipaddresses" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-networking-v1alpha1-ip-address-list
  "
  watch individual changes to a list of IPAddress. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-networking-v1alpha1-ip-address-list nil))
  ([optional-params]
   (:data (watch-networking-v1alpha1-ip-address-list-with-http-info optional-params))))

(defn watch-networking-v1alpha1-service-cidr-with-http-info
  "
  watch changes to an object of kind ServiceCIDR. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name ] (watch-networking-v1alpha1-service-cidr-with-http-info name nil))
  ([name {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/watch/servicecidrs/{name}" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-networking-v1alpha1-service-cidr
  "
  watch changes to an object of kind ServiceCIDR. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name ] (watch-networking-v1alpha1-service-cidr name nil))
  ([name optional-params]
   (:data (watch-networking-v1alpha1-service-cidr-with-http-info name optional-params))))

(defn watch-networking-v1alpha1-service-cidr-list-with-http-info
  "
  watch individual changes to a list of ServiceCIDR. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-networking-v1alpha1-service-cidr-list-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/networking.k8s.io/v1alpha1/watch/servicecidrs" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-networking-v1alpha1-service-cidr-list
  "
  watch individual changes to a list of ServiceCIDR. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-networking-v1alpha1-service-cidr-list nil))
  ([optional-params]
   (:data (watch-networking-v1alpha1-service-cidr-list-with-http-info optional-params))))

