# 1.30.14.0
- API stubs are now generated from the upstream Kubernetes v1.30.14 OpenAPI spec (last 1.30 release)
- Added `admissionregistration.k8s.io/v1` ValidatingAdmissionPolicy and ValidatingAdmissionPolicyBinding
  (GA in 1.30) to `admissionregistration-v-`
- Added `storagemigration.k8s.io/v1alpha1` (`storagemigration`, `storagemigration-v-alpha-`)
- Added `resource.k8s.io/v1alpha2` ResourceSlice, ResourceClaimParameters and ResourceClassParameters
  to `resource-v-alpha-`
- No API namespace or function was removed
# 1.29.15.0
- Library version now tracks the Kubernetes patch release the stubs are generated from
  (`<k8s major.minor.patch>.<revision>`); stubs are unchanged (upstream v1.29.15, the last 1.29 release)
- `bin/openapi-generate` derives its default `K8S_VERSION` from the version in `project.clj`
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
