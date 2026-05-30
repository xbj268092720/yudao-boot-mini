# 20 Phase-1 Field Alignment Matrix

## Purpose

Lock the field names for the first login chain before real SDK or backend integration starts.

This document covers one path only:

- Unity `auth.login.oneKey`
- Android mock callback
- backend `login exchange`

## Request trace fields

| Meaning | Unity request field | Android bridge field | Backend field |
| --- | --- | --- | --- |
| request id | `requestId` | `requestId` | not required in body, but recommended in logs |
| method name | `method` | `method` | not required in body |
| scene source | `payload.scene` | request payload `scene` | optional log field |
| client source | `payload.traceSource` | request payload `traceSource` | optional log field |

## Native login result fields

| Meaning | Android callback payload | Unity bridge model | Backend request body |
| --- | --- | --- | --- |
| login channel | `channel` | `AuthNativeLoginResult.Channel` | `channel` |
| sdk credential | `sdkCode` | `AuthNativeLoginResult.SdkCode` | `sdkCode` |
| device id | `deviceId` | `AuthNativeLoginResult.DeviceId` | `deviceId` |
| display name fallback | `echoUserName` | `AuthNativeLoginResult.DisplayName` | not required |

## Current phase-1 example values

| Field | Value |
| --- | --- |
| `method` | `auth.login.oneKey` |
| `channel` | `mock-one-key` |
| `sdkCode` | `mock-sdk-auth-code` |
| `deviceId` | `mock-android-id` |
| `traceSource` | `unity-client` |

## Where these fields live now

### Unity

- `Assets/Scripts/Bridge/AuthLoginOneKeyRequestPayload.cs`
- `Assets/Scripts/Bridge/AuthLoginOneKeyResponsePayload.cs`
- `Assets/Scripts/Bridge/AuthNativeLoginResult.cs`

### Android

- `bridge-auth/.../AuthLoginOneKeyPayloads.kt`
- `bridge-auth/.../AuthBridgeService.kt`
- `bridge-core/.../MockBridgeHostUsage.kt`

### Backend

- `../../apps/virtual-social-unity/backend-integration/docs/phase1-api-detail.md`
- `backend-integration/yudao-template/AppClientAuthExchangeReqVO.java`

### Contract snapshots

- `../contracts/phase1-auth-login-onekey-unity-request.json`
- `../contracts/phase1-auth-login-onekey-android-callback.json`
- `../contracts/phase1-auth-login-exchange-request.json`

## Fields that should not drift

These field names should stay exactly the same across phase-1:

- `channel`
- `sdkCode`
- `deviceId`
- `requestId`
- `method`

If any of these drift in one layer only, fix the contract before adding more features.
