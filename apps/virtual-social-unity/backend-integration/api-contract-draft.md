# API Contract Draft

## Scope

This file defines the first backend contracts needed to move `virtual-social-unity` from prototype to integrated client.

## 1. Bootstrap Ping

- Method: `GET`
- Path: `/app-api/client/bootstrap/ping`

Response example:

```json
{
  "code": 0,
  "data": {
    "serverTime": "2026-05-29T11:00:00+08:00",
    "clientMinimumVersion": "0.1.0",
    "resourcePackageVersion": "2026-05-25-698"
  }
}
```

## 2. Login Exchange

- Method: `POST`
- Path: `/app-api/client/auth/exchange`

Request example:

```json
{
  "channel": "mock",
  "sdkCode": "native-or-mock-token",
  "deviceId": "android-id-or-oaid"
}
```

Response example:

```json
{
  "code": 0,
  "data": {
    "accessToken": "token",
    "refreshToken": "refresh-token",
    "expiresTime": 1717000000,
    "user": {
      "id": 10001,
      "nickname": "guest-demo",
      "avatar": ""
    }
  }
}
```

## 3. Upload Credential

- Method: `POST`
- Path: `/app-api/client/upload/credential`

Response example:

```json
{
  "code": 0,
  "data": {
    "provider": "oss",
    "endpoint": "oss-cn-hangzhou.aliyuncs.com",
    "bucket": "demo-bucket",
    "dir": "virtual-social/2026/05/29/",
    "accessKeyId": "sts-ak",
    "accessKeySecret": "sts-sk",
    "securityToken": "sts-token",
    "expireTime": 1717000000
  }
}
```

## 4. Payment Pre-Create

- Method: `POST`
- Path: `/app-api/client/pay/order/create`

Request example:

```json
{
  "productId": "room_card_month",
  "channel": "wechat"
}
```

Response example:

```json
{
  "code": 0,
  "data": {
    "orderId": "P202605290001",
    "channel": "wechat",
    "payParams": {
      "appId": "wx-app-id",
      "partnerId": "merchant-id",
      "prepayId": "prepay-id",
      "nonceStr": "nonce",
      "timeStamp": "1717000000",
      "sign": "signature"
    }
  }
}
```

## 5. IM Token

- Method: `GET`
- Path: `/app-api/client/im/token`

Response example:

```json
{
  "code": 0,
  "data": {
    "provider": "rongcloud",
    "token": "im-token",
    "userId": "10001"
  }
}
```

## 6. RTC Token

- Method: `POST`
- Path: `/app-api/client/rtc/token`

Request example:

```json
{
  "roomId": "room-1001"
}
```

Response example:

```json
{
  "code": 0,
  "data": {
    "provider": "agora",
    "appId": "agora-app-id",
    "channelName": "room-1001",
    "uid": 10001,
    "token": "rtc-token"
  }
}
```

## 7. Real-Name Verify Ticket

- Method: `POST`
- Path: `/app-api/client/identity/session/create`

Response example:

```json
{
  "code": 0,
  "data": {
    "provider": "dtf",
    "sessionId": "verify-session-id",
    "meta": {
      "certifyId": "certify-id",
      "bizToken": "biz-token"
    }
  }
}
```

## Contract rules

- Unity remains the only business frontend caller.
- Android bridge only consumes backend-returned SDK parameters and returns SDK results.
- backend remains the authority for token, order, and verification state.
