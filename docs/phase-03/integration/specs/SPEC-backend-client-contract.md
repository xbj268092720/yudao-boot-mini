---
owner: "Codex"
status: "Draft"
phase: "phase-03"
version: "v1.0"
last_updated: "2026-05-17"
links:
  - "../../../common/architecture/overview.md"
  - "../../feature-tracker.md"
  - "../../runtime-inputs.md"
  - "../../app-godot/spec/SPEC-app-phase-03.md"
---

# SPEC：后端三期开发方案与客户端交互契约

## 1. 目标与结论

三期后端目标是构建可运营的商业化基础能力：

1. 双货币账户与账本体系
2. Mock 支付下单、回调、到账、对账闭环
3. 商城购买与发货履约
4. 关系链深化（关注、亲密度、守护、CP）
5. 活动、风控与报表能力

## 2. 范围

纳入三期：

1. 货币体系与流水
2. Mock 支付和交易闭环
3. 商品中心、订单、背包权益
4. 关系链与房间运营增强
5. 活动中心与报表

不纳入三期：

1. 真实第三方支付接入
2. 提现与清结算

## 3. 建议接口范围

App API：

1. `GET /app-api/social/wallet/overview`
2. `GET /app-api/social/wallet/records`
3. `POST /app-api/social/payment/mock/order`
4. `POST /app-api/social/mall/orders`
5. `GET /app-api/social/mall/products`
6. `POST /app-api/social/relationship/follow`

Admin API：

1. 充值订单管理与 Mock 回调触发
2. 商品管理与上下架
3. 关系链管理与纠错
4. 活动配置与发奖审计
5. 交易风控与报表查询

## 4. WebSocket 事件建议

1. `social_wallet_changed`
2. `social_order_status_changed`
3. `social_relationship_changed`
4. `social_activity_reward_granted`

## 5. 契约要求

1. 交易接口必须支持幂等键。
2. 事件和接口统一货币字段单位与精度。
3. Mock 支付必须标识 `provider=mock`。
