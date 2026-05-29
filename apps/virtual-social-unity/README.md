# Virtual Social Unity

This is the Unity-first client workspace paired with `virtual-social-godot` and backed by `yudao-boot-mini`.

## Structure

- `docs/`
  Architecture, bootstrap, and integration documents.
- `unity-client/`
  Unity project placeholder and source scaffold.
- `android-bridge/`
  Android native bridge placeholder.
- `backend-integration/`
  Backend contract and mock integration notes.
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
  - `docs/21-phase1-status-checklist.md`
- Unity landing architecture:
  - `docs/22-unity-landing-architecture.md`
- Unity UI state boundary:
  - `docs/23-unity-ui-state-boundary.md`
- Implementation entry:
  - `docs/17-phase1-implementation-entry.md`
- Bridge sample:
  - `docs/18-phase1-bridge-call-sample.md`
- Android auth mock path:
  - `android-bridge/bridge-auth/`
- Backend phase-1 API detail:
  - `backend-integration/phase1-api-detail.md`
- Backend yudao template:
  - `backend-integration/phase1-yudao-template.md`
- Backend Java sample files:
  - `backend-integration/yudao-template/`
- Unity editor checklist:
  - `docs/12-editor-hookup-checklist.md`

## Immediate next step

After Unity Editor `2022.3.62f2c1` is ready, open `unity-client/` as the project root and continue from the scaffolded runtime scripts and UI Toolkit files.
