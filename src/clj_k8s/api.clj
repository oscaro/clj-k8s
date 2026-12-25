(ns clj-k8s.api
  (:require [yaml.core :as yaml]
            [clj-k8s.gke :as gke]
            [clj-k8s.utils :refer [find-named not-found->nil
                                   ->label-selector]]
            [clj-k8s.models :as models]
            [clj-k8s.resource :refer [defresource default-ns resolve-ns]]
            [clojure.java.io :as io]
            [clojure.string :as str]
            [kubernetes.core :as k]
            [kubernetes.api.version :as kv]
            [kubernetes.api.core-v- :as kc]))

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

(defresource {:api kubernetes.api.core-v- :group "core-v1" :kind "namespace"
              :namespaced? false
              :verbs [:list :get :update :patch :delete]
              :added {:get "1.25.8.2" :delete "1.25.8.2"}})


(defn create-namespace
  "Create a new namespace, from its name or its manifest"
  {:added "1.25.8.2"}
  ([spec ns-spec] (create-namespace spec ns-spec {}))
  ([spec ns-spec opts]
   (let [ns-spec (if (string? ns-spec)
                   {:metadata {:name ns-spec}} ns-spec)]
     (with-api-context spec
       (kc/create-core-v1-namespace ns-spec opts)))))


;;; Endpoints

(defresource {:api kubernetes.api.core-v- :group "core-v1" :kind "endpoints" :plural "endpoints"
              :added {:get "1.25.8.2"}})


(defn create-endpoint
  "Same as `create-endpoints`"
  {:added "1.25.8.2"}
  ([spec ep-spec] (create-endpoints spec ep-spec))
  ([spec ep-spec opts] (create-endpoints spec ep-spec opts)))


;;; Pods

(defresource {:api kubernetes.api.core-v- :group "core-v1" :kind "pod"
              :added {:list "1.25.8.2" :get "1.25.8.2" :delete "1.25.8.2"}})


(defn pod-logs
  "Reads the logs of a specific pod"
  {:added "1.25.8.2"}
  ([spec n] (pod-logs spec n {}))
  ([spec n opts]
   (with-api-context spec
     (not-found->nil
      (kc/read-core-v1-namespaced-pod-log n (resolve-ns spec opts) opts)))))


;;; Jobs Batch

(defresource {:api kubernetes.api.batch-v- :group "batch-v1" :kind "job"
              :added    {:list "1.25.8.2" :get "1.25.8.2" :delete "1.25.8.2"}
              :defaults {:delete {:propagation-policy "Foreground"}}})


(defn submit-job
  "Submits a job for execution, same as `create-job`"
  {:added "1.25.8.2"}
  ([spec job-spec] (create-job spec job-spec))
  ([spec job-spec opts] (create-job spec job-spec opts)))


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
