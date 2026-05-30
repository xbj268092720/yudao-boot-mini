# 07 Unity Scene Bootstrap Guide

## Goal

Turn the current scaffold into a visible Unity runtime scene as soon as the editor is ready.

## Recommended first scene

Create:

- `Assets/Scenes/Bootstrap.unity`

Preferred path after the editor is ready:

- run menu `Virtual Social/Generate And Open Bootstrap Scene`
- then run menu `Virtual Social/Validate Bootstrap Scene`

## Scene objects

Add these GameObjects:

- `AppRoot`
  - attach `PrototypeUiController`
- `NativeBridgeDispatcher`
  - attach `NativeBridgeDispatcher`
- `UIDocument`
  - point to `Assets/UI/UXML/AppShell.uxml`
  - attach the matching USS `Assets/UI/USS/AppShell.uss`

## Wiring notes

- Put `UIDocument` on the same object as `PrototypeUiController`, or update the script lookup if you separate them.
- The `NativeBridgeDispatcher` GameObject name should stay exactly `NativeBridgeDispatcher` if Android callbacks follow the documented route.
- The editor utility will also create `Assets/UI/RuntimePanelSettings.asset` if it does not exist.

## Expected behavior

When the scene runs:

- login screen appears first
- entering any nickname and pressing `Enter Lobby` switches to the home screen
- pressing `Log Out` returns to the login screen

## Next scene milestone

After the placeholder flow works, split the bootstrap scene into:

- `Bootstrap`
- `Login`
- `Home`

That will align better with `UnityGameFramework` procedure flow later.
