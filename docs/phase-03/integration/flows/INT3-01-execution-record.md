---
owner: "Codex"
status: "Draft"
phase: "phase-03"
version: "v1.0"
last_updated: "2026-05-17"
links:
  - "flow-int3-01-mock-e2e.md"
  - "../contracts/idempotency.md"
  - "../../runtime-inputs.md"
---

# INT3-01 联调执行记录（Mock 货币主链路）

联调日期：`待填写`
联调环境：`dev/test/staging（待填写）`
执行人：`待填写`
见证人：`待填写`

## 0. 联调范围

链路：`充值(Mock) -> 回调到账 -> 订单查询 -> 钱包查询 -> 幂等重放`

## 1. 前置检查

| 检查项 | 期望值 | 实际值 | 结果 |
|---|---|---|---|
| `social.payment.mock-enabled` | `true` | 待填写 | 待填写 |
| `social.wallet.enabled` | `true` | 待填写 | 待填写 |
| App Token 可用 | 是 | 待填写 | 待填写 |
| Admin 权限 `social:payment-mock:update` | 有 | 待填写 | 待填写 |

## 2. 执行记录

### 2.1 创建 Mock 充值订单（App）

请求要点：
- 接口：`POST /social/payment/mock/order`
- 参数：`currencyType=DIAMOND, amount=100, idempotencyKey=int3-01-user1001-001`

实际响应摘要：
- `code`: 待填写
- `orderNo`: 待填写
- `status`: 待填写
- `provider`: 待填写

证据：
- 请求日志位置：`待填写`
- 响应日志位置：`待填写`

结论：`待填写`

### 2.2 触发成功回调（Admin）

请求要点：
- 接口：`POST /admin-api/social/payment/mock/callback`
- 参数：`orderNo=<ORDER_NO>, providerOrderId=mock-cb-1001-001, status=SUCCESS`

实际响应摘要：
- `code`: 待填写
- `orderNo`: 待填写
- `status`: 待填写
- `updated`: 待填写

证据：
- 请求日志位置：`待填写`
- 响应日志位置：`待填写`

结论：`待填写`

### 2.3 App 查询订单结果

请求要点：
- 接口：`GET /social/payment/mock/order?orderNo=<ORDER_NO>`

实际响应摘要：
- `status`: 待填写
- `provider`: 待填写
- `paidAt`: 待填写

证据：
- 请求日志位置：`待填写`
- 响应日志位置：`待填写`

结论：`待填写`

### 2.4 App 查询钱包余额

请求要点：
- 接口：`GET /social/wallet/overview`

实际响应摘要：
- `diamondBalance(before)`: 待填写
- `diamondBalance(after)`: 待填写
- `delta`: 待填写

证据：
- 请求日志位置：`待填写`
- 响应日志位置：`待填写`

结论：`待填写`

### 2.5 幂等重放验证

验证 A（重复下单，同 idempotencyKey）：
- 期望：返回同 `orderNo`，不新建订单
- 实际：待填写

验证 B（重复回调，同 providerOrderId）：
- 期望：不重复入账，`updated=false` 或等价结果
- 实际：待填写

证据：
- 请求日志位置：`待填写`
- 响应日志位置：`待填写`

结论：`待填写`

## 3. 异常场景记录

| 场景 | 期望 | 实际 | 结果 | 备注 |
|---|---|---|---|---|
| `status=FAILED` | 订单失败且不入账 | 待填写 | 待填写 | |
| `status=CLOSED` | 订单关闭且不入账 | 待填写 | 待填写 | |
| 错误 `orderNo` | 返回 `SOCIAL_PAYMENT_ORDER_NOT_FOUND` | 待填写 | 待填写 | |

## 4. 联调结论

1. 主链路结论：`待填写（通过/不通过）`
2. 幂等结论：`待填写`
3. 风险项：`待填写`
4. 后续动作：`待填写`

## 5. 验收签字

| 角色 | 姓名 | 结论 | 日期 |
|---|---|---|---|
| 后端 | 待填写 | 待填写 | 待填写 |
| App | 待填写 | 待填写 | 待填写 |
| Admin | 待填写 | 待填写 | 待填写 |
| QA/验收 | 待填写 | 待填写 | 待填写 |
