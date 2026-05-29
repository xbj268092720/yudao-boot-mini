---
owner: "Codex"
status: "Draft"
phase: "phase-03"
version: "v1.0"
last_updated: "2026-05-17"
links:
  - "../../../common/architecture/overview.md"
  - "../../integration/specs/SPEC-backend-client-contract.md"
  - "../../feature-tracker.md"
---

# SPEC：App（Godot）三期开发方案

## 1. 目标与范围

三期 App 目标是把二期“可联调能力”升级为“可消费与可关系沉淀能力”：

1. 钱包与流水查询
2. Mock 充值入口与结果反馈
3. 商城购买与背包使用
4. 关系链展示（关注、亲密度、守护、CP）
5. 活动中心（首充、签到、兑换）

## 2. 三期范围

纳入：

1. 钱包页、Mock 充值页、商城页、背包页
2. 关系链 UI 与状态同步
3. 活动页与奖励领取反馈

不纳入：

1. 真实支付拉起与支付结果回调 SDK
2. 提现能力

## 3. 客户端原则

1. 支付相关文案明确显示“测试环境 Mock 充值”。
2. 交易请求必须带幂等标识。
3. 交易失败不伪造成功状态。
4. 弱网下优先以服务端账本结果为准。

## 4. 模块影响

1. `src/ui`：钱包、充值、商城、背包、关系、活动页面
2. `src/service`：WalletService、PaymentService、MallService、RelationshipService
3. `src/network`：三期新增 API 对接
4. `src/domain`：资产、订单、关系、活动状态模型

## 5. 验收标准

1. 可完成 Mock 充值 -> 到账 -> 商城购买 -> 背包使用。
2. 关系链操作和状态展示一致。
3. 活动奖励可领取并到账。
4. 异常提示可理解且支持重试。
