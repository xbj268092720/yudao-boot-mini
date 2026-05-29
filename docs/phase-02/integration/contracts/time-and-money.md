---
owner: "Codex"
status: "Draft"
phase: "phase-02"
version: "v0.1"
last_updated: "2026-05-16"
links:
  - "来源: ../specs/SPEC-backend-client-contract.md"
---

# 时间、时区与金额口径（二期）

## 1. 时间

- 统一使用毫秒时间戳（epoch millis）
- 所有时间字段建议使用 `xxxAt`
- 客户端只负责本地时区展示

## 2. 金额

- 二期礼物仍不接支付资产，但配置与事件中如需价格字段，统一使用整数最小单位
- 禁止在接口中传输浮点价格

## 3. 计数

- `giftCount`、`onlineCount`、`messageCount` 等计数字段统一为整数
- 若需要累计值，后端必须说明是否实时值或快照值

