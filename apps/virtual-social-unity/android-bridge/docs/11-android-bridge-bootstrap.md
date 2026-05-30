# 11 Android Bridge Bootstrap

## Goal

Ensure Android native bridge modules are assembled through one bootstrap layer.

## Current bootstrap pieces

- `BridgeBootstrap`
- `BridgeRegistry`
- `BridgeEntry`
- `MockBridgeHost`
- `MockBridgeHostUsage`
- Unity callback target: `NativeBridgeDispatcher`
- Unity callback bus: `NativeBridgeCallbacks`

## Expected future usage

In the real Android host layer:

1. parse the Unity JSON request
2. convert it into `BridgeRequest`
3. call `BridgeBootstrap.buildDefaultEntry()`
4. dispatch with `BridgeEntry`
5. return the callback through `UnityCallbackSender`
6. Unity publishes the callback through one callback bus before feature facades consume it

## Why this matters

- feature modules stay independent
- the host layer stays thin
- Unity sees one stable bridge entry no matter how many native SDKs are added later
- callback handling stays centralized instead of being reimplemented per feature

## Current auth mock alignment

The `auth.login.oneKey` mock path now returns:

- `channel`
- `sdkCode`
- `deviceId`

This matches the current Unity bridge facade and the planned backend `login exchange` request fields.
