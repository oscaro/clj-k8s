(ns clj-k8s.api
  (:require [yaml.core :as yaml]
            [clj-k8s.gke :as gke]
            [clj-k8s.utils :refer [find-named not-found->nil
                                   ->label-selector]]
            [clj-k8s.models :as models]
            [clj-k8s.resource :refer [defresource default-ns resolve-ns
                                      ->list-opts ->items]]
            [clojure.java.io :as io]
            [clojure.string :as str]
            [kubernetes.core :as k]
            [kubernetes.api.version :as kv]
            [kubernetes.api.core-v- :as kc]
            [kubernetes.api.batch-v- :as kb]))

;;; =====================================
;;;  Public API
;;; ====================================

;;; For application running in Kubernetes context only
(defonce ^:private default-k8s-svc-host (System/getenv "KUBERNETES_SERVICE_HOST"))
(defonce ^:private default-k8s-svc-port (System/getenv "KUBERNETES_SERVICE_PORT"))


(defonce ^:private default-cluster-service-account-dir
  "/var/run/secrets/kubernetes.io/serviceaccount")

;;; Kubernetes Token
(defonce ^:private token-from-env (str (System/getenv "KUBERNETES_TOKEN")))

;;; Honor `KUBECONFIG` before generating fallback one from
;;; the user `HOME`
(defonce ^:private default-kube-config-path
  (or (System/getenv "KUBECONFIG")
      (str (System/getenv "HOME") "/.kube/config")))

(def running-from-kube?
  "Detect if the application is currently running on k8s
   platform, or not"
  (and (.exists (io/file default-cluster-service-account-dir))
       (every? some? [default-k8s-svc-host default-k8s-svc-port])))

(defn- is-current-gke?
  "Detect if the current context is a GKE cluster.
   Logic is based on `gke_*` naming scheme"
  [current-context]
  (str/starts-with? (str current-context) "gke_"))

;;; Authentification

(defn- env-base-url
  "API server URL from the host and port given by Kubernetes to its pods"
  [host port]
  (format "https://%s:%s"
          (if (str/includes? host ":") (str "[" host "]") host)
          port))


(defn mk-client
  "Generic client builder

   There is several ways to instantiate the client:

   1. Without any arguments, the function will fetch several env variables
      to build the client. This method is useful for applications that run directly
      in a Kubernetes Pod, or for executions context where env variables are used for
      configurations, required env variables are:

      - `KUBERNETES_SERVICE_HOST` - the Kubernetes Service Endpoint
      - `KUBERNETES_SERVICE_PORT` - the Kubernetes Service Endpoint Port
      - `KUBERNETES_TOKEN`        - the actual Kubernetes token to be used
         See: https://docs.selectel.com/cloud/managed-kubernetes/instructions/service-account-token

   2. The more straightforward, and easy to setup is from a map spec directly, every
      elements are explicitly used for client building (probably this will be fetched
      from your component management system like Integrant.

   3. The last one is from, configuration file directly. The builder will auto-detect
      if the current context is a GKE cluster. If so, you'll need to be sure that the
      `GOOGLE_APPLICATION_CREDENTIALS` variable is set and corretly pointing to your SA
      for fetching token from API.

      WARN: If not running on GKE, you'll need to explicitly setup your token variable to use
      with your current context.

      Note: This methods is used by default if the builder isn't call with arguments
            AND all variables are not satisfied."
  {:added "1.25.8.2"}
  ([]
   (if (and default-k8s-svc-host default-k8s-svc-port (not-empty token-from-env))
     (models/validate ::models/kube-client
                      {:base-url  (env-base-url default-k8s-svc-host default-k8s-svc-port)
                       :auths     {"BearerToken" (str "Bearer " token-from-env)}
                       :namespace default-ns})
     (mk-client default-kube-config-path)))
  ([kube-config]
   (if (map? kube-config)
     (let [{:keys [base-url token namespace]} (models/validate ::models/kube-client-spec kube-config)]
       (models/validate ::models/kube-client
                        {:base-url base-url
                         :auths     {"BearerToken" (str "Bearer " token)}
                         :namespace (or namespace default-ns)}))
     (mk-client kube-config token-from-env)))
  ([kube-config token]
   (let [{:keys [clusters contexts current-context]}
         (yaml/from-file kube-config)
         context (find-named current-context contexts)
         cluster (find-named (get-in context [:context :cluster]) clusters)
         token (if (is-current-gke? current-context)
                 (gke/get-google-access-token)
                 token)]
     (models/validate ::models/kube-client
                      {:base-url  (get-in cluster [:cluster :server])
                       :auths     {"BearerToken" (str "Bearer " token)}
                       :namespace (get-in context [:context :namespace] default-ns)}))))

;;; Api Utils

(defmacro with-api-context
  "A helper macro to wrap *api-context*
   with default values."
  [api-context & body]
  `(let [api-context# ~api-context
         api-context# (-> k/*api-context*
                          (merge api-context#)
                          (assoc :auths (merge (:auths k/*api-context*) (:auths api-context#))))]
     (binding [k/*api-context* api-context#]
       ~@body)))


(defn active-ns [spec]
  (with-api-context spec
    (:namespace k/*api-context*)))


;;; Version

(defn cluster-version
  "Retrieve remote cluster build informations"
  {:added "1.25.8.2"}
  ([spec]
   (with-api-context spec
     (kv/get-code-version))))

;;; Namespaces

(defn create-namespace
  "Create a new namespace"
  {:added "1.25.8.2"}
  ([spec ns-spec] (create-namespace spec ns-spec {}))
  ([spec ns-spec opts]
   (let [ns-spec (if (string? ns-spec)
                   {:metadata {:name ns-spec}} ns-spec)]
     (with-api-context spec
       (kc/create-core-v1-namespace ns-spec opts)))))


(defn get-namespace
  "Retrieve informations about the selected namespace"
  {:added "1.25.8.2"}
  ([spec n] (get-namespace spec n {}))
  ([spec n opts]
   (with-api-context spec
     (not-found->nil
      (kc/read-core-v1-namespace n opts)))))


(defn delete-namespace
  "Delete the selected namespace"
  {:added "1.25.8.2"}
  ([spec ns] (delete-namespace spec ns {}))
  ([spec ns opts]
   (with-api-context spec
     (not-found->nil
      (kc/delete-core-v1-namespace ns opts)))))


(defresource {:api kubernetes.api.core-v- :group "core-v1" :kind "namespace"
              :namespaced? false :verbs [:list :update :patch]})

;;; Endpoints

(defn get-endpoints
  "Fetches the specified endpoints or
   returns nil if not found"
  {:added "1.25.8.2"}
  ([spec ep-name] (get-endpoints spec ep-name {}))
  ([spec ep-name opts]
   (with-api-context spec
     (not-found->nil
      (kc/read-core-v1-namespaced-endpoints ep-name (resolve-ns spec opts) opts)))))


(defn create-endpoint
  "Create a new endpoint"
  {:added "1.25.8.2"}
  ([spec ep-spec] (create-endpoint spec ep-spec {}))
  ([spec ep-spec opts]
   (with-api-context spec
     (kc/create-core-v1-namespaced-endpoints (resolve-ns spec opts ep-spec) ep-spec opts))))


(defresource {:api kubernetes.api.core-v- :group "core-v1" :kind "endpoints" :plural "endpoints"
              :verbs [:list :create :update :patch :delete]})


;;; Pods

(defn list-pods
  "List pods. The list metadata, like `:continue` when `:limit` is set,
   are attached to the result as metadata"
  {:added "1.25.8.2"}
  ([spec] (list-pods spec {}))
  ([spec {:keys [all-namespaces] :as opts}]
   (with-api-context spec
     (let [opts (->list-opts opts)]
       (->items
        (if all-namespaces
          (kc/list-core-v1-pod-for-all-namespaces opts)
          (kc/list-core-v1-namespaced-pod (resolve-ns spec opts) opts)))))))


(defn get-pod
  "Retrieve pod informations"
  {:added "1.25.8.2"}
  ([spec pod-name] (get-pod spec pod-name {}))
  ([spec pod-name opts]
   (with-api-context spec
     (not-found->nil
      (kc/read-core-v1-namespaced-pod pod-name (resolve-ns spec opts) opts)))))


(defn delete-pod
  "Delete a pod by his name"
  {:added "1.25.8.2"}
  ([spec pod-name] (delete-pod spec pod-name {}))
  ([spec pod-name opts]
   (with-api-context spec
     (not-found->nil
      (kc/delete-core-v1-namespaced-pod pod-name (resolve-ns spec opts) opts)))))


(defn pod-logs
  "Reads the logs of a specific pod"
  {:added "1.25.8.2"}
  ([spec n] (pod-logs spec n {}))
  ([spec n opts]
   (with-api-context spec
     (not-found->nil
      (kc/read-core-v1-namespaced-pod-log n (resolve-ns spec opts) opts)))))


(defresource {:api kubernetes.api.core-v- :group "core-v1" :kind "pod"
              :verbs [:create :update :patch]})


;;; Jobs Batch


(defn get-job
  "Fetches the specified job or returns nil if not found"
  {:added "1.25.8.2"}
  ([spec n] (get-job spec n {}))
  ([spec n opts]
   (with-api-context spec
     (not-found->nil
      (kb/read-batch-v1-namespaced-job n (resolve-ns spec opts) opts)))))

(defn list-jobs
  "List jobs. The list metadata, like `:continue` when `:limit` is set,
   are attached to the result as metadata"
  {:added "1.25.8.2"}
  ([spec] (list-jobs spec {}))
  ([spec {:keys [all-namespaces] :as opts}]
   (with-api-context spec
     (let [opts (->list-opts opts)]
       (->items
        (if all-namespaces
          (kb/list-batch-v1-job-for-all-namespaces opts)
          (kb/list-batch-v1-namespaced-job (resolve-ns spec opts) opts)))))))


(defn submit-job
  "Submits a job for execution"
  {:added "1.25.8.2"}
  ([spec job-spec] (submit-job spec job-spec {}))
  ([spec job-spec opts]
   (with-api-context spec
     (kb/create-batch-v1-namespaced-job (resolve-ns spec opts job-spec) job-spec opts))))


(defn delete-job
  "Deletes a job, returns nil if not found"
  {:added "1.25.8.2"}
  ([spec n] (delete-job spec n {}))
  ([spec n opts]
   (with-api-context spec
     (let [opts (merge {:propagation-policy "Foreground"} opts)]
       (not-found->nil
        (kb/delete-batch-v1-namespaced-job n (resolve-ns spec opts) opts))))))


(defn job-pods
  "Fetches all of the pods belonging to a specific job"
  {:added "1.25.8.2"}
  ([spec n] (job-pods spec n {}))
  ([spec n opts]
   (with-api-context spec
     (if-let [job (get-job spec n opts)]
       (->> (get-in job [:spec :selector :matchLabels])
            (->label-selector)
            (assoc opts :label-selector)
            (kc/list-core-v1-namespaced-pod (get-in job [:metadata :namespace]))
            :items)
       []))))


(defresource {:api kubernetes.api.batch-v- :group "batch-v1" :kind "job"
              :verbs [:update :patch]})

(defresource {:api kubernetes.api.batch-v- :group "batch-v1" :kind "cron-job"})


;;; Core

(defresource {:api kubernetes.api.core-v- :group "core-v1" :kind "service"})
(defresource {:api kubernetes.api.core-v- :group "core-v1" :kind "config-map"})
(defresource {:api kubernetes.api.core-v- :group "core-v1" :kind "secret"})
(defresource {:api kubernetes.api.core-v- :group "core-v1" :kind "service-account"})
(defresource {:api kubernetes.api.core-v- :group "core-v1" :kind "persistent-volume-claim"})
(defresource {:api kubernetes.api.core-v- :group "core-v1" :kind "resource-quota"})
(defresource {:api kubernetes.api.core-v- :group "core-v1" :kind "limit-range"})

(defresource {:api kubernetes.api.core-v- :group "core-v1" :kind "event"
              :verbs [:list :get]})

(defresource {:api kubernetes.api.core-v- :group "core-v1" :kind "persistent-volume"
              :namespaced? false})

(defresource {:api kubernetes.api.core-v- :group "core-v1" :kind "node"
              :namespaced? false :verbs [:list :get :update :patch :delete]})


;;; Workloads

(defresource {:api kubernetes.api.apps-v- :group "apps-v1" :kind "deployment"})
(defresource {:api kubernetes.api.apps-v- :group "apps-v1" :kind "stateful-set"})
(defresource {:api kubernetes.api.apps-v- :group "apps-v1" :kind "daemon-set"})
(defresource {:api kubernetes.api.apps-v- :group "apps-v1" :kind "replica-set"})


;;; Networking

(defresource {:api kubernetes.api.networking-v- :group "networking-v1" :kind "ingress" :plural "ingresses"})
