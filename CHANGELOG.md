# 1.29.1.1
- API stubs are now generated from the upstream Kubernetes v1.29.15 OpenAPI spec
- **Breaking:** removed GKE and third-party CRD stubs (`*.gke.io`, `cloud.google.com`,
  `snapshot.storage.k8s.io`, `metrics.k8s.io`, `migration.k8s.io`,
  `internal.autoscaling.k8s.io`, and VPA `autoscaling.k8s.io` functions in `autoscaling-v-`)
- **Breaking:** removed stale namespaces for API versions no longer served by Kubernetes 1.29
  (`apps-v-beta-`, `extensions-v-beta-`, `batch-v-beta-`, `policy-v-beta-`,
  `rbac-authorization-v-beta-`, `storage-v-beta-`, ...)
- Added the upstream alpha APIs (`resource-v-alpha-`, `networking-v-alpha-`, ...)
# 1.29.1.0
- Bumped API stubs
# 1.25.8.1
- Bumped API stubs from 1.22 to 1.25
- Added stubs generation tooling
