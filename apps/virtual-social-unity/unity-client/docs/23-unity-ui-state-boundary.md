# 23 Unity UI State Boundary

## Purpose

Keep the UI Toolkit layer stable while the placeholder prototype is gradually replaced by real modules.

## Current rule

`PrototypeUiController` should render from screen snapshots, not from scattered runtime services.

Current snapshot types:

- `LoginShellSnapshot`
- `HomeShellSnapshot`
- `AppRuntimePresentationSnapshot`
- `PrototypeScreenPresentationSnapshot`

Current builder:

- `PrototypeLoginShellCoordinator`
- `PrototypeHomeShellCoordinator`
- `PrototypeShellSnapshotAssembler`
- `AppRuntimePresentationAssembler`
- `PrototypeScreenPresentationAssembler`
- coordinated by `PrototypeState`

## Why this matters

This gives us a clean replacement seam between:

- UI rendering
- temporary prototype orchestration
- future production services

That means later changes can follow this path:

1. keep `AppShell.uxml`
2. keep most of `PrototypeUiController`
3. replace snapshot building logic
4. swap prototype data for real `Auth`, `Home`, `Room`, or `Chat` module outputs

## Practical rule for phase-1

Do not let UI code directly ask:

- bridge facades
- backend gateways
- bootstrap loaders
- raw session services

Instead:

1. compose data in the state layer
2. coordinate login or home actions through dedicated shell coordinators
3. assemble one screen snapshot through a dedicated snapshot assembler
4. assemble runtime display text through a presentation assembler
5. merge screen-level inputs into one presentation snapshot for UI
6. render the snapshot

## Upgrade path

When real modules land, the likely move is:

- `PrototypeState` becomes a temporary shell coordinator
- `Auth` owns login snapshot assembly
- `Home` owns home snapshot assembly
- UI controller still renders the same snapshot shape or a close successor

This keeps the current visible login -> main screen useful instead of disposable.
