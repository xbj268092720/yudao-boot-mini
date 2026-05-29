# 19 Unity Assembly Dependency Map

## Purpose

Record the current `asmdef` dependency direction so the first Unity Editor open does not turn into trial-and-error compile repair.

## Current assembly direction

### Base assemblies

- `VirtualSocialUnity.Foundation`
- `VirtualSocialUnity.Navigation`
- `VirtualSocialUnity.Home`
- `VirtualSocialUnity.Bridge`
- `VirtualSocialUnity.Network`

These should stay low-level and widely reusable.

### Mid-level assemblies

- `VirtualSocialUnity.Auth`
  - depends on `VirtualSocialUnity.Foundation`
  - depends on `VirtualSocialUnity.Navigation`
  - depends on `VirtualSocialUnity.Bridge`
- `VirtualSocialUnity.Prototype`
  - depends on `VirtualSocialUnity.Navigation`
  - depends on `VirtualSocialUnity.Auth`
  - depends on `VirtualSocialUnity.Home`

### Composition assemblies

- `VirtualSocialUnity.App`
  - depends on `Auth`
  - depends on `Bridge`
  - depends on `Foundation`
  - depends on `Home`
  - depends on `Navigation`
  - depends on `Network`
  - depends on `Prototype`
- `VirtualSocialUnity.UI`
  - depends on `App`
  - depends on `Auth`
  - depends on `Foundation`
  - depends on `Home`
  - depends on `Navigation`
  - depends on `Network`
  - depends on `Prototype`

## Why this shape is intentional

- `Bridge` must not depend on `Auth`
- `Foundation` owns startup config, session state, and resource-update planning
- `Auth` can consume bridge facades without pushing business logic into `Bridge`
- `Prototype` can orchestrate demo login and home flow without forcing `Home` to depend on `Auth`
- `App` stays as the composition root instead of becoming a feature module

## Current compile-risk notes

The following points were already corrected in the scaffold:

1. `AuthNativeLoginResult` now lives in the `Bridge` assembly instead of creating a Bridge/Auth cycle.
2. `VirtualSocialUnity.Auth.asmdef` now references `VirtualSocialUnity.Bridge`.
3. `VirtualSocialUnity.Prototype.asmdef` now references `VirtualSocialUnity.Auth` and `VirtualSocialUnity.Home`.

## Rules to keep from now on

### Bridge

- may define request and callback payload models
- may define feature facades such as `AuthBridgeFacade`
- must not import app business services

### Auth

- may consume foundation session services
- may consume bridge facades
- may consume navigation
- must not make `Bridge` depend back on `Auth`

### Foundation

- may define bootstrap config, session state, and resource startup planning
- must stay business-light
- should not depend on feature assemblies

### Network

- may consume bootstrap config and session snapshot
- may define request path blueprints and token/header policy
- should stay transport-focused and UI-free

### Prototype

- may coordinate placeholder flow across auth, home, and navigation
- should stay removable later without breaking bridge contracts

## First thing to check in Unity Editor

If the first open fails with compilation errors, inspect:

1. whether a script was added to the wrong assembly folder
2. whether a new type crossed an assembly boundary without an `asmdef` reference update
3. whether a business model was placed in `Bridge` when it belongs in `Auth` or `Home`
