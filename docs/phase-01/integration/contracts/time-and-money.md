---
owner: ""
status: "Draft"
phase: "phase-01"
version: "v0.1"
last_updated: "2026-05-15"
links:
  - "来源: ../specs/SPEC-backend-client-contract.md"
  - "接口契约: ../../backend-java/api/openapi.yaml"
---

# 时间、时区与金额口径（一期）

## 1. 时间戳

- 统一使用 **毫秒时间戳（epoch millis）**。
- 任何响应里的时间字段建议以 `xxxAt` 命名（例如 `createdAt`）。

## 2. 时区

- 传输层不传“本地时间字符串”，只传时间戳。
- 展示层（App/Web）按用户本地时区渲染。

## 3. 金额与精度（一期占位）

一期礼物不做支付与资产扣减，但为了二期平滑：

- 如果出现“数量/价格/积分”等字段，建议使用整数（最小单位）传输，避免浮点误差。
- 若必须使用小数（不推荐），必须明确小数位与舍入规则。

