# 幂等约定（三期）

1. 所有交易写接口必须接收 `idempotencyKey`。
2. 同一用户+同一 key 的重复请求必须返回同一结果。
3. 回调消费必须通过 `providerOrderId` 去重。
