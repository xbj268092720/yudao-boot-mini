---
owner: ""
status: "Draft"
phase: "phase-01"
version: "v1.0"
last_updated: "2026-05-15"
links:
  - "架构基线: ../../common/architecture/overview.md"
  - "交互契约 SPEC: ../integration/specs/SPEC-backend-client-contract.md"
---

# MADR-0100：一期最小闭环与模块边界

## Context

一期目标是尽快打通：登录 -> 房间列表 -> 进房 -> 房态同步 -> 上麦/下麦 -> 聊天 -> RTC 入房参数（当前 ZEGO，一期可 Mock）。

## Decision

- 新增 `yudao-module-social` 作为一期主业务模块。
- 移动端接口前缀：`/app-api/social/**`
- 后台接口前缀：`/admin-api/social/**`

## Consequences

- 正面影响：边界清晰，便于后续二期扩展。
- 负面影响/代价：需要持续维护跨端契约（OpenAPI + SPEC），否则很快漂移。

## Alternatives Considered

- 直接在已有模块堆业务：会造成耦合与职责不清，二期成本更高。
