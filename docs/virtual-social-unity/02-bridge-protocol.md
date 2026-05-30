# 02 Bridge Protocol

## Objective

Define the Unity <-> Android communication contract before any real SDK access is integrated.

## Principles

- One bridge entry for Unity calling Android
- One bridge dispatcher for Android callback to Unity
- JSON payload for all requests and callbacks
- Every request must carry `requestId`
- Capability APIs must be stateless from the Unity call surface

## Unity to Android call format

Suggested request JSON:

```json
{
  "requestId": "uuid",
  "method": "auth.login.oneKey",
  "payload": {
    "scene": "login"
  }
}
```

## Android to Unity callback format

Suggested callback JSON:

```json
{
  "requestId": "uuid",
  "method": "auth.login.oneKey",
  "success": true,
  "code": "0",
  "message": "ok",
  "payload": {
    "token": "sdk-token-or-auth-code"
  }
}
```

## Recommended bridge shape

### Unity side

- `NativeBridge`
- `NativeBridgeDispatcher`
- `AuthBridgeFacade`
- `PayBridgeFacade`
- `MediaBridgeFacade`
- `WebViewBridgeFacade`
- `PushBridgeFacade`
- `UploadBridgeFacade`

### Android side

- `BridgeEntry`
- `BridgeRequest`
- `BridgeResponse`
- `UnityCallbackSender`
- one module service per capability

## Core methods to reserve now

- `auth.login.oneKey`
- `auth.login.thirdParty`
- `pay.weixin.start`
- `pay.alipay.start`
- `media.pickImage`
- `media.takePhoto`
- `webview.open`
- `push.register`
- `upload.file`
- `app.getDeviceInfo`
- `permission.request`

## Callback route

Android should callback to a single Unity object, for example:

- GameObject: `NativeBridgeDispatcher`
- Method: `OnNativeCallback`

This avoids callback sprawl and keeps debug cost low.
