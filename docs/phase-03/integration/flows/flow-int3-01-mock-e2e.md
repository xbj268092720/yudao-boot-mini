# 流程：INT3-01 Mock 货币主链路联调

目标：验证 `充值(Mock) -> 到账 -> 消费(预留) -> 发货(后续波次)` 的前半段闭环在三端可执行。

## 1. 前置条件

1. 开关：`social.payment.mock-enabled=true`、`social.wallet.enabled=true`
2. 用户已登录并拿到 App Token
3. Admin 已有 `social:payment-mock:update` 权限

## 2. 联调脚本（curl）

### 2.1 创建 Mock 充值订单（App）

```bash
curl -X POST 'http://127.0.0.1:48080/social/payment/mock/order' \
  -H 'Authorization: Bearer <APP_TOKEN>' \
  -H 'Content-Type: application/json' \
  -d '{
    "currencyType": "DIAMOND",
    "amount": 100,
    "idempotencyKey": "int3-01-user1001-001"
  }'
```

预期：返回 `orderNo`，状态 `PENDING`。

### 2.2 Admin 触发成功回调

```bash
curl -X POST 'http://127.0.0.1:48080/admin-api/social/payment/mock/callback' \
  -H 'Authorization: Bearer <ADMIN_TOKEN>' \
  -H 'Content-Type: application/json' \
  -d '{
    "orderNo": "<ORDER_NO>",
    "providerOrderId": "mock-cb-1001-001",
    "status": "SUCCESS"
  }'
```

预期：返回 `updated=true`，订单状态变为 `SUCCESS`。

### 2.3 App 查询订单结果页

```bash
curl 'http://127.0.0.1:48080/social/payment/mock/order?orderNo=<ORDER_NO>' \
  -H 'Authorization: Bearer <APP_TOKEN>'
```

预期：返回 `status=SUCCESS`，`provider=mock`，`paidAt` 有值。

### 2.4 App 查询钱包余额

```bash
curl 'http://127.0.0.1:48080/social/wallet/overview' \
  -H 'Authorization: Bearer <APP_TOKEN>'
```

预期：`diamondBalance` 增加 100。

### 2.5 幂等重放验证

重复执行 2.1（同 `idempotencyKey`），预期返回同一订单；
重复执行 2.2（同 `providerOrderId`），预期 `updated=false` 或同结果，不重复加钱。

## 3. 联调记录模板

| 项目 | 结果 | 备注 |
|---|---|---|
| 创建订单 | 待填写 | |
| 成功回调 | 待填写 | |
| 订单查询 | 待填写 | |
| 钱包增额 | 待填写 | |
| 幂等重放 | 待填写 | |

## 4. 异常场景建议

1. `status=FAILED`：验证不入账、订单失败原因可见。
2. `status=CLOSED`：验证关闭后不可再入账。
3. 错误 `orderNo`：应返回 `SOCIAL_PAYMENT_ORDER_NOT_FOUND`。
