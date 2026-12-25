# clj-k8s [![Clojure With Minikube](https://github.com/oscaro/clj-k8s/actions/workflows/clojure.yml/badge.svg?branch=master)](https://github.com/oscaro/clj-k8s/actions/workflows/clojure.yml) [![Clojars Project](https://img.shields.io/clojars/v/com.oscaro/clj-k8s.svg)](https://clojars.org/com.oscaro/clj-k8s)


<a href="https://github.com/oscaro/clj-k8s"><img
  src="https://raw.githubusercontent.com/oscaro/clj-k8s/master/.github/logo.png"
  height="180" align="right"></a>

A Clojure Wrapper for the [kubernetes](https://kubernetes.io/) API.

See [OpenAPI specification](https://kubernetes.io/docs/concepts/overview/kubernetes-api/#api-specification) for more information.

## Generating Stubs

Stubs are generated with [swagger-codegen](https://github.com/swagger-api/swagger-codegen) from the
**upstream** Kubernetes OpenAPI 2.0 definition (`api/openapi-spec/swagger.json` in
[kubernetes/kubernetes](https://github.com/kubernetes/kubernetes)) for a given release.

Only vanilla Kubernetes APIs are shipped: stubs are never generated from a live cluster, whose
spec also exposes its CRDs and vendor extensions (GKE, operators, ...).

```bash
# Requires java and curl. K8S_VERSION defaults to the release matching the library version.
$ K8S_VERSION=1.31.14 bin/openapi-generate
[...]

$ git diff
```

The script replaces every namespace in `src/kubernetes/api/`, so API versions removed upstream
disappear as well. `src/kubernetes/core.clj` is hand-patched and is left untouched.

## API Usage

### Creating client instance

Client is modelized by a map, initialization function depend of your Kubernetes distribution.


```clojure
(require '[clj-k8s.api :as k])

;; From explicit values, recommended
(def client (k/mk-client {:base-url  "https://localhost:6443"
                          :token     "eyGteo8o..."
                          :namespace "wilkins"}))

;; From the environment, or the default kubeconfig if it is not complete
(def client (k/mk-client))

;; From the current context of a kubeconfig file
(def client (k/mk-client "/path/to/kubeconfig"))
(def client (k/mk-client "/path/to/kubeconfig" "eyGteo8o..."))
```

#### Special Notes
- The environment is used when `KUBERNETES_SERVICE_HOST`, `KUBERNETES_SERVICE_PORT` and `KUBERNETES_TOKEN` are all set.
- The default kubeconfig is `KUBECONFIG`, with `~/.kube/config` used as fallback.
- Credentials stored in the kubeconfig are not read: the token comes from the argument or from `KUBERNETES_TOKEN`.
  For GKE contexts (`gke_*`), it is fetched with the Google application default credentials.

#### Namespace
Calls use, in this order: the `:namespace` option, the `metadata.namespace` of the manifest (creations only), the
`:namespace` of the client, then `default`.

## API Methods

### Namespaces

```clojure
(require '[clj-k8s.api :as k])

(k/get-namespace client "default")
(k/create-namespace client "foobar")
(k/delete-namespace client "foobar")
```

### Resources

Every resource has the same functions, named after it: `list-config-maps`, `get-config-map`, `create-config-map`,
`update-config-map`, `patch-config-map` and `delete-config-map`.

| API group         | Resources |
|-------------------|-----------|
| core/v1           | `namespace`, `pod`, `service`, `endpoints`, `config-map`, `secret`, `service-account`, `persistent-volume`, `persistent-volume-claim`, `resource-quota`, `limit-range`, `node` (no creation), `event` (list and get only) |
| apps/v1           | `deployment`, `stateful-set`, `daemon-set`, `replica-set` |
| batch/v1          | `job` (`submit-job` is the same as `create-job`), `cron-job` |
| networking.k8s.io | `ingress` |

`get-*` and `delete-*` return `nil` when the resource does not exist, any other error is thrown.

```clojure
(k/create-config-map client {:metadata {:name "settings"} :data {:color "blue"}})
(k/get-config-map client "settings")
(k/list-config-maps client {:label-selector {:app "web"}})
(k/list-config-maps client {:all-namespaces true})
(k/delete-config-map client "settings" {:namespace "foobar"})

;; Full replacement, the name is read from the manifest
(k/update-config-map client {:metadata {:name "settings"} :data {:color "red"}})

;; Lists are paginated with `:limit` and `:continue`
(let [page (k/list-pods client {:limit 100})]
  (k/list-pods client {:limit 100 :continue (:continue (meta page))}))
```

#### Patches

Patches are strategic merge patches by default, like `kubectl patch`. Use `:patch-type` for the other formats:

```clojure
(k/patch-deployment client "web" {:spec {:replicas 3}})
(k/patch-deployment client "web" {:metadata {:labels {:env nil}}} {:patch-type :merge})
(k/patch-deployment client "web" [{:op "remove" :path "/metadata/labels/env"}] {:patch-type :json})

;; Server-side apply
(k/patch-config-map client "settings"
                    {:apiVersion "v1" :kind "ConfigMap" :data {:color "blue"}}
                    {:patch-type :apply :field-manager "my-app"})
```

## Testing

### Setup Minikube

Setup a minikube cluster and setup token & environnement variables as follow:

```bash
$ source bin/source-minikube

$ echo $KUBERNETES_TOKEN
ey...
```

### Create API Token

```bash
kubectl -n kube-system create serviceaccount toast
kubectl -n kube-system create clusterrolebinding toast-bind --clusterrole=cluster-admin --serviceaccount=kube-system:toast
export KUBERNETES_TOKEN=$(kubectl -n kube-system create token toast)
```

### Lauching tests

When token is properly exported, run tests as follow:

```
lein test
```

## License

Copyright © 2019-2026 Oscaro

Distributed under the Eclipse Public License either version 1.0 or (at
your option) any later version.

[kubernetes]: https://kubernetes.io/
