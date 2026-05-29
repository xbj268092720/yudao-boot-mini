# Project Bootstrap Overview

## Goal

Build a Unity-first mobile application where:

- Unity carries core business logic, UI, 3D interaction, hot update, and networking.
- Android native only provides bridge capabilities.
- `yudao-boot-mini` provides backend business services.

## Technical baseline reference

These assumptions come from the reverse-engineered target app and are used only as the initial version baseline for `virtual-social-unity`:

- Unity version: `2022.3.62f2c1`
- Scripting backend: `IL2CPP`
- Android Gradle Plugin: `7.4.2`
- App package style: Android app + UnityPlayer Activity bridge
- Android minSdk: `26`
- Android targetSdk: `36`
- App version baseline: `1.0.5`

## Startup conditions

The project is considered ready to start implementation after these six conditions are locked:

1. Technical version baseline
2. Unity <-> Android bridge protocol
3. Minimum end-to-end bootstrap demo
4. Backend boundary and contract ownership
5. Hot update and release policy
6. Third-party SDK readiness and account checklist

The detailed documents are:

- `01-technical-baseline.md`
- `02-bridge-protocol.md`
- `03-bootstrap-demo-plan.md`
- `04-backend-boundary.md`
- `05-hot-update-policy.md`
- `06-sdk-readiness-checklist.md`
