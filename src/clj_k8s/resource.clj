(ns clj-k8s.resource
  "Generates the public functions of a resource on top of the API stubs."
  (:require [clj-k8s.utils :refer [not-found->nil ->label-selector]]
            [clojure.string :as str]
            [kubernetes.core :as k]))

;;; =====================================
;;;  Helpers
;;; ====================================

(def default-ns "default")


(defn resolve-ns
  "Namespace of a call: from the options, the manifest, the client, or the default one"
  ([spec opts] (resolve-ns spec opts nil))
  ([spec opts manifest]
   (or (:namespace opts)
       (get-in manifest [:metadata :namespace])
       (:namespace spec)
       default-ns)))


(defn ->list-opts
  [opts]
  (when (:watch opts)
    (throw (IllegalArgumentException. "Watching resources is not supported")))
  (update opts :label-selector ->label-selector))


(defn ->items
  "Items of a list response, with the list metadata attached"
  [{:keys [items metadata]}]
  (some-> items (with-meta metadata)))


(defn manifest-name
  [manifest]
  (or (get-in manifest [:metadata :name])
      (throw (IllegalArgumentException. "The manifest has no name in its metadata"))))


(def ^:private patch-types
  {:strategic "application/strategic-merge-patch+json"
   :merge     "application/merge-patch+json"
   :json      "application/json-patch+json"
   :apply     "application/apply-patch+yaml"})


(defn patch-content-type
  "Content type of a patch, from the `:patch-type` option"
  [{:keys [patch-type field-manager] :or {patch-type :strategic}}]
  (when (and (= :apply patch-type) (nil? field-manager))
    (throw (IllegalArgumentException. "The :field-manager option is required by :apply patches")))
  (or (patch-types patch-type)
      (throw (IllegalArgumentException.
              (str "Unknown patch type " (pr-str patch-type) ", expected one of " (keys patch-types))))))

;;; =====================================
;;;  Resource Definition
;;; ====================================

(def ^:private all-verbs [:list :get :create :update :patch :delete])


(defn- stub-symbol
  "Qualified symbol of a stub, throws if it does not exist"
  [api & parts]
  (let [stub (symbol (name api) (str/join "-" (remove nil? parts)))]
    (require api)
    (when-not (resolve stub)
      (throw (IllegalArgumentException. (str "Unknown API stub " stub))))
    stub))


(defn- verb-form
  "Function definition of a verb"
  [verb {:keys [api group kind plural namespaced?]}]
  (let [scope   (when namespaced? "namespaced")
        stub    (fn [stub-verb] (stub-symbol api stub-verb group scope kind))
        label   (str/replace kind "-" " ")
        labels  (str/replace plural "-" " ")
        added   {:added "1.31.14.1"}
        ;; Arguments shared by every stub call
        [spec opts n manifest patch] (map symbol ["spec" "opts" "n" "manifest" "patch"])
        ns-args (fn [& more] (when namespaced? [`(resolve-ns ~spec ~opts ~@more)]))]
    (case verb
      :list
      (let [f (symbol (str "list-" plural))]
        `(defn ~f
           ~(str "List " labels ". The list metadata, like `:continue` when `:limit` is set,\n"
                 "   are attached to the result as metadata"
                 (when namespaced? ".\n   Every namespace is listed with `:all-namespaces`"))
           ~added
           ([~spec] (~f ~spec {}))
           ([~spec ~opts]
            (k/with-api-context ~spec
              (let [~opts (->list-opts ~opts)]
                (->items
                 ~(if namespaced?
                    `(if (:all-namespaces ~opts)
                       (~(stub-symbol api "list" group kind "for-all-namespaces") ~opts)
                       (~(stub "list") ~@(ns-args) ~opts))
                    `(~(stub "list") ~opts))))))))

      :get
      (let [f (symbol (str "get-" kind))]
        `(defn ~f
           ~(str "Fetches the specified " label " or returns nil if not found")
           ~added
           ([~spec ~n] (~f ~spec ~n {}))
           ([~spec ~n ~opts]
            (k/with-api-context ~spec
              (not-found->nil
               (~(stub "read") ~n ~@(ns-args) ~opts))))))

      :create
      (let [f (symbol (str "create-" kind))]
        `(defn ~f
           ~(str "Creates the " label " described by the manifest")
           ~added
           ([~spec ~manifest] (~f ~spec ~manifest {}))
           ([~spec ~manifest ~opts]
            (k/with-api-context ~spec
              (~(stub "create") ~@(ns-args manifest) ~manifest ~opts)))))

      :update
      (let [f (symbol (str "update-" kind))]
        `(defn ~f
           ~(str "Replaces the " label " named in the manifest metadata by the manifest")
           ~added
           ([~spec ~manifest] (~f ~spec ~manifest {}))
           ([~spec ~manifest ~opts]
            (k/with-api-context ~spec
              (~(stub "replace") (manifest-name ~manifest) ~@(ns-args manifest) ~manifest ~opts)))))

      :patch
      (let [f (symbol (str "patch-" kind))]
        `(defn ~f
           ~(str "Patches the specified " label ". The format of the patch is set by `:patch-type`:\n"
                 "   `:strategic` (default), `:merge`, `:json`, or `:apply` which requires `:field-manager`")
           ~added
           ([~spec ~n ~patch] (~f ~spec ~n ~patch {}))
           ([~spec ~n ~patch ~opts]
            (k/with-api-context (assoc ~spec :content-type (patch-content-type ~opts))
              (~(stub "patch") ~n ~@(ns-args) ~patch ~opts)))))

      :delete
      (let [f (symbol (str "delete-" kind))]
        `(defn ~f
           ~(str "Deletes the specified " label ", returns nil if not found")
           ~added
           ([~spec ~n] (~f ~spec ~n {}))
           ([~spec ~n ~opts]
            (k/with-api-context ~spec
              (not-found->nil
               (~(stub "delete") ~n ~@(ns-args) ~opts)))))))))


(defmacro defresource
  "Defines the functions of a resource in the current namespace:

   - `:api`         - namespace of the stubs
   - `:group`       - API group and version, as written in the stubs names
   - `:kind`        - resource name, as written in the stubs names
   - `:plural`      - used to name the `list-` function, defaults to the kind followed by an `s`
   - `:namespaced?` - false for the cluster-wide resources, defaults to true
   - `:verbs`       - functions to define, defaults to all of them:
                      `:list`, `:get`, `:create`, `:update`, `:patch` and `:delete`"
  [{:keys [kind plural namespaced? verbs]
    :or   {namespaced? true verbs all-verbs}
    :as   resource}]
  (let [resource (assoc resource
                        :plural (or plural (str kind "s"))
                        :namespaced? namespaced?)]
    `(do ~@(mapv #(verb-form % resource) verbs))))
