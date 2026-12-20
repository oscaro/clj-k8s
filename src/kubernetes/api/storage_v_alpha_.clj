(ns kubernetes.api.storage-v-alpha-
  (:require [kubernetes.core :refer [call-api check-required-params with-collection-format]])
  (:import (java.io File)))

(defn create-storage-v1alpha1-volume-attributes-class-with-http-info
  "
  create a VolumeAttributesClass"
  ([body ] (create-storage-v1alpha1-volume-attributes-class-with-http-info body nil))
  ([body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/storage.k8s.io/v1alpha1/volumeattributesclasses" :post
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn create-storage-v1alpha1-volume-attributes-class
  "
  create a VolumeAttributesClass"
  ([body ] (create-storage-v1alpha1-volume-attributes-class body nil))
  ([body optional-params]
   (:data (create-storage-v1alpha1-volume-attributes-class-with-http-info body optional-params))))

(defn delete-storage-v1alpha1-collection-volume-attributes-class-with-http-info
  "
  delete collection of VolumeAttributesClass"
  ([] (delete-storage-v1alpha1-collection-volume-attributes-class-with-http-info nil))
  ([{:keys [pretty body continue dry-run field-selector grace-period-seconds label-selector limit orphan-dependents propagation-policy resource-version resource-version-match send-initial-events timeout-seconds ]}]
   (call-api "/apis/storage.k8s.io/v1alpha1/volumeattributesclasses" :delete
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "continue" continue "dryRun" dry-run "fieldSelector" field-selector "gracePeriodSeconds" grace-period-seconds "labelSelector" label-selector "limit" limit "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-storage-v1alpha1-collection-volume-attributes-class
  "
  delete collection of VolumeAttributesClass"
  ([] (delete-storage-v1alpha1-collection-volume-attributes-class nil))
  ([optional-params]
   (:data (delete-storage-v1alpha1-collection-volume-attributes-class-with-http-info optional-params))))

(defn delete-storage-v1alpha1-volume-attributes-class-with-http-info
  "
  delete a VolumeAttributesClass"
  ([name ] (delete-storage-v1alpha1-volume-attributes-class-with-http-info name nil))
  ([name {:keys [pretty body dry-run grace-period-seconds orphan-dependents propagation-policy ]}]
   (call-api "/apis/storage.k8s.io/v1alpha1/volumeattributesclasses/{name}" :delete
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "gracePeriodSeconds" grace-period-seconds "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-storage-v1alpha1-volume-attributes-class
  "
  delete a VolumeAttributesClass"
  ([name ] (delete-storage-v1alpha1-volume-attributes-class name nil))
  ([name optional-params]
   (:data (delete-storage-v1alpha1-volume-attributes-class-with-http-info name optional-params))))

(defn get-storage-v1alpha1-api-resources-with-http-info
  "
  get available resources"
  []
  (call-api "/apis/storage.k8s.io/v1alpha1/" :get
            {:path-params   {}
             :header-params {}
             :query-params  {}
             :form-params   {}
             :content-types ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
             :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
             :auth-names    ["BearerToken"]}))

(defn get-storage-v1alpha1-api-resources
  "
  get available resources"
  []
  (:data (get-storage-v1alpha1-api-resources-with-http-info)))

(defn list-storage-v1alpha1-volume-attributes-class-with-http-info
  "
  list or watch objects of kind VolumeAttributesClass"
  ([] (list-storage-v1alpha1-volume-attributes-class-with-http-info nil))
  ([{:keys [pretty allow-watch-bookmarks continue field-selector label-selector limit resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/storage.k8s.io/v1alpha1/volumeattributesclasses" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-storage-v1alpha1-volume-attributes-class
  "
  list or watch objects of kind VolumeAttributesClass"
  ([] (list-storage-v1alpha1-volume-attributes-class nil))
  ([optional-params]
   (:data (list-storage-v1alpha1-volume-attributes-class-with-http-info optional-params))))

(defn patch-storage-v1alpha1-volume-attributes-class-with-http-info
  "
  partially update the specified VolumeAttributesClass"
  ([name body ] (patch-storage-v1alpha1-volume-attributes-class-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/storage.k8s.io/v1alpha1/volumeattributesclasses/{name}" :patch
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-storage-v1alpha1-volume-attributes-class
  "
  partially update the specified VolumeAttributesClass"
  ([name body ] (patch-storage-v1alpha1-volume-attributes-class name body nil))
  ([name body optional-params]
   (:data (patch-storage-v1alpha1-volume-attributes-class-with-http-info name body optional-params))))

(defn read-storage-v1alpha1-volume-attributes-class-with-http-info
  "
  read the specified VolumeAttributesClass"
  ([name ] (read-storage-v1alpha1-volume-attributes-class-with-http-info name nil))
  ([name {:keys [pretty ]}]
   (call-api "/apis/storage.k8s.io/v1alpha1/volumeattributesclasses/{name}" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-storage-v1alpha1-volume-attributes-class
  "
  read the specified VolumeAttributesClass"
  ([name ] (read-storage-v1alpha1-volume-attributes-class name nil))
  ([name optional-params]
   (:data (read-storage-v1alpha1-volume-attributes-class-with-http-info name optional-params))))

(defn replace-storage-v1alpha1-volume-attributes-class-with-http-info
  "
  replace the specified VolumeAttributesClass"
  ([name body ] (replace-storage-v1alpha1-volume-attributes-class-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/storage.k8s.io/v1alpha1/volumeattributesclasses/{name}" :put
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-storage-v1alpha1-volume-attributes-class
  "
  replace the specified VolumeAttributesClass"
  ([name body ] (replace-storage-v1alpha1-volume-attributes-class name body nil))
  ([name body optional-params]
   (:data (replace-storage-v1alpha1-volume-attributes-class-with-http-info name body optional-params))))

(defn watch-storage-v1alpha1-volume-attributes-class-with-http-info
  "
  watch changes to an object of kind VolumeAttributesClass. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name ] (watch-storage-v1alpha1-volume-attributes-class-with-http-info name nil))
  ([name {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/storage.k8s.io/v1alpha1/watch/volumeattributesclasses/{name}" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-storage-v1alpha1-volume-attributes-class
  "
  watch changes to an object of kind VolumeAttributesClass. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name ] (watch-storage-v1alpha1-volume-attributes-class name nil))
  ([name optional-params]
   (:data (watch-storage-v1alpha1-volume-attributes-class-with-http-info name optional-params))))

(defn watch-storage-v1alpha1-volume-attributes-class-list-with-http-info
  "
  watch individual changes to a list of VolumeAttributesClass. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-storage-v1alpha1-volume-attributes-class-list-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/storage.k8s.io/v1alpha1/watch/volumeattributesclasses" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-storage-v1alpha1-volume-attributes-class-list
  "
  watch individual changes to a list of VolumeAttributesClass. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-storage-v1alpha1-volume-attributes-class-list nil))
  ([optional-params]
   (:data (watch-storage-v1alpha1-volume-attributes-class-list-with-http-info optional-params))))

