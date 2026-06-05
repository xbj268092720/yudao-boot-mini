# Virtual Social

## Structure

```text
virtual-social
├─ godot-app      # Godot business app
├─ android-host   # Android host project and native bridge AAR
├─ ios-host       # iOS host and native bridge skeleton
└─ docs           # Cross-project architecture and delivery docs
```

## Ownership

- `godot-app` owns business flow, 3D scenes, UI, routing, networking, local storage, and hot update.
- `android-host` owns Android system capability integration, channel adaptation, and commercial SDK encapsulation.
- `ios-host` is reserved for the future iOS host and platform bridge implementation.

## Verification

```powershell
godot4 --headless --path .\godot-app --script res://scripts/validation/validate_routes.gd
godot4 --headless --path .\godot-app --quit
```
