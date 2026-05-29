# 12 Editor Hookup Checklist

## When Unity Editor is ready

Run this checklist in order:

1. run `tools/preflight-check.ps1`
2. open `unity-client/` with Unity `2022.3.62f2c1`
3. let Unity generate missing project metadata
4. run menu `Virtual Social/Generate And Open Bootstrap Scene`
5. run menu `Virtual Social/Validate Bootstrap Scene`
6. confirm `UIDocument` is using `AppShell.uxml`
7. confirm `RuntimePanelSettings.asset` uses `ScaleWithScreenSize`
8. confirm `RuntimePanelSettings.asset` reference resolution is `1080 x 1920`
9. confirm `NativeBridgeDispatcher` exists
10. enter play mode and verify login -> home -> logout
11. confirm the UI appears as a phone-style shell rather than a desktop split layout
12. confirm `Home`, `Messages`, `Rooms`, and `Profile` tabs switch inside the same screen shell
13. confirm `Mock Native Login` also reaches the same home shell through the bridge-ready mock path
14. if compilation fails before play mode, compare the errors with `19-unity-assembly-dependency-map.md`

## What should work immediately

- the placeholder login flow
- the placeholder home screen
- the phone-style single-column shell layout
- the in-memory route switch
- the mock auth and mock home data flow
- the bootstrap scene validation menu should pass after scene generation

## What still stays mocked

- backend login exchange
- upload
- payment
- push registration
- webview opening
- native Android callbacks
