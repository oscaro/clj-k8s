(ns kubernetes.api.storagemigration-v-alpha-
  (:require [kubernetes.core :refer [call-api check-required-params with-collection-format]])
  (:import (java.io File)))

(defn create-storagemigration-v1alpha1-storage-version-migration-with-http-info
  "
  create a StorageVersionMigration"
  ([body ] (create-storagemigration-v1alpha1-storage-version-migration-with-http-info body nil))
  ([body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/storagemigration.k8s.io/v1alpha1/storageversionmigrations" :post
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn create-storagemigration-v1alpha1-storage-version-migration
  "
  create a StorageVersionMigration"
  ([body ] (create-storagemigration-v1alpha1-storage-version-migration body nil))
  ([body optional-params]
   (:data (create-storagemigration-v1alpha1-storage-version-migration-with-http-info body optional-params))))

(defn delete-storagemigration-v1alpha1-collection-storage-version-migration-with-http-info
  "
  delete collection of StorageVersionMigration"
  ([] (delete-storagemigration-v1alpha1-collection-storage-version-migration-with-http-info nil))
  ([{:keys [pretty body continue dry-run field-selector grace-period-seconds label-selector limit orphan-dependents propagation-policy resource-version resource-version-match send-initial-events timeout-seconds ]}]
   (call-api "/apis/storagemigration.k8s.io/v1alpha1/storageversionmigrations" :delete
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "continue" continue "dryRun" dry-run "fieldSelector" field-selector "gracePeriodSeconds" grace-period-seconds "labelSelector" label-selector "limit" limit "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-storagemigration-v1alpha1-collection-storage-version-migration
  "
  delete collection of StorageVersionMigration"
  ([] (delete-storagemigration-v1alpha1-collection-storage-version-migration nil))
  ([optional-params]
   (:data (delete-storagemigration-v1alpha1-collection-storage-version-migration-with-http-info optional-params))))

(defn delete-storagemigration-v1alpha1-storage-version-migration-with-http-info
  "
  delete a StorageVersionMigration"
  ([name ] (delete-storagemigration-v1alpha1-storage-version-migration-with-http-info name nil))
  ([name {:keys [pretty body dry-run grace-period-seconds orphan-dependents propagation-policy ]}]
   (call-api "/apis/storagemigration.k8s.io/v1alpha1/storageversionmigrations/{name}" :delete
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "gracePeriodSeconds" grace-period-seconds "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-storagemigration-v1alpha1-storage-version-migration
  "
  delete a StorageVersionMigration"
  ([name ] (delete-storagemigration-v1alpha1-storage-version-migration name nil))
  ([name optional-params]
   (:data (delete-storagemigration-v1alpha1-storage-version-migration-with-http-info name optional-params))))

(defn get-storagemigration-v1alpha1-api-resources-with-http-info
  "
  get available resources"
  []
  (call-api "/apis/storagemigration.k8s.io/v1alpha1/" :get
            {:path-params   {}
             :header-params {}
             :query-params  {}
             :form-params   {}
             :content-types ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
             :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
             :auth-names    ["BearerToken"]}))

(defn get-storagemigration-v1alpha1-api-resources
  "
  get available resources"
  []
  (:data (get-storagemigration-v1alpha1-api-resources-with-http-info)))

(defn list-storagemigration-v1alpha1-storage-version-migration-with-http-info
  "
  list or watch objects of kind StorageVersionMigration"
  ([] (list-storagemigration-v1alpha1-storage-version-migration-with-http-info nil))
  ([{:keys [pretty allow-watch-bookmarks continue field-selector label-selector limit resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/storagemigration.k8s.io/v1alpha1/storageversionmigrations" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-storagemigration-v1alpha1-storage-version-migration
  "
  list or watch objects of kind StorageVersionMigration"
  ([] (list-storagemigration-v1alpha1-storage-version-migration nil))
  ([optional-params]
   (:data (list-storagemigration-v1alpha1-storage-version-migration-with-http-info optional-params))))

(defn patch-storagemigration-v1alpha1-storage-version-migration-with-http-info
  "
  partially update the specified StorageVersionMigration"
  ([name body ] (patch-storagemigration-v1alpha1-storage-version-migration-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/storagemigration.k8s.io/v1alpha1/storageversionmigrations/{name}" :patch
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-storagemigration-v1alpha1-storage-version-migration
  "
  partially update the specified StorageVersionMigration"
  ([name body ] (patch-storagemigration-v1alpha1-storage-version-migration name body nil))
  ([name body optional-params]
   (:data (patch-storagemigration-v1alpha1-storage-version-migration-with-http-info name body optional-params))))

(defn patch-storagemigration-v1alpha1-storage-version-migration-status-with-http-info
  "
  partially update status of the specified StorageVersionMigration"
  ([name body ] (patch-storagemigration-v1alpha1-storage-version-migration-status-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/storagemigration.k8s.io/v1alpha1/storageversionmigrations/{name}/status" :patch
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-storagemigration-v1alpha1-storage-version-migration-status
  "
  partially update status of the specified StorageVersionMigration"
  ([name body ] (patch-storagemigration-v1alpha1-storage-version-migration-status name body nil))
  ([name body optional-params]
   (:data (patch-storagemigration-v1alpha1-storage-version-migration-status-with-http-info name body optional-params))))

(defn read-storagemigration-v1alpha1-storage-version-migration-with-http-info
  "
  read the specified StorageVersionMigration"
  ([name ] (read-storagemigration-v1alpha1-storage-version-migration-with-http-info name nil))
  ([name {:keys [pretty ]}]
   (call-api "/apis/storagemigration.k8s.io/v1alpha1/storageversionmigrations/{name}" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-storagemigration-v1alpha1-storage-version-migration
  "
  read the specified StorageVersionMigration"
  ([name ] (read-storagemigration-v1alpha1-storage-version-migration name nil))
  ([name optional-params]
   (:data (read-storagemigration-v1alpha1-storage-version-migration-with-http-info name optional-params))))

(defn read-storagemigration-v1alpha1-storage-version-migration-status-with-http-info
  "
  read status of the specified StorageVersionMigration"
  ([name ] (read-storagemigration-v1alpha1-storage-version-migration-status-with-http-info name nil))
  ([name {:keys [pretty ]}]
   (call-api "/apis/storagemigration.k8s.io/v1alpha1/storageversionmigrations/{name}/status" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-storagemigration-v1alpha1-storage-version-migration-status
  "
  read status of the specified StorageVersionMigration"
  ([name ] (read-storagemigration-v1alpha1-storage-version-migration-status name nil))
  ([name optional-params]
   (:data (read-storagemigration-v1alpha1-storage-version-migration-status-with-http-info name optional-params))))

(defn replace-storagemigration-v1alpha1-storage-version-migration-with-http-info
  "
  replace the specified StorageVersionMigration"
  ([name body ] (replace-storagemigration-v1alpha1-storage-version-migration-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/storagemigration.k8s.io/v1alpha1/storageversionmigrations/{name}" :put
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-storagemigration-v1alpha1-storage-version-migration
  "
  replace the specified StorageVersionMigration"
  ([name body ] (replace-storagemigration-v1alpha1-storage-version-migration name body nil))
  ([name body optional-params]
   (:data (replace-storagemigration-v1alpha1-storage-version-migration-with-http-info name body optional-params))))

(defn replace-storagemigration-v1alpha1-storage-version-migration-status-with-http-info
  "
  replace status of the specified StorageVersionMigration"
  ([name body ] (replace-storagemigration-v1alpha1-storage-version-migration-status-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/storagemigration.k8s.io/v1alpha1/storageversionmigrations/{name}/status" :put
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-storagemigration-v1alpha1-storage-version-migration-status
  "
  replace status of the specified StorageVersionMigration"
  ([name body ] (replace-storagemigration-v1alpha1-storage-version-migration-status name body nil))
  ([name body optional-params]
   (:data (replace-storagemigration-v1alpha1-storage-version-migration-status-with-http-info name body optional-params))))

(defn watch-storagemigration-v1alpha1-storage-version-migration-with-http-info
  "
  watch changes to an object of kind StorageVersionMigration. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name ] (watch-storagemigration-v1alpha1-storage-version-migration-with-http-info name nil))
  ([name {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/storagemigration.k8s.io/v1alpha1/watch/storageversionmigrations/{name}" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-storagemigration-v1alpha1-storage-version-migration
  "
  watch changes to an object of kind StorageVersionMigration. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name ] (watch-storagemigration-v1alpha1-storage-version-migration name nil))
  ([name optional-params]
   (:data (watch-storagemigration-v1alpha1-storage-version-migration-with-http-info name optional-params))))

(defn watch-storagemigration-v1alpha1-storage-version-migration-list-with-http-info
  "
  watch individual changes to a list of StorageVersionMigration. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-storagemigration-v1alpha1-storage-version-migration-list-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/storagemigration.k8s.io/v1alpha1/watch/storageversionmigrations" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-storagemigration-v1alpha1-storage-version-migration-list
  "
  watch individual changes to a list of StorageVersionMigration. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-storagemigration-v1alpha1-storage-version-migration-list nil))
  ([optional-params]
   (:data (watch-storagemigration-v1alpha1-storage-version-migration-list-with-http-info optional-params))))

