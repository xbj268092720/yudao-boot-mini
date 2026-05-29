# 10 Unity Runtime Layout

## Purpose

Make the Unity project usable immediately after the editor is installed, without spending the first hour deciding where runtime assets and scenes should go.

## Reserved directories

- `Assets/Scenes`
- `Assets/RuntimeAssets`
- `Assets/RuntimeAssets/Config`
- `Assets/Resources`
- `Assets/UI/UXML`
- `Assets/UI/USS`
- `Assets/Scripts`

## Practical rule

- boot scene content goes to `Scenes`
- config and small local static assets go to `RuntimeAssets`
- startup config such as bootstrap env and resource version goes to `RuntimeAssets/Config`
- `Resources` stays minimal and boot-only
- all feature code stays under `Scripts/<ModuleName>`
- runtime services should be composed once through `AppBootstrap`, then reused by UI controllers

## Editor hookup sequence

1. open `unity-client/` with Unity `2022.3.62f2c1`
2. let Unity generate missing meta and project files
3. create `Bootstrap.unity`
4. add `UIDocument`
5. assign `AppShell.uxml`
6. attach `PrototypeUiController`
7. add `NativeBridgeDispatcher`

This should produce the first visible runtime flow in the editor.
