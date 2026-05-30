# 14 Editor Bootstrap Automation

## Purpose

Reduce the first-time Unity scene setup work after the editor is installed.

## Added tool

Editor menu:

- `Virtual Social/Generate Bootstrap Scene`
- `Virtual Social/Generate And Open Bootstrap Scene`
- `Virtual Social/Open Bootstrap Scene`
- `Virtual Social/Validate Bootstrap Scene`

## What it creates

- `Assets/Scenes/Bootstrap.unity`
- `AppRoot` GameObject
- `UIDocument` component
- `PrototypeUiController` component
- `NativeBridgeDispatcher` GameObject
- `Assets/UI/RuntimePanelSettings.asset`

## What the validator checks

- `Assets/Scenes/Bootstrap.unity` exists
- `Assets/UI/RuntimePanelSettings.asset` exists
- `RuntimePanelSettings.asset` uses `ScaleWithScreenSize`
- `RuntimePanelSettings.asset` uses reference resolution `1080 x 1920`
- `RuntimePanelSettings.asset` uses `AppShell.uss` as its theme style sheet
- `Assets/UI/UXML/AppShell.uxml` exists
- `AppRoot` exists
- `AppRoot` has `UIDocument`
- `UIDocument` has `PanelSettings`
- `UIDocument` has `AppShell.uxml`
- `AppRoot` has `PrototypeUiController`
- `NativeBridgeDispatcher` exists
- `NativeBridgeDispatcher` has the expected component

## What to verify after generation

- `AppShell.uxml` is assigned
- the generated panel settings asset exists
- the generated panel settings keep the mobile preview baseline
- play mode shows login screen first
- login button switches to the home screen
- logout returns to the login screen
