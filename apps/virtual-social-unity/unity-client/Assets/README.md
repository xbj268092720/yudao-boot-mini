# Assets Layout

This Unity project uses the following initial runtime layout:

- `Assets/Scripts/`
  Runtime code, grouped by module.
- `Assets/UI/UXML/`
  UI Toolkit markup files.
- `Assets/UI/USS/`
  UI Toolkit style files.
- `Assets/Scenes/`
  Runtime scenes once the editor is ready.
- `Assets/RuntimeAssets/`
  Runtime config, icons, and non-scene static assets.
- `Assets/Resources/`
  Keep minimal. Reserve only for boot-critical content.

The goal is to keep runtime boot code clear and avoid mixing editor-generated content with architecture code.
