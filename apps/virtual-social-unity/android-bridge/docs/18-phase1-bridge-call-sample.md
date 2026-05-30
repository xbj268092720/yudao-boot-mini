# 18 Phase-1 Bridge Call Sample

## Purpose

Show the smallest useful request path for phase-1:

- Unity sends one JSON request
- Android bridge dispatches it
- Android sends one JSON callback back to Unity
- Unity decides whether to stay mock or continue to backend exchange

## Reserved phase-1 method

Use this method first:

- `auth.login.oneKey`

Reason:

- it matches the login shell already visible in the prototype
- it proves the request -> native -> callback path with low feature surface
- it does not force payment, RTC, or upload to land too early

## Unity request example

Suggested outgoing payload:

```json
{
  "requestId": "login-20260529-0001",
  "method": "auth.login.oneKey",
  "payload": {
    "scene": "login",
    "traceSource": "unity-client",
    "mockUserName": "guest-demo"
  }
}
```

## Android callback example

Suggested callback payload:

```json
{
  "requestId": "login-20260529-0001",
  "method": "auth.login.oneKey",
  "success": true,
  "code": "0",
  "message": "ok",
  "payload": {
    "channel": "mock-one-key",
    "sdkCode": "mock-sdk-auth-code",
    "deviceId": "mock-android-id"
  }
}
```

## Unity-side handling rule

Phase-1 Unity handling sequence:

1. user clicks login
2. Unity constructs a `BridgeRequest`
3. Unity sends JSON through `NativeBridge`
4. Android callback reaches `NativeBridgeDispatcher`
5. Unity parses callback result
6. Unity calls backend `login exchange` with `channel`, `sdkCode`, `deviceId`
7. Unity updates local login state and jumps to home

## Unity pseudo-code

This is the current scaffold direction:

```csharp
var result = authBridgeFacade.LoginOneKey("guest-demo");
Debug.Log(result.Channel + " / " + result.SdkCode);
```

Callback side:

```csharp
public void OnNativeCallback(string callbackJson)
{
    Debug.Log(callbackJson);
    // Next phase: parse callback JSON and send payload to backend login exchange API.
}
```

## Android host pseudo-code

```kotlin
val entry = BridgeBootstrap.buildDefaultEntry()
val request = BridgeRequest(
    requestId = "login-20260529-0001",
    method = "auth.login.oneKey",
    payloadJson = """{"scene":"login","traceSource":"unity-client"}"""
)

val response = entry.dispatch(request)
UnityCallbackSender.send(response)
```

## Trace fields to keep from day one

Keep these fields even in mock mode:

- `requestId`
- `method`
- `scene`
- `traceSource`

This keeps Unity log, Android log, and backend request traceable under one id.

## Phase-1 success condition

This sample path is considered landed when:

1. Unity login button creates a request
2. Android returns a callback with the same `requestId`
3. Unity can print or capture that callback
4. Unity can then keep the current pure-frontend home jump or move into backend exchange

## Current scaffold mapping

The current Unity scaffold already reserves this path in:

- `Assets/Scripts/Bridge/AuthBridgeFacade.cs`
- `Assets/Scripts/Bridge/NativeBridge.cs`
- `Assets/Scripts/Bridge/NativeBridgeCallbacks.cs`
- `Assets/Scripts/UI/PrototypeUiController.cs`
- `Assets/UI/UXML/AppShell.uxml`

The current Android scaffold reserves the same path in:

- `android-bridge/bridge-auth/.../AuthBridgeRegistration.kt`
- `android-bridge/bridge-auth/.../AuthBridgeService.kt`
- `android-bridge/bridge-core/.../MockBridgeHostUsage.kt`

The current bridge shape now has three layers:

1. `NativeBridge` creates requests and tracks pending callbacks
2. `NativeBridgeDispatcher` receives one native callback entry
3. `NativeBridgeCallbacks` publishes the callback to feature facades
