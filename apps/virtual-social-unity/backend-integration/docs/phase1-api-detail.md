# Phase-1 API Detail

## Purpose

Define the first two APIs in a form that backend and client can implement without pulling in later domains too early.

These are the first real APIs recommended for `yudao-boot-mini`:

1. `bootstrap ping`
2. `login exchange`

## 1. Bootstrap Ping

### Path

- `GET /app-api/client/bootstrap/ping`

### Why it exists

- lets Unity confirm backend reachability
- returns the minimum version gate
- returns the current hot-update package version

### Request headers

- `X-Client-Platform: android`
- `X-Client-Version: 0.1.0`
- `X-Client-Build: 20260529`

### Response body

```json
{
  "code": 0,
  "msg": "",
  "data": {
    "serverTime": "2026-05-29T11:00:00+08:00",
    "clientMinimumVersion": "0.1.0",
    "resourcePackageVersion": "2026-05-25-698",
    "reviewMode": false,
    "featureFlags": {
      "nativeOneKeyLogin": false,
      "walletEnabled": false
    }
  }
}
```

### Unity-side usage

- compare current client version to `clientMinimumVersion`
- cache `resourcePackageVersion`
- store feature flags in local runtime state

## 2. Login Exchange

### Path

- `POST /app-api/client/auth/exchange`

### Why it exists

- keeps token issuance in backend
- converts third-party or native SDK result into app session
- prevents Android bridge from owning login session logic

### Request body

```json
{
  "channel": "mock-one-key",
  "sdkCode": "mock-sdk-auth-code",
  "deviceId": "mock-android-id",
  "deviceInfo": {
    "platform": "android",
    "appVersion": "0.1.0",
    "osVersion": "14",
    "brand": "Google",
    "model": "Pixel 8"
  }
}
```

### Request field rules

- `channel`: login source, such as `mock-one-key`, `wechat`, `apple`, `mobile-carrier`
- `sdkCode`: raw token, code, or credential from native layer
- `deviceId`: OAID, Android Id, or other approved device id
- `deviceInfo`: optional in phase-1, recommended from day one

### Success response

```json
{
  "code": 0,
  "msg": "",
  "data": {
    "accessToken": "demo-access-token",
    "refreshToken": "demo-refresh-token",
    "expiresTime": 1717000000,
    "isNewUser": false,
    "user": {
      "id": 10001,
      "nickname": "guest-demo",
      "avatar": "",
      "gender": 0
    }
  }
}
```

### Failure response examples

Credential invalid:

```json
{
  "code": 40101,
  "msg": "invalid sdk credential",
  "data": null
}
```

Risk control blocked:

```json
{
  "code": 40301,
  "msg": "login risk blocked",
  "data": null
}
```

## Suggested backend ownership split

### Controller

- receives client request
- validates request shape
- forwards to app service

### Application service

- validates `channel`
- verifies SDK credential with matching provider logic
- creates or matches local user
- issues access and refresh token

### Future expansion, not needed in phase-1

- silent registration
- invite binding
- real-name policy gating
- device trust scoring

## Client replacement order

Replace mock logic in this order:

1. browser prototype keeps using static merged JSON
2. Unity `bootstrap ping` becomes real
3. Unity `login exchange` becomes real
4. Android `auth.login.oneKey` moves from mock callback to real SDK wrapper
