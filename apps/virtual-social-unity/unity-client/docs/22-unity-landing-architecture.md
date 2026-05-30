# 22 Unity Landing Architecture

## Why this exists

This project already has placeholders, but the next step needs a more concrete landing shape that can survive real feature work.

The target is not a demo-only folder tree. The target is a Unity-first client shell that can accept:

- a real login plugin later
- real yudao API calls later
- real room or social scenes later

without rebuilding the startup path.

## Recommended landing split

Keep the first phase in three layers.

### Layer 1. App bootstrap

Files:

- `unity-client/Assets/Scripts/App/AppBootstrap.cs`
- `unity-client/Assets/Scripts/App/AppServiceRegistry.cs`
- `unity-client/Assets/Scripts/App/AppContext.cs`

Responsibility:

- build the runtime graph once
- expose one reusable app context
- keep scene bootstrap code away from feature logic

Rule:

- no direct business code in `AppBootstrap`
- this layer only composes services

### Layer 2. Runtime foundation

Files:

- `unity-client/Assets/Scripts/Foundation/`
- `unity-client/Assets/Scripts/Network/`
- `unity-client/Assets/Scripts/Bridge/`

Responsibility:

- bootstrap config
- session snapshot
- startup resource planning
- request blueprint and token policy
- Unity <-> Android plugin bridge dispatch

Rule:

- this layer should not know home page layout details
- it only exposes runtime facts and capability boundaries

### Layer 3. Visible shell

Files:

- `unity-client/Assets/Scripts/Prototype/PrototypeState.cs`
- `unity-client/Assets/Scripts/Prototype/PrototypeLoginShellCoordinator.cs`
- `unity-client/Assets/Scripts/Prototype/PrototypeHomeShellCoordinator.cs`
- `unity-client/Assets/Scripts/Prototype/PrototypeShellSnapshotAssembler.cs`
- `unity-client/Assets/Scripts/App/AppRuntimePresentationAssembler.cs`
- `unity-client/Assets/Scripts/UI/PrototypeScreenPresentationAssembler.cs`
- `unity-client/Assets/Scripts/UI/PrototypeUiController.cs`
- `unity-client/Assets/UI/UXML/AppShell.uxml`
- `unity-client/Assets/UI/USS/AppShell.uss`

Responsibility:

- login shell
- mock jump into main screen
- phone-style home shell
- tab switching
- visible mock state mutations

Rule:

- keep this layer replaceable
- real `Auth`, `Room`, `Chat`, and `Profile` modules can later replace the prototype state without moving the bridge or bootstrap layers
- UI controllers should prefer screen snapshots over direct service reads; see `23-unity-ui-state-boundary.md`
- runtime status sections should also prefer presentation snapshots over direct string assembly in UI controllers

## First real module sequence

When Unity Editor is ready, expand in this order.

1. `Auth`
   - own login form state
   - own backend login exchange orchestration
   - call `Bridge/AuthBridgeFacade` only through a clear service boundary
2. `Home`
   - own home shell data assembly
   - gather dashboard, rooms, and profile preview models
3. `Room`
   - own room entry and room detail scene flow
4. `Chat`
   - own conversation list and message thread state

This order keeps login and home stable before 3D room complexity starts to grow.

## Scene recommendation

Do not split the first phase into many scenes.

Use:

- `Bootstrap.unity`
  - one `UIDocument`
  - one `PrototypeUiController`
  - one `NativeBridgeDispatcher`

Wait to split scenes until one of these is true:

- the room scene needs a different runtime budget
- 3D room loading starts to affect startup time
- a persistent lobby shell plus additive room scene becomes necessary

## Data flow recommendation

Use one clear direction:

1. `AppBootstrap` builds context
2. `PrototypeState` receives mock startup data
3. `PrototypeUiController` renders view state
4. buttons call state mutations
5. state re-renders the same shell

This is deliberately simple. It is the right temporary shape for phase-1 because it gives us:

- a visible login screen
- a visible post-login home shell
- one obvious replacement point for backend and bridge integration

## Replacement map for later

Current placeholder -> future real owner

- `PrototypeState.Login()` -> `Auth` module + backend login exchange
- `TriggerMockNativeLogin()` -> real `auth.login.oneKey` plugin callback
- `TriggerMockPingBackend()` -> real bootstrap ping / health check request
- `MockHomeGateway` -> home aggregation service from yudao APIs
- `PrototypeUiController` tab rendering -> feature-specific presentation controllers

## What this means in practice

The project is already in a state where we can start landing real code, with one condition:

- keep treating the current prototype shell as the only startup shell

If we keep one login and one main shell, the scaffold is ready to absorb the first production modules instead of being rewritten first.
