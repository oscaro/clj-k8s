(ns kubernetes.api.internal-apiserver-v-alpha-
  (:require [kubernetes.core :refer [call-api check-required-params with-collection-format]])
  (:import (java.io File)))

(defn create-internal-apiserver-v1alpha1-storage-version-with-http-info
  "
  create a StorageVersion"
  ([body ] (create-internal-apiserver-v1alpha1-storage-version-with-http-info body nil))
  ([body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/internal.apiserver.k8s.io/v1alpha1/storageversions" :post
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn create-internal-apiserver-v1alpha1-storage-version
  "
  create a StorageVersion"
  ([body ] (create-internal-apiserver-v1alpha1-storage-version body nil))
  ([body optional-params]
   (:data (create-internal-apiserver-v1alpha1-storage-version-with-http-info body optional-params))))

(defn delete-internal-apiserver-v1alpha1-collection-storage-version-with-http-info
  "
  delete collection of StorageVersion"
  ([] (delete-internal-apiserver-v1alpha1-collection-storage-version-with-http-info nil))
  ([{:keys [pretty body continue dry-run field-selector grace-period-seconds label-selector limit orphan-dependents propagation-policy resource-version resource-version-match send-initial-events timeout-seconds ]}]
   (call-api "/apis/internal.apiserver.k8s.io/v1alpha1/storageversions" :delete
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "continue" continue "dryRun" dry-run "fieldSelector" field-selector "gracePeriodSeconds" grace-period-seconds "labelSelector" label-selector "limit" limit "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-internal-apiserver-v1alpha1-collection-storage-version
  "
  delete collection of StorageVersion"
  ([] (delete-internal-apiserver-v1alpha1-collection-storage-version nil))
  ([optional-params]
   (:data (delete-internal-apiserver-v1alpha1-collection-storage-version-with-http-info optional-params))))

(defn delete-internal-apiserver-v1alpha1-storage-version-with-http-info
  "
  delete a StorageVersion"
  ([name ] (delete-internal-apiserver-v1alpha1-storage-version-with-http-info name nil))
  ([name {:keys [pretty body dry-run grace-period-seconds orphan-dependents propagation-policy ]}]
   (call-api "/apis/internal.apiserver.k8s.io/v1alpha1/storageversions/{name}" :delete
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "gracePeriodSeconds" grace-period-seconds "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-internal-apiserver-v1alpha1-storage-version
  "
  delete a StorageVersion"
  ([name ] (delete-internal-apiserver-v1alpha1-storage-version name nil))
  ([name optional-params]
   (:data (delete-internal-apiserver-v1alpha1-storage-version-with-http-info name optional-params))))

(defn get-internal-apiserver-v1alpha1-api-resources-with-http-info
  "
  get available resources"
  []
  (call-api "/apis/internal.apiserver.k8s.io/v1alpha1/" :get
            {:path-params   {}
             :header-params {}
             :query-params  {}
             :form-params   {}
             :content-types ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
             :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
             :auth-names    ["BearerToken"]}))

(defn get-internal-apiserver-v1alpha1-api-resources
  "
  get available resources"
  []
  (:data (get-internal-apiserver-v1alpha1-api-resources-with-http-info)))

(defn list-internal-apiserver-v1alpha1-storage-version-with-http-info
  "
  list or watch objects of kind StorageVersion"
  ([] (list-internal-apiserver-v1alpha1-storage-version-with-http-info nil))
  ([{:keys [pretty allow-watch-bookmarks continue field-selector label-selector limit resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/internal.apiserver.k8s.io/v1alpha1/storageversions" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-internal-apiserver-v1alpha1-storage-version
  "
  list or watch objects of kind StorageVersion"
  ([] (list-internal-apiserver-v1alpha1-storage-version nil))
  ([optional-params]
   (:data (list-internal-apiserver-v1alpha1-storage-version-with-http-info optional-params))))

(defn patch-internal-apiserver-v1alpha1-storage-version-with-http-info
  "
  partially update the specified StorageVersion"
  ([name body ] (patch-internal-apiserver-v1alpha1-storage-version-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/internal.apiserver.k8s.io/v1alpha1/storageversions/{name}" :patch
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-internal-apiserver-v1alpha1-storage-version
  "
  partially update the specified StorageVersion"
  ([name body ] (patch-internal-apiserver-v1alpha1-storage-version name body nil))
  ([name body optional-params]
   (:data (patch-internal-apiserver-v1alpha1-storage-version-with-http-info name body optional-params))))

(defn patch-internal-apiserver-v1alpha1-storage-version-status-with-http-info
  "
  partially update status of the specified StorageVersion"
  ([name body ] (patch-internal-apiserver-v1alpha1-storage-version-status-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/internal.apiserver.k8s.io/v1alpha1/storageversions/{name}/status" :patch
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-internal-apiserver-v1alpha1-storage-version-status
  "
  partially update status of the specified StorageVersion"
  ([name body ] (patch-internal-apiserver-v1alpha1-storage-version-status name body nil))
  ([name body optional-params]
   (:data (patch-internal-apiserver-v1alpha1-storage-version-status-with-http-info name body optional-params))))

(defn read-internal-apiserver-v1alpha1-storage-version-with-http-info
  "
  read the specified StorageVersion"
  ([name ] (read-internal-apiserver-v1alpha1-storage-version-with-http-info name nil))
  ([name {:keys [pretty ]}]
   (call-api "/apis/internal.apiserver.k8s.io/v1alpha1/storageversions/{name}" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-internal-apiserver-v1alpha1-storage-version
  "
  read the specified StorageVersion"
  ([name ] (read-internal-apiserver-v1alpha1-storage-version name nil))
  ([name optional-params]
   (:data (read-internal-apiserver-v1alpha1-storage-version-with-http-info name optional-params))))

(defn read-internal-apiserver-v1alpha1-storage-version-status-with-http-info
  "
  read status of the specified StorageVersion"
  ([name ] (read-internal-apiserver-v1alpha1-storage-version-status-with-http-info name nil))
  ([name {:keys [pretty ]}]
   (call-api "/apis/internal.apiserver.k8s.io/v1alpha1/storageversions/{name}/status" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-internal-apiserver-v1alpha1-storage-version-status
  "
  read status of the specified StorageVersion"
  ([name ] (read-internal-apiserver-v1alpha1-storage-version-status name nil))
  ([name optional-params]
   (:data (read-internal-apiserver-v1alpha1-storage-version-status-with-http-info name optional-params))))

(defn replace-internal-apiserver-v1alpha1-storage-version-with-http-info
  "
  replace the specified StorageVersion"
  ([name body ] (replace-internal-apiserver-v1alpha1-storage-version-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/internal.apiserver.k8s.io/v1alpha1/storageversions/{name}" :put
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-internal-apiserver-v1alpha1-storage-version
  "
  replace the specified StorageVersion"
  ([name body ] (replace-internal-apiserver-v1alpha1-storage-version name body nil))
  ([name body optional-params]
   (:data (replace-internal-apiserver-v1alpha1-storage-version-with-http-info name body optional-params))))

(defn replace-internal-apiserver-v1alpha1-storage-version-status-with-http-info
  "
  replace status of the specified StorageVersion"
  ([name body ] (replace-internal-apiserver-v1alpha1-storage-version-status-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/internal.apiserver.k8s.io/v1alpha1/storageversions/{name}/status" :put
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-internal-apiserver-v1alpha1-storage-version-status
  "
  replace status of the specified StorageVersion"
  ([name body ] (replace-internal-apiserver-v1alpha1-storage-version-status name body nil))
  ([name body optional-params]
   (:data (replace-internal-apiserver-v1alpha1-storage-version-status-with-http-info name body optional-params))))

(defn watch-internal-apiserver-v1alpha1-storage-version-with-http-info
  "
  watch changes to an object of kind StorageVersion. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name ] (watch-internal-apiserver-v1alpha1-storage-version-with-http-info name nil))
  ([name {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/internal.apiserver.k8s.io/v1alpha1/watch/storageversions/{name}" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-internal-apiserver-v1alpha1-storage-version
  "
  watch changes to an object of kind StorageVersion. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name ] (watch-internal-apiserver-v1alpha1-storage-version name nil))
  ([name optional-params]
   (:data (watch-internal-apiserver-v1alpha1-storage-version-with-http-info name optional-params))))

(defn watch-internal-apiserver-v1alpha1-storage-version-list-with-http-info
  "
  watch individual changes to a list of StorageVersion. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-internal-apiserver-v1alpha1-storage-version-list-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/internal.apiserver.k8s.io/v1alpha1/watch/storageversions" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-internal-apiserver-v1alpha1-storage-version-list
  "
  watch individual changes to a list of StorageVersion. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-internal-apiserver-v1alpha1-storage-version-list nil))
  ([optional-params]
   (:data (watch-internal-apiserver-v1alpha1-storage-version-list-with-http-info optional-params))))

