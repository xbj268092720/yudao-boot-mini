# iOS Host

This directory reserves the iOS host project and platform bridge implementation.

## Planned Structure

- `app/`: future Xcode host project that embeds the Godot iOS export output.
- `native-bridge/`: Swift / Objective-C bridge layer for system capability and commercial SDK wrapping.

The iOS bridge follows the same contract as Android:

- Godot owns business, UI, 3D, networking, storage, and hot update.
- iOS native owns SDK initialization, system capability access, and callback normalization.
