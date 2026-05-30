# 17 Phase-1 Implementation Entry

## Who this is for

Use this document when the project is ready to move from scaffolding into the first real implementation pass.

The target of phase-1 is simple:

- Unity can show a phone-style login screen
- Unity can switch into a phone-style main screen
- Android bridge remains a thin shell
- backend contracts stay outside native code

## Phase-1 result

The first phase is considered useful when these four things are true:

1. browser prototype can be previewed locally
2. Unity editor can show the same login -> home shell
3. Android bridge can keep one stable dispatch path
4. backend mock contracts are ready for the first replacement of fake data

## Current project mapping

### Browser prototype

- `prototype/index.html`
- `prototype/styles.css`
- `prototype/app.js`
- `prototype/data/home-shell.json`
- `prototype/sync-mock-data.ps1`

Role:

- visible product shell right now
- mobile-style layout reference for Unity UI Toolkit
- quick way to iterate on login and home information structure

### Unity client

- `unity-client/Assets/UI/UXML/AppShell.uxml`
- `unity-client/Assets/UI/USS/AppShell.uss`
- `unity-client/Assets/Scripts/UI/PrototypeUiController.cs`
- `unity-client/Assets/Scripts/Prototype/PrototypeState.cs`
- `unity-client/Assets/Scripts/App/`
- `unity-client/Assets/Scripts/Foundation/`
- `unity-client/Assets/Scripts/Network/`
- `unity-client/Assets/Scripts/Bridge/`
- `unity-client/Assets/RuntimeAssets/Config/app-bootstrap.json`

Role:

- real client landing area
- route, state, UI shell, and later hot-update orchestration
- startup config, session snapshot, and resource-update planning already have a reserved home
- API path, transport policy, and first-call blueprint already have a reserved home
- `AppBootstrap` now acts as the single runtime composition root for the current prototype
- the home shell now includes a runtime diagnostics block for session, bridge, resource, and header state
- the home shell quick actions now mutate mock state directly for visible frontend-only feedback
- messages, rooms, and profile shell sections now have reserved mock data shapes instead of staying hard-coded
- Unity now prefers the unified `home-shell.json` mock view model before falling back to split local files
- the Unity home gateway now reuses one loaded shell snapshot during bootstrap instead of rereading the same file for each section
- home of the future production login and main scene flow

### Android bridge

- `android-bridge/bridge-core`
- `android-bridge/bridge-auth`
- `android-bridge/bridge-media`
- `android-bridge/bridge-pay`
- `android-bridge/bridge-webview`
- `android-bridge/bridge-push`
- `android-bridge/bridge-upload`

Role:

- only invokes SDKs or system capabilities
- only returns normalized callback payloads to Unity
- does not own business decisions

### Backend integration

- `../../apps/virtual-social-unity/backend-integration/docs/api-contract-draft.md`
- `../../apps/virtual-social-unity/backend-integration/docs/phase1-api-detail.md`
- `../../apps/virtual-social-unity/backend-integration/docs/phase1-yudao-template.md`
- `../../apps/virtual-social-unity/backend-integration/yudao-template/`
- `../../apps/virtual-social-unity/backend-integration/mock-payloads.json`

Role:

- source of truth for the first real API contracts
- place to align Unity request intent with backend response shape

## Recommended build order

### Step 1. Keep the visible prototype alive

Run:

```powershell
cd C:\idea\workspace\xbj268092720\yudao-boot-mini\apps\virtual-social-unity\prototype
.\serve-prototype.ps1
```

What to verify:

- login screen renders in a phone-style shell
- entering any nickname switches to home
- `Mock Native Login` also switches to home through the reserved bridge path
- `Home`, `Messages`, `Rooms`, `Profile` tabs switch in place

### Step 2. Open Unity and make parity visible

Run first:

```powershell
cd C:\idea\workspace\xbj268092720\yudao-boot-mini\apps\virtual-social-unity\tools
.\preflight-check.ps1
```

Open:

- `unity-client/`

Then follow:

- `../../apps/virtual-social-unity/unity-client/docs/12-editor-hookup-checklist.md`
- `../../apps/virtual-social-unity/unity-client/docs/22-unity-landing-architecture.md`

What to verify:

- `AppShell.uxml` is assigned to `UIDocument`
- play mode opens on login
- login jumps to home
- the Unity view keeps the same phone-style single-column shell as the browser preview

### Step 3. Freeze the first data shape

During phase-1, do not let browser, Unity, and backend each invent different home data.

Current source chain:

1. Unity mock dashboard JSON
2. Unity mock feed JSON
3. backend mock payloads JSON
4. browser merged view model in `prototype/data/home-shell.json`

Refresh command:

```powershell
cd C:\idea\workspace\xbj268092720\yudao-boot-mini\apps\virtual-social-unity\prototype
.\sync-mock-data.ps1
```

### Step 4. Replace fake data in the right order

Use this order for the first real integrations:

1. backend `bootstrap ping`
2. backend `login exchange`
3. Android `auth.login.oneKey` mock callback
4. Unity bridge request -> callback path

Reference documents:

- `../../apps/virtual-social-unity/backend-integration/docs/phase1-api-detail.md`
- `../../apps/virtual-social-unity/backend-integration/docs/phase1-yudao-template.md`
- `../../apps/virtual-social-unity/backend-integration/yudao-template/README.md`
- `../../apps/virtual-social-unity/android-bridge/docs/18-phase1-bridge-call-sample.md`

Why this order works:

- Unity keeps its visible shell from the start
- backend contracts become real before SDK complexity grows
- native bridge stays thin instead of taking over flow ownership

## First file touch list by domain

### Unity

- `Assets/Scripts/UI/PrototypeUiController.cs`
- `Assets/Scripts/Prototype/PrototypeState.cs`
- `Assets/Scripts/Prototype/PrototypeLoginShellCoordinator.cs`
- `Assets/Scripts/Prototype/PrototypeHomeShellCoordinator.cs`
- `Assets/Scripts/Prototype/PrototypeShellSnapshotAssembler.cs`
- `Assets/Scripts/Home/BootstrapPingModel.cs`
- `Assets/Scripts/App/AppServiceRegistry.cs`
- `Assets/Scripts/App/AppRuntimePresentationAssembler.cs`
- `Assets/Scripts/UI/PrototypeScreenPresentationAssembler.cs`
- `Assets/Scripts/Bridge/AuthBridgeFacade.cs`
- `Assets/UI/UXML/AppShell.uxml`
- `Assets/UI/USS/AppShell.uss`

### Android

- `bridge-core/src/main/java/.../BridgeEntry.kt`
- `bridge-core/src/main/java/.../BridgeRegistry.kt`
- `bridge-auth/src/main/java/...`
- current mock sample in `bridge-core/.../MockBridgeHostUsage.kt`

### Backend

- future `yudao-boot-mini` controller for `/app-api/client/bootstrap/ping`
- future `yudao-boot-mini` controller for login exchange
- matching request and response DTOs
- recommended naming template in `../../apps/virtual-social-unity/backend-integration/docs/phase1-yudao-template.md`
- reference Java samples in `../../apps/virtual-social-unity/backend-integration/yudao-template/`

## What not to do in phase-1

- do not move business flow into Android bridge modules
- do not connect payment, IM, RTC, and identity verification at the same time
- do not add a second UI shell separate from the current login/home path
- do not let Unity mock data and backend mock data drift independently

## Handoff point to phase-2

Move into phase-2 after these are true:

- Unity Editor scene runs without compile errors
- one real backend API replaces one mock payload
- one bridge method replaces one fake callback
- login and main screen still render cleanly after those replacements
