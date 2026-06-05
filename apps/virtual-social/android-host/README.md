# Android Host

This project is the Android host shell for the Godot business app.

## Modules

- `app`: Android application shell, signing, channel configuration, environment selection, and integration point for the Godot export output.
- `native-bridge-aar`: native bridge library that wraps Android system capability and commercial SDK access.

## Next Steps

1. Export the Godot Android project from `../godot-app`.
2. Import the export output into `app` or a dedicated embedded Godot module.
3. Keep all payment, IM, RTC, push, identity verification, and WebView SDK integrations in `native-bridge-aar`.
