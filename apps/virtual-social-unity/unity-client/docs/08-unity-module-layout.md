# 08 Unity Module Layout

## Purpose

Lock the Unity-side source ownership early so feature code does not turn into a single mixed runtime layer.

## Suggested module boundaries

- `App`
  - startup composition, app root, runtime bootstrapping
- `Foundation`
  - bootstrap config, session state, resource-start planning
- `Navigation`
  - scene and route flow
- `Bridge`
  - Android bridge contracts and callback dispatch
- `Network`
  - API base config, request blueprint, token policy
- `Prototype`
  - temporary demo-only state and flows
- `UI`
  - runtime panels, widgets, controllers

## Future expansion

After the editor project is stable, add:

- `Auth`
- `Social`
- `Room`
- `Chat`
- `Rtc`
- `Payment`
- `AssetUpdate`
- `Hotfix`

## Assembly rule

Keep low-level modules independent:

- `Navigation` should not depend on `UI`
- `Bridge` should not depend on business modules
- `Network` should depend on config/session basics, not on UI
- `App` should expose one runtime context instead of rebuilding service graphs on every lookup
- `Prototype` can be removed later without breaking bridge or navigation

This keeps the migration from placeholder flow to real business flow clean.
