# 1.31.14.0
- API stubs are now generated from the upstream Kubernetes v1.31.14 OpenAPI spec (last 1.31 release)
- **Breaking:** removed `networking-v-alpha-`: IPAddress and ServiceCIDR moved from `networking.k8s.io/v1alpha1`
  to `networking.k8s.io/v1beta1` (`networking-v-beta-`)
- **Breaking:** `resource.k8s.io/v1alpha2` is replaced by `v1alpha3`, which is not compatible with it: functions in
  `resource-v-alpha-` are renamed from `*-resource-v1alpha2-*` to `*-resource-v1alpha3-*`. ResourceClass,
  ResourceClaimParameters and ResourceClassParameters are removed, DeviceClass is added
- **Breaking:** in pod specs, `resourceClaims[].source` is removed: set `resourceClaimName` or
  `resourceClaimTemplateName` directly on the `resourceClaims` entry
- Added `coordination.k8s.io/v1alpha1` LeaseCandidate (`coordination-v-alpha-`)
- Added `storage.k8s.io/v1beta1` VolumeAttributesClass (`storage-v-beta-`)
- Note: the `networking.k8s.io/v1beta1` and `storage.k8s.io/v1beta1` APIs are disabled by default in Kubernetes 1.31
  (feature gates `MultiCIDRServiceAllocator` and `VolumeAttributesClass`)
- Note: Kubernetes 1.31 removed the `cephfs` and `rbd` volume plugins; these volume types are still in the API but
  no longer work, use the Ceph CSI drivers instead
- `prismatic/schema` is replaced by `clojure.spec.alpha`, which ships with Clojure (>= 1.9 required)
- **Breaking:** `clj-k8s.models/KubeClientSpec` and `clj-k8s.models/KubeClient` are replaced by the specs
  `:clj-k8s.models/kube-client-spec` and `:clj-k8s.models/kube-client`. Validation errors now carry the spec
  explain-data, and unknown keys given to `mk-client` are ignored instead of rejected
- **Fix:** `(delete-pod spec pod-name)` now really deletes the pod (in the `default` namespace), it was only reading it
- **Fix:** `create-endpoint` passed the namespace and the endpoint spec in the wrong order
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
