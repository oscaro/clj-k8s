(ns kubernetes.api.resource-v-alpha-
  (:require [kubernetes.core :refer [call-api check-required-params with-collection-format]])
  (:import (java.io File)))

(defn create-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info
  "
  create a PodSchedulingContext"
  ([namespace body ] (create-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info namespace body nil))
  ([namespace body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/podschedulingcontexts" :post
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn create-resource-v1alpha2-namespaced-pod-scheduling-context
  "
  create a PodSchedulingContext"
  ([namespace body ] (create-resource-v1alpha2-namespaced-pod-scheduling-context namespace body nil))
  ([namespace body optional-params]
   (:data (create-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info namespace body optional-params))))

(defn create-resource-v1alpha2-namespaced-resource-claim-with-http-info
  "
  create a ResourceClaim"
  ([namespace body ] (create-resource-v1alpha2-namespaced-resource-claim-with-http-info namespace body nil))
  ([namespace body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaims" :post
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn create-resource-v1alpha2-namespaced-resource-claim
  "
  create a ResourceClaim"
  ([namespace body ] (create-resource-v1alpha2-namespaced-resource-claim namespace body nil))
  ([namespace body optional-params]
   (:data (create-resource-v1alpha2-namespaced-resource-claim-with-http-info namespace body optional-params))))

(defn create-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info
  "
  create ResourceClaimParameters"
  ([namespace body ] (create-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info namespace body nil))
  ([namespace body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaimparameters" :post
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn create-resource-v1alpha2-namespaced-resource-claim-parameters
  "
  create ResourceClaimParameters"
  ([namespace body ] (create-resource-v1alpha2-namespaced-resource-claim-parameters namespace body nil))
  ([namespace body optional-params]
   (:data (create-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info namespace body optional-params))))

(defn create-resource-v1alpha2-namespaced-resource-claim-template-with-http-info
  "
  create a ResourceClaimTemplate"
  ([namespace body ] (create-resource-v1alpha2-namespaced-resource-claim-template-with-http-info namespace body nil))
  ([namespace body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaimtemplates" :post
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn create-resource-v1alpha2-namespaced-resource-claim-template
  "
  create a ResourceClaimTemplate"
  ([namespace body ] (create-resource-v1alpha2-namespaced-resource-claim-template namespace body nil))
  ([namespace body optional-params]
   (:data (create-resource-v1alpha2-namespaced-resource-claim-template-with-http-info namespace body optional-params))))

(defn create-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info
  "
  create ResourceClassParameters"
  ([namespace body ] (create-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info namespace body nil))
  ([namespace body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclassparameters" :post
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn create-resource-v1alpha2-namespaced-resource-class-parameters
  "
  create ResourceClassParameters"
  ([namespace body ] (create-resource-v1alpha2-namespaced-resource-class-parameters namespace body nil))
  ([namespace body optional-params]
   (:data (create-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info namespace body optional-params))))

(defn create-resource-v1alpha2-resource-class-with-http-info
  "
  create a ResourceClass"
  ([body ] (create-resource-v1alpha2-resource-class-with-http-info body nil))
  ([body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceclasses" :post
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn create-resource-v1alpha2-resource-class
  "
  create a ResourceClass"
  ([body ] (create-resource-v1alpha2-resource-class body nil))
  ([body optional-params]
   (:data (create-resource-v1alpha2-resource-class-with-http-info body optional-params))))

(defn create-resource-v1alpha2-resource-slice-with-http-info
  "
  create a ResourceSlice"
  ([body ] (create-resource-v1alpha2-resource-slice-with-http-info body nil))
  ([body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceslices" :post
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn create-resource-v1alpha2-resource-slice
  "
  create a ResourceSlice"
  ([body ] (create-resource-v1alpha2-resource-slice body nil))
  ([body optional-params]
   (:data (create-resource-v1alpha2-resource-slice-with-http-info body optional-params))))

(defn delete-resource-v1alpha2-collection-namespaced-pod-scheduling-context-with-http-info
  "
  delete collection of PodSchedulingContext"
  ([namespace ] (delete-resource-v1alpha2-collection-namespaced-pod-scheduling-context-with-http-info namespace nil))
  ([namespace {:keys [pretty body continue dry-run field-selector grace-period-seconds label-selector limit orphan-dependents propagation-policy resource-version resource-version-match send-initial-events timeout-seconds ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/podschedulingcontexts" :delete
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "continue" continue "dryRun" dry-run "fieldSelector" field-selector "gracePeriodSeconds" grace-period-seconds "labelSelector" label-selector "limit" limit "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-resource-v1alpha2-collection-namespaced-pod-scheduling-context
  "
  delete collection of PodSchedulingContext"
  ([namespace ] (delete-resource-v1alpha2-collection-namespaced-pod-scheduling-context namespace nil))
  ([namespace optional-params]
   (:data (delete-resource-v1alpha2-collection-namespaced-pod-scheduling-context-with-http-info namespace optional-params))))

(defn delete-resource-v1alpha2-collection-namespaced-resource-claim-with-http-info
  "
  delete collection of ResourceClaim"
  ([namespace ] (delete-resource-v1alpha2-collection-namespaced-resource-claim-with-http-info namespace nil))
  ([namespace {:keys [pretty body continue dry-run field-selector grace-period-seconds label-selector limit orphan-dependents propagation-policy resource-version resource-version-match send-initial-events timeout-seconds ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaims" :delete
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "continue" continue "dryRun" dry-run "fieldSelector" field-selector "gracePeriodSeconds" grace-period-seconds "labelSelector" label-selector "limit" limit "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-resource-v1alpha2-collection-namespaced-resource-claim
  "
  delete collection of ResourceClaim"
  ([namespace ] (delete-resource-v1alpha2-collection-namespaced-resource-claim namespace nil))
  ([namespace optional-params]
   (:data (delete-resource-v1alpha2-collection-namespaced-resource-claim-with-http-info namespace optional-params))))

(defn delete-resource-v1alpha2-collection-namespaced-resource-claim-parameters-with-http-info
  "
  delete collection of ResourceClaimParameters"
  ([namespace ] (delete-resource-v1alpha2-collection-namespaced-resource-claim-parameters-with-http-info namespace nil))
  ([namespace {:keys [pretty body continue dry-run field-selector grace-period-seconds label-selector limit orphan-dependents propagation-policy resource-version resource-version-match send-initial-events timeout-seconds ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaimparameters" :delete
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "continue" continue "dryRun" dry-run "fieldSelector" field-selector "gracePeriodSeconds" grace-period-seconds "labelSelector" label-selector "limit" limit "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-resource-v1alpha2-collection-namespaced-resource-claim-parameters
  "
  delete collection of ResourceClaimParameters"
  ([namespace ] (delete-resource-v1alpha2-collection-namespaced-resource-claim-parameters namespace nil))
  ([namespace optional-params]
   (:data (delete-resource-v1alpha2-collection-namespaced-resource-claim-parameters-with-http-info namespace optional-params))))

(defn delete-resource-v1alpha2-collection-namespaced-resource-claim-template-with-http-info
  "
  delete collection of ResourceClaimTemplate"
  ([namespace ] (delete-resource-v1alpha2-collection-namespaced-resource-claim-template-with-http-info namespace nil))
  ([namespace {:keys [pretty body continue dry-run field-selector grace-period-seconds label-selector limit orphan-dependents propagation-policy resource-version resource-version-match send-initial-events timeout-seconds ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaimtemplates" :delete
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "continue" continue "dryRun" dry-run "fieldSelector" field-selector "gracePeriodSeconds" grace-period-seconds "labelSelector" label-selector "limit" limit "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-resource-v1alpha2-collection-namespaced-resource-claim-template
  "
  delete collection of ResourceClaimTemplate"
  ([namespace ] (delete-resource-v1alpha2-collection-namespaced-resource-claim-template namespace nil))
  ([namespace optional-params]
   (:data (delete-resource-v1alpha2-collection-namespaced-resource-claim-template-with-http-info namespace optional-params))))

(defn delete-resource-v1alpha2-collection-namespaced-resource-class-parameters-with-http-info
  "
  delete collection of ResourceClassParameters"
  ([namespace ] (delete-resource-v1alpha2-collection-namespaced-resource-class-parameters-with-http-info namespace nil))
  ([namespace {:keys [pretty body continue dry-run field-selector grace-period-seconds label-selector limit orphan-dependents propagation-policy resource-version resource-version-match send-initial-events timeout-seconds ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclassparameters" :delete
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "continue" continue "dryRun" dry-run "fieldSelector" field-selector "gracePeriodSeconds" grace-period-seconds "labelSelector" label-selector "limit" limit "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-resource-v1alpha2-collection-namespaced-resource-class-parameters
  "
  delete collection of ResourceClassParameters"
  ([namespace ] (delete-resource-v1alpha2-collection-namespaced-resource-class-parameters namespace nil))
  ([namespace optional-params]
   (:data (delete-resource-v1alpha2-collection-namespaced-resource-class-parameters-with-http-info namespace optional-params))))

(defn delete-resource-v1alpha2-collection-resource-class-with-http-info
  "
  delete collection of ResourceClass"
  ([] (delete-resource-v1alpha2-collection-resource-class-with-http-info nil))
  ([{:keys [pretty body continue dry-run field-selector grace-period-seconds label-selector limit orphan-dependents propagation-policy resource-version resource-version-match send-initial-events timeout-seconds ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceclasses" :delete
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "continue" continue "dryRun" dry-run "fieldSelector" field-selector "gracePeriodSeconds" grace-period-seconds "labelSelector" label-selector "limit" limit "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-resource-v1alpha2-collection-resource-class
  "
  delete collection of ResourceClass"
  ([] (delete-resource-v1alpha2-collection-resource-class nil))
  ([optional-params]
   (:data (delete-resource-v1alpha2-collection-resource-class-with-http-info optional-params))))

(defn delete-resource-v1alpha2-collection-resource-slice-with-http-info
  "
  delete collection of ResourceSlice"
  ([] (delete-resource-v1alpha2-collection-resource-slice-with-http-info nil))
  ([{:keys [pretty body continue dry-run field-selector grace-period-seconds label-selector limit orphan-dependents propagation-policy resource-version resource-version-match send-initial-events timeout-seconds ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceslices" :delete
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "continue" continue "dryRun" dry-run "fieldSelector" field-selector "gracePeriodSeconds" grace-period-seconds "labelSelector" label-selector "limit" limit "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-resource-v1alpha2-collection-resource-slice
  "
  delete collection of ResourceSlice"
  ([] (delete-resource-v1alpha2-collection-resource-slice nil))
  ([optional-params]
   (:data (delete-resource-v1alpha2-collection-resource-slice-with-http-info optional-params))))

(defn delete-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info
  "
  delete a PodSchedulingContext"
  ([name namespace ] (delete-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info name namespace nil))
  ([name namespace {:keys [pretty body dry-run grace-period-seconds orphan-dependents propagation-policy ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/podschedulingcontexts/{name}" :delete
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "gracePeriodSeconds" grace-period-seconds "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-resource-v1alpha2-namespaced-pod-scheduling-context
  "
  delete a PodSchedulingContext"
  ([name namespace ] (delete-resource-v1alpha2-namespaced-pod-scheduling-context name namespace nil))
  ([name namespace optional-params]
   (:data (delete-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info name namespace optional-params))))

(defn delete-resource-v1alpha2-namespaced-resource-claim-with-http-info
  "
  delete a ResourceClaim"
  ([name namespace ] (delete-resource-v1alpha2-namespaced-resource-claim-with-http-info name namespace nil))
  ([name namespace {:keys [pretty body dry-run grace-period-seconds orphan-dependents propagation-policy ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaims/{name}" :delete
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "gracePeriodSeconds" grace-period-seconds "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-resource-v1alpha2-namespaced-resource-claim
  "
  delete a ResourceClaim"
  ([name namespace ] (delete-resource-v1alpha2-namespaced-resource-claim name namespace nil))
  ([name namespace optional-params]
   (:data (delete-resource-v1alpha2-namespaced-resource-claim-with-http-info name namespace optional-params))))

(defn delete-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info
  "
  delete ResourceClaimParameters"
  ([name namespace ] (delete-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info name namespace nil))
  ([name namespace {:keys [pretty body dry-run grace-period-seconds orphan-dependents propagation-policy ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaimparameters/{name}" :delete
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "gracePeriodSeconds" grace-period-seconds "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-resource-v1alpha2-namespaced-resource-claim-parameters
  "
  delete ResourceClaimParameters"
  ([name namespace ] (delete-resource-v1alpha2-namespaced-resource-claim-parameters name namespace nil))
  ([name namespace optional-params]
   (:data (delete-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info name namespace optional-params))))

(defn delete-resource-v1alpha2-namespaced-resource-claim-template-with-http-info
  "
  delete a ResourceClaimTemplate"
  ([name namespace ] (delete-resource-v1alpha2-namespaced-resource-claim-template-with-http-info name namespace nil))
  ([name namespace {:keys [pretty body dry-run grace-period-seconds orphan-dependents propagation-policy ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaimtemplates/{name}" :delete
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "gracePeriodSeconds" grace-period-seconds "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-resource-v1alpha2-namespaced-resource-claim-template
  "
  delete a ResourceClaimTemplate"
  ([name namespace ] (delete-resource-v1alpha2-namespaced-resource-claim-template name namespace nil))
  ([name namespace optional-params]
   (:data (delete-resource-v1alpha2-namespaced-resource-claim-template-with-http-info name namespace optional-params))))

(defn delete-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info
  "
  delete ResourceClassParameters"
  ([name namespace ] (delete-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info name namespace nil))
  ([name namespace {:keys [pretty body dry-run grace-period-seconds orphan-dependents propagation-policy ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclassparameters/{name}" :delete
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "gracePeriodSeconds" grace-period-seconds "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-resource-v1alpha2-namespaced-resource-class-parameters
  "
  delete ResourceClassParameters"
  ([name namespace ] (delete-resource-v1alpha2-namespaced-resource-class-parameters name namespace nil))
  ([name namespace optional-params]
   (:data (delete-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info name namespace optional-params))))

(defn delete-resource-v1alpha2-resource-class-with-http-info
  "
  delete a ResourceClass"
  ([name ] (delete-resource-v1alpha2-resource-class-with-http-info name nil))
  ([name {:keys [pretty body dry-run grace-period-seconds orphan-dependents propagation-policy ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceclasses/{name}" :delete
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "gracePeriodSeconds" grace-period-seconds "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-resource-v1alpha2-resource-class
  "
  delete a ResourceClass"
  ([name ] (delete-resource-v1alpha2-resource-class name nil))
  ([name optional-params]
   (:data (delete-resource-v1alpha2-resource-class-with-http-info name optional-params))))

(defn delete-resource-v1alpha2-resource-slice-with-http-info
  "
  delete a ResourceSlice"
  ([name ] (delete-resource-v1alpha2-resource-slice-with-http-info name nil))
  ([name {:keys [pretty body dry-run grace-period-seconds orphan-dependents propagation-policy ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceslices/{name}" :delete
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "gracePeriodSeconds" grace-period-seconds "orphanDependents" orphan-dependents "propagationPolicy" propagation-policy }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn delete-resource-v1alpha2-resource-slice
  "
  delete a ResourceSlice"
  ([name ] (delete-resource-v1alpha2-resource-slice name nil))
  ([name optional-params]
   (:data (delete-resource-v1alpha2-resource-slice-with-http-info name optional-params))))

(defn get-resource-v1alpha2-api-resources-with-http-info
  "
  get available resources"
  []
  (call-api "/apis/resource.k8s.io/v1alpha2/" :get
            {:path-params   {}
             :header-params {}
             :query-params  {}
             :form-params   {}
             :content-types ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
             :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
             :auth-names    ["BearerToken"]}))

(defn get-resource-v1alpha2-api-resources
  "
  get available resources"
  []
  (:data (get-resource-v1alpha2-api-resources-with-http-info)))

(defn list-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info
  "
  list or watch objects of kind PodSchedulingContext"
  ([namespace ] (list-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info namespace nil))
  ([namespace {:keys [pretty allow-watch-bookmarks continue field-selector label-selector limit resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/podschedulingcontexts" :get
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-resource-v1alpha2-namespaced-pod-scheduling-context
  "
  list or watch objects of kind PodSchedulingContext"
  ([namespace ] (list-resource-v1alpha2-namespaced-pod-scheduling-context namespace nil))
  ([namespace optional-params]
   (:data (list-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info namespace optional-params))))

(defn list-resource-v1alpha2-namespaced-resource-claim-with-http-info
  "
  list or watch objects of kind ResourceClaim"
  ([namespace ] (list-resource-v1alpha2-namespaced-resource-claim-with-http-info namespace nil))
  ([namespace {:keys [pretty allow-watch-bookmarks continue field-selector label-selector limit resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaims" :get
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-resource-v1alpha2-namespaced-resource-claim
  "
  list or watch objects of kind ResourceClaim"
  ([namespace ] (list-resource-v1alpha2-namespaced-resource-claim namespace nil))
  ([namespace optional-params]
   (:data (list-resource-v1alpha2-namespaced-resource-claim-with-http-info namespace optional-params))))

(defn list-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info
  "
  list or watch objects of kind ResourceClaimParameters"
  ([namespace ] (list-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info namespace nil))
  ([namespace {:keys [pretty allow-watch-bookmarks continue field-selector label-selector limit resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaimparameters" :get
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-resource-v1alpha2-namespaced-resource-claim-parameters
  "
  list or watch objects of kind ResourceClaimParameters"
  ([namespace ] (list-resource-v1alpha2-namespaced-resource-claim-parameters namespace nil))
  ([namespace optional-params]
   (:data (list-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info namespace optional-params))))

(defn list-resource-v1alpha2-namespaced-resource-claim-template-with-http-info
  "
  list or watch objects of kind ResourceClaimTemplate"
  ([namespace ] (list-resource-v1alpha2-namespaced-resource-claim-template-with-http-info namespace nil))
  ([namespace {:keys [pretty allow-watch-bookmarks continue field-selector label-selector limit resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaimtemplates" :get
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-resource-v1alpha2-namespaced-resource-claim-template
  "
  list or watch objects of kind ResourceClaimTemplate"
  ([namespace ] (list-resource-v1alpha2-namespaced-resource-claim-template namespace nil))
  ([namespace optional-params]
   (:data (list-resource-v1alpha2-namespaced-resource-claim-template-with-http-info namespace optional-params))))

(defn list-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info
  "
  list or watch objects of kind ResourceClassParameters"
  ([namespace ] (list-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info namespace nil))
  ([namespace {:keys [pretty allow-watch-bookmarks continue field-selector label-selector limit resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclassparameters" :get
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-resource-v1alpha2-namespaced-resource-class-parameters
  "
  list or watch objects of kind ResourceClassParameters"
  ([namespace ] (list-resource-v1alpha2-namespaced-resource-class-parameters namespace nil))
  ([namespace optional-params]
   (:data (list-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info namespace optional-params))))

(defn list-resource-v1alpha2-pod-scheduling-context-for-all-namespaces-with-http-info
  "
  list or watch objects of kind PodSchedulingContext"
  ([] (list-resource-v1alpha2-pod-scheduling-context-for-all-namespaces-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/podschedulingcontexts" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-resource-v1alpha2-pod-scheduling-context-for-all-namespaces
  "
  list or watch objects of kind PodSchedulingContext"
  ([] (list-resource-v1alpha2-pod-scheduling-context-for-all-namespaces nil))
  ([optional-params]
   (:data (list-resource-v1alpha2-pod-scheduling-context-for-all-namespaces-with-http-info optional-params))))

(defn list-resource-v1alpha2-resource-claim-for-all-namespaces-with-http-info
  "
  list or watch objects of kind ResourceClaim"
  ([] (list-resource-v1alpha2-resource-claim-for-all-namespaces-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceclaims" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-resource-v1alpha2-resource-claim-for-all-namespaces
  "
  list or watch objects of kind ResourceClaim"
  ([] (list-resource-v1alpha2-resource-claim-for-all-namespaces nil))
  ([optional-params]
   (:data (list-resource-v1alpha2-resource-claim-for-all-namespaces-with-http-info optional-params))))

(defn list-resource-v1alpha2-resource-claim-parameters-for-all-namespaces-with-http-info
  "
  list or watch objects of kind ResourceClaimParameters"
  ([] (list-resource-v1alpha2-resource-claim-parameters-for-all-namespaces-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceclaimparameters" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-resource-v1alpha2-resource-claim-parameters-for-all-namespaces
  "
  list or watch objects of kind ResourceClaimParameters"
  ([] (list-resource-v1alpha2-resource-claim-parameters-for-all-namespaces nil))
  ([optional-params]
   (:data (list-resource-v1alpha2-resource-claim-parameters-for-all-namespaces-with-http-info optional-params))))

(defn list-resource-v1alpha2-resource-claim-template-for-all-namespaces-with-http-info
  "
  list or watch objects of kind ResourceClaimTemplate"
  ([] (list-resource-v1alpha2-resource-claim-template-for-all-namespaces-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceclaimtemplates" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-resource-v1alpha2-resource-claim-template-for-all-namespaces
  "
  list or watch objects of kind ResourceClaimTemplate"
  ([] (list-resource-v1alpha2-resource-claim-template-for-all-namespaces nil))
  ([optional-params]
   (:data (list-resource-v1alpha2-resource-claim-template-for-all-namespaces-with-http-info optional-params))))

(defn list-resource-v1alpha2-resource-class-with-http-info
  "
  list or watch objects of kind ResourceClass"
  ([] (list-resource-v1alpha2-resource-class-with-http-info nil))
  ([{:keys [pretty allow-watch-bookmarks continue field-selector label-selector limit resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceclasses" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-resource-v1alpha2-resource-class
  "
  list or watch objects of kind ResourceClass"
  ([] (list-resource-v1alpha2-resource-class nil))
  ([optional-params]
   (:data (list-resource-v1alpha2-resource-class-with-http-info optional-params))))

(defn list-resource-v1alpha2-resource-class-parameters-for-all-namespaces-with-http-info
  "
  list or watch objects of kind ResourceClassParameters"
  ([] (list-resource-v1alpha2-resource-class-parameters-for-all-namespaces-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceclassparameters" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-resource-v1alpha2-resource-class-parameters-for-all-namespaces
  "
  list or watch objects of kind ResourceClassParameters"
  ([] (list-resource-v1alpha2-resource-class-parameters-for-all-namespaces nil))
  ([optional-params]
   (:data (list-resource-v1alpha2-resource-class-parameters-for-all-namespaces-with-http-info optional-params))))

(defn list-resource-v1alpha2-resource-slice-with-http-info
  "
  list or watch objects of kind ResourceSlice"
  ([] (list-resource-v1alpha2-resource-slice-with-http-info nil))
  ([{:keys [pretty allow-watch-bookmarks continue field-selector label-selector limit resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceslices" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"pretty" pretty "allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn list-resource-v1alpha2-resource-slice
  "
  list or watch objects of kind ResourceSlice"
  ([] (list-resource-v1alpha2-resource-slice nil))
  ([optional-params]
   (:data (list-resource-v1alpha2-resource-slice-with-http-info optional-params))))

(defn patch-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info
  "
  partially update the specified PodSchedulingContext"
  ([name namespace body ] (patch-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info name namespace body nil))
  ([name namespace body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/podschedulingcontexts/{name}" :patch
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-resource-v1alpha2-namespaced-pod-scheduling-context
  "
  partially update the specified PodSchedulingContext"
  ([name namespace body ] (patch-resource-v1alpha2-namespaced-pod-scheduling-context name namespace body nil))
  ([name namespace body optional-params]
   (:data (patch-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info name namespace body optional-params))))

(defn patch-resource-v1alpha2-namespaced-pod-scheduling-context-status-with-http-info
  "
  partially update status of the specified PodSchedulingContext"
  ([name namespace body ] (patch-resource-v1alpha2-namespaced-pod-scheduling-context-status-with-http-info name namespace body nil))
  ([name namespace body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/podschedulingcontexts/{name}/status" :patch
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-resource-v1alpha2-namespaced-pod-scheduling-context-status
  "
  partially update status of the specified PodSchedulingContext"
  ([name namespace body ] (patch-resource-v1alpha2-namespaced-pod-scheduling-context-status name namespace body nil))
  ([name namespace body optional-params]
   (:data (patch-resource-v1alpha2-namespaced-pod-scheduling-context-status-with-http-info name namespace body optional-params))))

(defn patch-resource-v1alpha2-namespaced-resource-claim-with-http-info
  "
  partially update the specified ResourceClaim"
  ([name namespace body ] (patch-resource-v1alpha2-namespaced-resource-claim-with-http-info name namespace body nil))
  ([name namespace body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaims/{name}" :patch
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-resource-v1alpha2-namespaced-resource-claim
  "
  partially update the specified ResourceClaim"
  ([name namespace body ] (patch-resource-v1alpha2-namespaced-resource-claim name namespace body nil))
  ([name namespace body optional-params]
   (:data (patch-resource-v1alpha2-namespaced-resource-claim-with-http-info name namespace body optional-params))))

(defn patch-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info
  "
  partially update the specified ResourceClaimParameters"
  ([name namespace body ] (patch-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info name namespace body nil))
  ([name namespace body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaimparameters/{name}" :patch
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-resource-v1alpha2-namespaced-resource-claim-parameters
  "
  partially update the specified ResourceClaimParameters"
  ([name namespace body ] (patch-resource-v1alpha2-namespaced-resource-claim-parameters name namespace body nil))
  ([name namespace body optional-params]
   (:data (patch-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info name namespace body optional-params))))

(defn patch-resource-v1alpha2-namespaced-resource-claim-status-with-http-info
  "
  partially update status of the specified ResourceClaim"
  ([name namespace body ] (patch-resource-v1alpha2-namespaced-resource-claim-status-with-http-info name namespace body nil))
  ([name namespace body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaims/{name}/status" :patch
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-resource-v1alpha2-namespaced-resource-claim-status
  "
  partially update status of the specified ResourceClaim"
  ([name namespace body ] (patch-resource-v1alpha2-namespaced-resource-claim-status name namespace body nil))
  ([name namespace body optional-params]
   (:data (patch-resource-v1alpha2-namespaced-resource-claim-status-with-http-info name namespace body optional-params))))

(defn patch-resource-v1alpha2-namespaced-resource-claim-template-with-http-info
  "
  partially update the specified ResourceClaimTemplate"
  ([name namespace body ] (patch-resource-v1alpha2-namespaced-resource-claim-template-with-http-info name namespace body nil))
  ([name namespace body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaimtemplates/{name}" :patch
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-resource-v1alpha2-namespaced-resource-claim-template
  "
  partially update the specified ResourceClaimTemplate"
  ([name namespace body ] (patch-resource-v1alpha2-namespaced-resource-claim-template name namespace body nil))
  ([name namespace body optional-params]
   (:data (patch-resource-v1alpha2-namespaced-resource-claim-template-with-http-info name namespace body optional-params))))

(defn patch-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info
  "
  partially update the specified ResourceClassParameters"
  ([name namespace body ] (patch-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info name namespace body nil))
  ([name namespace body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclassparameters/{name}" :patch
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-resource-v1alpha2-namespaced-resource-class-parameters
  "
  partially update the specified ResourceClassParameters"
  ([name namespace body ] (patch-resource-v1alpha2-namespaced-resource-class-parameters name namespace body nil))
  ([name namespace body optional-params]
   (:data (patch-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info name namespace body optional-params))))

(defn patch-resource-v1alpha2-resource-class-with-http-info
  "
  partially update the specified ResourceClass"
  ([name body ] (patch-resource-v1alpha2-resource-class-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceclasses/{name}" :patch
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-resource-v1alpha2-resource-class
  "
  partially update the specified ResourceClass"
  ([name body ] (patch-resource-v1alpha2-resource-class name body nil))
  ([name body optional-params]
   (:data (patch-resource-v1alpha2-resource-class-with-http-info name body optional-params))))

(defn patch-resource-v1alpha2-resource-slice-with-http-info
  "
  partially update the specified ResourceSlice"
  ([name body ] (patch-resource-v1alpha2-resource-slice-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation force ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceslices/{name}" :patch
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation "force" force }
              :form-params   {}
              :body-param    body
              :content-types ["application/json-patch+json" "application/merge-patch+json" "application/strategic-merge-patch+json" "application/apply-patch+yaml"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn patch-resource-v1alpha2-resource-slice
  "
  partially update the specified ResourceSlice"
  ([name body ] (patch-resource-v1alpha2-resource-slice name body nil))
  ([name body optional-params]
   (:data (patch-resource-v1alpha2-resource-slice-with-http-info name body optional-params))))

(defn read-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info
  "
  read the specified PodSchedulingContext"
  ([name namespace ] (read-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info name namespace nil))
  ([name namespace {:keys [pretty ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/podschedulingcontexts/{name}" :get
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-resource-v1alpha2-namespaced-pod-scheduling-context
  "
  read the specified PodSchedulingContext"
  ([name namespace ] (read-resource-v1alpha2-namespaced-pod-scheduling-context name namespace nil))
  ([name namespace optional-params]
   (:data (read-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info name namespace optional-params))))

(defn read-resource-v1alpha2-namespaced-pod-scheduling-context-status-with-http-info
  "
  read status of the specified PodSchedulingContext"
  ([name namespace ] (read-resource-v1alpha2-namespaced-pod-scheduling-context-status-with-http-info name namespace nil))
  ([name namespace {:keys [pretty ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/podschedulingcontexts/{name}/status" :get
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-resource-v1alpha2-namespaced-pod-scheduling-context-status
  "
  read status of the specified PodSchedulingContext"
  ([name namespace ] (read-resource-v1alpha2-namespaced-pod-scheduling-context-status name namespace nil))
  ([name namespace optional-params]
   (:data (read-resource-v1alpha2-namespaced-pod-scheduling-context-status-with-http-info name namespace optional-params))))

(defn read-resource-v1alpha2-namespaced-resource-claim-with-http-info
  "
  read the specified ResourceClaim"
  ([name namespace ] (read-resource-v1alpha2-namespaced-resource-claim-with-http-info name namespace nil))
  ([name namespace {:keys [pretty ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaims/{name}" :get
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-resource-v1alpha2-namespaced-resource-claim
  "
  read the specified ResourceClaim"
  ([name namespace ] (read-resource-v1alpha2-namespaced-resource-claim name namespace nil))
  ([name namespace optional-params]
   (:data (read-resource-v1alpha2-namespaced-resource-claim-with-http-info name namespace optional-params))))

(defn read-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info
  "
  read the specified ResourceClaimParameters"
  ([name namespace ] (read-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info name namespace nil))
  ([name namespace {:keys [pretty ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaimparameters/{name}" :get
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-resource-v1alpha2-namespaced-resource-claim-parameters
  "
  read the specified ResourceClaimParameters"
  ([name namespace ] (read-resource-v1alpha2-namespaced-resource-claim-parameters name namespace nil))
  ([name namespace optional-params]
   (:data (read-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info name namespace optional-params))))

(defn read-resource-v1alpha2-namespaced-resource-claim-status-with-http-info
  "
  read status of the specified ResourceClaim"
  ([name namespace ] (read-resource-v1alpha2-namespaced-resource-claim-status-with-http-info name namespace nil))
  ([name namespace {:keys [pretty ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaims/{name}/status" :get
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-resource-v1alpha2-namespaced-resource-claim-status
  "
  read status of the specified ResourceClaim"
  ([name namespace ] (read-resource-v1alpha2-namespaced-resource-claim-status name namespace nil))
  ([name namespace optional-params]
   (:data (read-resource-v1alpha2-namespaced-resource-claim-status-with-http-info name namespace optional-params))))

(defn read-resource-v1alpha2-namespaced-resource-claim-template-with-http-info
  "
  read the specified ResourceClaimTemplate"
  ([name namespace ] (read-resource-v1alpha2-namespaced-resource-claim-template-with-http-info name namespace nil))
  ([name namespace {:keys [pretty ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaimtemplates/{name}" :get
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-resource-v1alpha2-namespaced-resource-claim-template
  "
  read the specified ResourceClaimTemplate"
  ([name namespace ] (read-resource-v1alpha2-namespaced-resource-claim-template name namespace nil))
  ([name namespace optional-params]
   (:data (read-resource-v1alpha2-namespaced-resource-claim-template-with-http-info name namespace optional-params))))

(defn read-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info
  "
  read the specified ResourceClassParameters"
  ([name namespace ] (read-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info name namespace nil))
  ([name namespace {:keys [pretty ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclassparameters/{name}" :get
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-resource-v1alpha2-namespaced-resource-class-parameters
  "
  read the specified ResourceClassParameters"
  ([name namespace ] (read-resource-v1alpha2-namespaced-resource-class-parameters name namespace nil))
  ([name namespace optional-params]
   (:data (read-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info name namespace optional-params))))

(defn read-resource-v1alpha2-resource-class-with-http-info
  "
  read the specified ResourceClass"
  ([name ] (read-resource-v1alpha2-resource-class-with-http-info name nil))
  ([name {:keys [pretty ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceclasses/{name}" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-resource-v1alpha2-resource-class
  "
  read the specified ResourceClass"
  ([name ] (read-resource-v1alpha2-resource-class name nil))
  ([name optional-params]
   (:data (read-resource-v1alpha2-resource-class-with-http-info name optional-params))))

(defn read-resource-v1alpha2-resource-slice-with-http-info
  "
  read the specified ResourceSlice"
  ([name ] (read-resource-v1alpha2-resource-slice-with-http-info name nil))
  ([name {:keys [pretty ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceslices/{name}" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn read-resource-v1alpha2-resource-slice
  "
  read the specified ResourceSlice"
  ([name ] (read-resource-v1alpha2-resource-slice name nil))
  ([name optional-params]
   (:data (read-resource-v1alpha2-resource-slice-with-http-info name optional-params))))

(defn replace-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info
  "
  replace the specified PodSchedulingContext"
  ([name namespace body ] (replace-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info name namespace body nil))
  ([name namespace body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/podschedulingcontexts/{name}" :put
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-resource-v1alpha2-namespaced-pod-scheduling-context
  "
  replace the specified PodSchedulingContext"
  ([name namespace body ] (replace-resource-v1alpha2-namespaced-pod-scheduling-context name namespace body nil))
  ([name namespace body optional-params]
   (:data (replace-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info name namespace body optional-params))))

(defn replace-resource-v1alpha2-namespaced-pod-scheduling-context-status-with-http-info
  "
  replace status of the specified PodSchedulingContext"
  ([name namespace body ] (replace-resource-v1alpha2-namespaced-pod-scheduling-context-status-with-http-info name namespace body nil))
  ([name namespace body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/podschedulingcontexts/{name}/status" :put
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-resource-v1alpha2-namespaced-pod-scheduling-context-status
  "
  replace status of the specified PodSchedulingContext"
  ([name namespace body ] (replace-resource-v1alpha2-namespaced-pod-scheduling-context-status name namespace body nil))
  ([name namespace body optional-params]
   (:data (replace-resource-v1alpha2-namespaced-pod-scheduling-context-status-with-http-info name namespace body optional-params))))

(defn replace-resource-v1alpha2-namespaced-resource-claim-with-http-info
  "
  replace the specified ResourceClaim"
  ([name namespace body ] (replace-resource-v1alpha2-namespaced-resource-claim-with-http-info name namespace body nil))
  ([name namespace body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaims/{name}" :put
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-resource-v1alpha2-namespaced-resource-claim
  "
  replace the specified ResourceClaim"
  ([name namespace body ] (replace-resource-v1alpha2-namespaced-resource-claim name namespace body nil))
  ([name namespace body optional-params]
   (:data (replace-resource-v1alpha2-namespaced-resource-claim-with-http-info name namespace body optional-params))))

(defn replace-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info
  "
  replace the specified ResourceClaimParameters"
  ([name namespace body ] (replace-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info name namespace body nil))
  ([name namespace body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaimparameters/{name}" :put
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-resource-v1alpha2-namespaced-resource-claim-parameters
  "
  replace the specified ResourceClaimParameters"
  ([name namespace body ] (replace-resource-v1alpha2-namespaced-resource-claim-parameters name namespace body nil))
  ([name namespace body optional-params]
   (:data (replace-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info name namespace body optional-params))))

(defn replace-resource-v1alpha2-namespaced-resource-claim-status-with-http-info
  "
  replace status of the specified ResourceClaim"
  ([name namespace body ] (replace-resource-v1alpha2-namespaced-resource-claim-status-with-http-info name namespace body nil))
  ([name namespace body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaims/{name}/status" :put
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-resource-v1alpha2-namespaced-resource-claim-status
  "
  replace status of the specified ResourceClaim"
  ([name namespace body ] (replace-resource-v1alpha2-namespaced-resource-claim-status name namespace body nil))
  ([name namespace body optional-params]
   (:data (replace-resource-v1alpha2-namespaced-resource-claim-status-with-http-info name namespace body optional-params))))

(defn replace-resource-v1alpha2-namespaced-resource-claim-template-with-http-info
  "
  replace the specified ResourceClaimTemplate"
  ([name namespace body ] (replace-resource-v1alpha2-namespaced-resource-claim-template-with-http-info name namespace body nil))
  ([name namespace body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclaimtemplates/{name}" :put
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-resource-v1alpha2-namespaced-resource-claim-template
  "
  replace the specified ResourceClaimTemplate"
  ([name namespace body ] (replace-resource-v1alpha2-namespaced-resource-claim-template name namespace body nil))
  ([name namespace body optional-params]
   (:data (replace-resource-v1alpha2-namespaced-resource-claim-template-with-http-info name namespace body optional-params))))

(defn replace-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info
  "
  replace the specified ResourceClassParameters"
  ([name namespace body ] (replace-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info name namespace body nil))
  ([name namespace body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/namespaces/{namespace}/resourceclassparameters/{name}" :put
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-resource-v1alpha2-namespaced-resource-class-parameters
  "
  replace the specified ResourceClassParameters"
  ([name namespace body ] (replace-resource-v1alpha2-namespaced-resource-class-parameters name namespace body nil))
  ([name namespace body optional-params]
   (:data (replace-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info name namespace body optional-params))))

(defn replace-resource-v1alpha2-resource-class-with-http-info
  "
  replace the specified ResourceClass"
  ([name body ] (replace-resource-v1alpha2-resource-class-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceclasses/{name}" :put
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-resource-v1alpha2-resource-class
  "
  replace the specified ResourceClass"
  ([name body ] (replace-resource-v1alpha2-resource-class name body nil))
  ([name body optional-params]
   (:data (replace-resource-v1alpha2-resource-class-with-http-info name body optional-params))))

(defn replace-resource-v1alpha2-resource-slice-with-http-info
  "
  replace the specified ResourceSlice"
  ([name body ] (replace-resource-v1alpha2-resource-slice-with-http-info name body nil))
  ([name body {:keys [pretty dry-run field-manager field-validation ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/resourceslices/{name}" :put
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"pretty" pretty "dryRun" dry-run "fieldManager" field-manager "fieldValidation" field-validation }
              :form-params   {}
              :body-param    body
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf"]
              :auth-names    ["BearerToken"]})))

(defn replace-resource-v1alpha2-resource-slice
  "
  replace the specified ResourceSlice"
  ([name body ] (replace-resource-v1alpha2-resource-slice name body nil))
  ([name body optional-params]
   (:data (replace-resource-v1alpha2-resource-slice-with-http-info name body optional-params))))

(defn watch-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info
  "
  watch changes to an object of kind PodSchedulingContext. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name namespace ] (watch-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info name namespace nil))
  ([name namespace {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/namespaces/{namespace}/podschedulingcontexts/{name}" :get
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-namespaced-pod-scheduling-context
  "
  watch changes to an object of kind PodSchedulingContext. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name namespace ] (watch-resource-v1alpha2-namespaced-pod-scheduling-context name namespace nil))
  ([name namespace optional-params]
   (:data (watch-resource-v1alpha2-namespaced-pod-scheduling-context-with-http-info name namespace optional-params))))

(defn watch-resource-v1alpha2-namespaced-pod-scheduling-context-list-with-http-info
  "
  watch individual changes to a list of PodSchedulingContext. deprecated: use the 'watch' parameter with a list operation instead."
  ([namespace ] (watch-resource-v1alpha2-namespaced-pod-scheduling-context-list-with-http-info namespace nil))
  ([namespace {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/namespaces/{namespace}/podschedulingcontexts" :get
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-namespaced-pod-scheduling-context-list
  "
  watch individual changes to a list of PodSchedulingContext. deprecated: use the 'watch' parameter with a list operation instead."
  ([namespace ] (watch-resource-v1alpha2-namespaced-pod-scheduling-context-list namespace nil))
  ([namespace optional-params]
   (:data (watch-resource-v1alpha2-namespaced-pod-scheduling-context-list-with-http-info namespace optional-params))))

(defn watch-resource-v1alpha2-namespaced-resource-claim-with-http-info
  "
  watch changes to an object of kind ResourceClaim. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name namespace ] (watch-resource-v1alpha2-namespaced-resource-claim-with-http-info name namespace nil))
  ([name namespace {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/namespaces/{namespace}/resourceclaims/{name}" :get
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-namespaced-resource-claim
  "
  watch changes to an object of kind ResourceClaim. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name namespace ] (watch-resource-v1alpha2-namespaced-resource-claim name namespace nil))
  ([name namespace optional-params]
   (:data (watch-resource-v1alpha2-namespaced-resource-claim-with-http-info name namespace optional-params))))

(defn watch-resource-v1alpha2-namespaced-resource-claim-list-with-http-info
  "
  watch individual changes to a list of ResourceClaim. deprecated: use the 'watch' parameter with a list operation instead."
  ([namespace ] (watch-resource-v1alpha2-namespaced-resource-claim-list-with-http-info namespace nil))
  ([namespace {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/namespaces/{namespace}/resourceclaims" :get
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-namespaced-resource-claim-list
  "
  watch individual changes to a list of ResourceClaim. deprecated: use the 'watch' parameter with a list operation instead."
  ([namespace ] (watch-resource-v1alpha2-namespaced-resource-claim-list namespace nil))
  ([namespace optional-params]
   (:data (watch-resource-v1alpha2-namespaced-resource-claim-list-with-http-info namespace optional-params))))

(defn watch-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info
  "
  watch changes to an object of kind ResourceClaimParameters. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name namespace ] (watch-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info name namespace nil))
  ([name namespace {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/namespaces/{namespace}/resourceclaimparameters/{name}" :get
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-namespaced-resource-claim-parameters
  "
  watch changes to an object of kind ResourceClaimParameters. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name namespace ] (watch-resource-v1alpha2-namespaced-resource-claim-parameters name namespace nil))
  ([name namespace optional-params]
   (:data (watch-resource-v1alpha2-namespaced-resource-claim-parameters-with-http-info name namespace optional-params))))

(defn watch-resource-v1alpha2-namespaced-resource-claim-parameters-list-with-http-info
  "
  watch individual changes to a list of ResourceClaimParameters. deprecated: use the 'watch' parameter with a list operation instead."
  ([namespace ] (watch-resource-v1alpha2-namespaced-resource-claim-parameters-list-with-http-info namespace nil))
  ([namespace {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/namespaces/{namespace}/resourceclaimparameters" :get
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-namespaced-resource-claim-parameters-list
  "
  watch individual changes to a list of ResourceClaimParameters. deprecated: use the 'watch' parameter with a list operation instead."
  ([namespace ] (watch-resource-v1alpha2-namespaced-resource-claim-parameters-list namespace nil))
  ([namespace optional-params]
   (:data (watch-resource-v1alpha2-namespaced-resource-claim-parameters-list-with-http-info namespace optional-params))))

(defn watch-resource-v1alpha2-namespaced-resource-claim-template-with-http-info
  "
  watch changes to an object of kind ResourceClaimTemplate. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name namespace ] (watch-resource-v1alpha2-namespaced-resource-claim-template-with-http-info name namespace nil))
  ([name namespace {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/namespaces/{namespace}/resourceclaimtemplates/{name}" :get
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-namespaced-resource-claim-template
  "
  watch changes to an object of kind ResourceClaimTemplate. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name namespace ] (watch-resource-v1alpha2-namespaced-resource-claim-template name namespace nil))
  ([name namespace optional-params]
   (:data (watch-resource-v1alpha2-namespaced-resource-claim-template-with-http-info name namespace optional-params))))

(defn watch-resource-v1alpha2-namespaced-resource-claim-template-list-with-http-info
  "
  watch individual changes to a list of ResourceClaimTemplate. deprecated: use the 'watch' parameter with a list operation instead."
  ([namespace ] (watch-resource-v1alpha2-namespaced-resource-claim-template-list-with-http-info namespace nil))
  ([namespace {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/namespaces/{namespace}/resourceclaimtemplates" :get
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-namespaced-resource-claim-template-list
  "
  watch individual changes to a list of ResourceClaimTemplate. deprecated: use the 'watch' parameter with a list operation instead."
  ([namespace ] (watch-resource-v1alpha2-namespaced-resource-claim-template-list namespace nil))
  ([namespace optional-params]
   (:data (watch-resource-v1alpha2-namespaced-resource-claim-template-list-with-http-info namespace optional-params))))

(defn watch-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info
  "
  watch changes to an object of kind ResourceClassParameters. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name namespace ] (watch-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info name namespace nil))
  ([name namespace {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/namespaces/{namespace}/resourceclassparameters/{name}" :get
             {:path-params   {"name" name "namespace" namespace }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-namespaced-resource-class-parameters
  "
  watch changes to an object of kind ResourceClassParameters. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name namespace ] (watch-resource-v1alpha2-namespaced-resource-class-parameters name namespace nil))
  ([name namespace optional-params]
   (:data (watch-resource-v1alpha2-namespaced-resource-class-parameters-with-http-info name namespace optional-params))))

(defn watch-resource-v1alpha2-namespaced-resource-class-parameters-list-with-http-info
  "
  watch individual changes to a list of ResourceClassParameters. deprecated: use the 'watch' parameter with a list operation instead."
  ([namespace ] (watch-resource-v1alpha2-namespaced-resource-class-parameters-list-with-http-info namespace nil))
  ([namespace {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/namespaces/{namespace}/resourceclassparameters" :get
             {:path-params   {"namespace" namespace }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-namespaced-resource-class-parameters-list
  "
  watch individual changes to a list of ResourceClassParameters. deprecated: use the 'watch' parameter with a list operation instead."
  ([namespace ] (watch-resource-v1alpha2-namespaced-resource-class-parameters-list namespace nil))
  ([namespace optional-params]
   (:data (watch-resource-v1alpha2-namespaced-resource-class-parameters-list-with-http-info namespace optional-params))))

(defn watch-resource-v1alpha2-pod-scheduling-context-list-for-all-namespaces-with-http-info
  "
  watch individual changes to a list of PodSchedulingContext. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-resource-v1alpha2-pod-scheduling-context-list-for-all-namespaces-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/podschedulingcontexts" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-pod-scheduling-context-list-for-all-namespaces
  "
  watch individual changes to a list of PodSchedulingContext. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-resource-v1alpha2-pod-scheduling-context-list-for-all-namespaces nil))
  ([optional-params]
   (:data (watch-resource-v1alpha2-pod-scheduling-context-list-for-all-namespaces-with-http-info optional-params))))

(defn watch-resource-v1alpha2-resource-claim-list-for-all-namespaces-with-http-info
  "
  watch individual changes to a list of ResourceClaim. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-resource-v1alpha2-resource-claim-list-for-all-namespaces-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/resourceclaims" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-resource-claim-list-for-all-namespaces
  "
  watch individual changes to a list of ResourceClaim. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-resource-v1alpha2-resource-claim-list-for-all-namespaces nil))
  ([optional-params]
   (:data (watch-resource-v1alpha2-resource-claim-list-for-all-namespaces-with-http-info optional-params))))

(defn watch-resource-v1alpha2-resource-claim-parameters-list-for-all-namespaces-with-http-info
  "
  watch individual changes to a list of ResourceClaimParameters. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-resource-v1alpha2-resource-claim-parameters-list-for-all-namespaces-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/resourceclaimparameters" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-resource-claim-parameters-list-for-all-namespaces
  "
  watch individual changes to a list of ResourceClaimParameters. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-resource-v1alpha2-resource-claim-parameters-list-for-all-namespaces nil))
  ([optional-params]
   (:data (watch-resource-v1alpha2-resource-claim-parameters-list-for-all-namespaces-with-http-info optional-params))))

(defn watch-resource-v1alpha2-resource-claim-template-list-for-all-namespaces-with-http-info
  "
  watch individual changes to a list of ResourceClaimTemplate. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-resource-v1alpha2-resource-claim-template-list-for-all-namespaces-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/resourceclaimtemplates" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-resource-claim-template-list-for-all-namespaces
  "
  watch individual changes to a list of ResourceClaimTemplate. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-resource-v1alpha2-resource-claim-template-list-for-all-namespaces nil))
  ([optional-params]
   (:data (watch-resource-v1alpha2-resource-claim-template-list-for-all-namespaces-with-http-info optional-params))))

(defn watch-resource-v1alpha2-resource-class-with-http-info
  "
  watch changes to an object of kind ResourceClass. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name ] (watch-resource-v1alpha2-resource-class-with-http-info name nil))
  ([name {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/resourceclasses/{name}" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-resource-class
  "
  watch changes to an object of kind ResourceClass. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name ] (watch-resource-v1alpha2-resource-class name nil))
  ([name optional-params]
   (:data (watch-resource-v1alpha2-resource-class-with-http-info name optional-params))))

(defn watch-resource-v1alpha2-resource-class-list-with-http-info
  "
  watch individual changes to a list of ResourceClass. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-resource-v1alpha2-resource-class-list-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/resourceclasses" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-resource-class-list
  "
  watch individual changes to a list of ResourceClass. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-resource-v1alpha2-resource-class-list nil))
  ([optional-params]
   (:data (watch-resource-v1alpha2-resource-class-list-with-http-info optional-params))))

(defn watch-resource-v1alpha2-resource-class-parameters-list-for-all-namespaces-with-http-info
  "
  watch individual changes to a list of ResourceClassParameters. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-resource-v1alpha2-resource-class-parameters-list-for-all-namespaces-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/resourceclassparameters" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-resource-class-parameters-list-for-all-namespaces
  "
  watch individual changes to a list of ResourceClassParameters. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-resource-v1alpha2-resource-class-parameters-list-for-all-namespaces nil))
  ([optional-params]
   (:data (watch-resource-v1alpha2-resource-class-parameters-list-for-all-namespaces-with-http-info optional-params))))

(defn watch-resource-v1alpha2-resource-slice-with-http-info
  "
  watch changes to an object of kind ResourceSlice. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name ] (watch-resource-v1alpha2-resource-slice-with-http-info name nil))
  ([name {:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/resourceslices/{name}" :get
             {:path-params   {"name" name }
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-resource-slice
  "
  watch changes to an object of kind ResourceSlice. deprecated: use the 'watch' parameter with a list operation instead, filtered to a single item with the 'fieldSelector' parameter."
  ([name ] (watch-resource-v1alpha2-resource-slice name nil))
  ([name optional-params]
   (:data (watch-resource-v1alpha2-resource-slice-with-http-info name optional-params))))

(defn watch-resource-v1alpha2-resource-slice-list-with-http-info
  "
  watch individual changes to a list of ResourceSlice. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-resource-v1alpha2-resource-slice-list-with-http-info nil))
  ([{:keys [allow-watch-bookmarks continue field-selector label-selector limit pretty resource-version resource-version-match send-initial-events timeout-seconds watch ]}]
   (call-api "/apis/resource.k8s.io/v1alpha2/watch/resourceslices" :get
             {:path-params   {}
              :header-params {}
              :query-params  {"allowWatchBookmarks" allow-watch-bookmarks "continue" continue "fieldSelector" field-selector "labelSelector" label-selector "limit" limit "pretty" pretty "resourceVersion" resource-version "resourceVersionMatch" resource-version-match "sendInitialEvents" send-initial-events "timeoutSeconds" timeout-seconds "watch" watch }
              :form-params   {}
              :content-types ["*/*"]
              :accepts       ["application/json" "application/yaml" "application/vnd.kubernetes.protobuf" "application/json;stream=watch" "application/vnd.kubernetes.protobuf;stream=watch"]
              :auth-names    ["BearerToken"]})))

(defn watch-resource-v1alpha2-resource-slice-list
  "
  watch individual changes to a list of ResourceSlice. deprecated: use the 'watch' parameter with a list operation instead."
  ([] (watch-resource-v1alpha2-resource-slice-list nil))
  ([optional-params]
   (:data (watch-resource-v1alpha2-resource-slice-list-with-http-info optional-params))))

