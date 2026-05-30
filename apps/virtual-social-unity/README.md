# Virtual Social Unity

This is the Unity-first client workspace paired with `virtual-social-godot` and backed by `yudao-boot-mini`.

## Structure

- `../../docs/virtual-social-unity/`
  Shared architecture, planning, and cross-end documents.
- `unity-client/`
  Unity project placeholder, source scaffold, and Unity-specific docs.
- `android-bridge/`
  Android native bridge placeholder and Android-specific docs.
- `backend-integration/`
  Backend contract notes, Java templates, and backend-specific docs.
- `prototype/`
  Browser preview for the login and home flow.

## Current status

- Project naming has been aligned to `virtual-social-unity`.
- The recommended architecture has been documented.
- A mobile-style frontend-only login and home prototype has been added.
- Unity and Android source directories are scaffolded for follow-up implementation.

## What you can open now

- Browser prototype:
  - `prototype/`
  - local preview script: `prototype/serve-prototype.ps1`
- Static preflight:
  - `tools/preflight-check.ps1`
- Contract samples:
  - `contracts/`
- Phase-1 status:
  - `../../docs/virtual-social-unity/21-phase1-status-checklist.md`
- Unity landing architecture:
  - `unity-client/docs/22-unity-landing-architecture.md`
- Unity UI state boundary:
  - `unity-client/docs/23-unity-ui-state-boundary.md`
- Implementation entry:
  - `../../docs/virtual-social-unity/17-phase1-implementation-entry.md`
- Bridge sample:
  - `android-bridge/docs/18-phase1-bridge-call-sample.md`
- Android auth mock path:
  - `android-bridge/bridge-auth/`
- Backend phase-1 API detail:
  - `backend-integration/docs/phase1-api-detail.md`
- Backend yudao template:
  - `backend-integration/docs/phase1-yudao-template.md`
- Backend Java sample files:
  - `backend-integration/yudao-template/`
- Unity editor checklist:
  - `unity-client/docs/12-editor-hookup-checklist.md`

## Immediate next step

After Unity Editor `2022.3.62f2c1` is ready, open `unity-client/` as the project root and continue from the scaffolded runtime scripts and UI Toolkit files.
