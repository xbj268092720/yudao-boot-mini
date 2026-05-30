# 05 Hot Update Policy

## Objective

Separate asset update, code hotfix, and full-package release responsibilities early.

## Recommended split

### YooAsset handles

- remote package version detection
- asset bundle download
- scene asset update
- UI resource update
- audio/video/art content update
- rollback of resource package

### HybridCLR handles

- non-engine business code hotfix
- presenter/service/domain hotfix logic
- bugfixes in client orchestration layer

### Full package release handles

- Unity engine version upgrade
- native plugin signature change
- Android SDK integration change
- permission model change
- major bridge protocol breaking change

## Release rules

- resource-only change: prefer `YooAsset`
- managed business logic change: prefer `HybridCLR`
- native bridge or third-party SDK binary change: full package release

## Initial constraints

- do not hotfix payment security logic blindly
- do not hotfix bridge protocol shape after public release without versioning
- do not let Unity and Android evolve callback names independently

## Versioning suggestion

- app version: semantic business release version
- resource package version: `yyyy-MM-dd-build`
- bridge protocol version: integer or `v1`
- hotfix assembly version: internal build number
