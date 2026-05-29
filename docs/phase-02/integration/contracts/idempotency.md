---
owner: "Codex"
status: "Draft"
phase: "phase-02"
version: "v0.1"
last_updated: "2026-05-16"
links:
  - "来源: ../specs/SPEC-backend-client-contract.md"
---

# 幂等与重试口径（二期）

## 1. 二期新增关注点

二期在一期基础上，重点补强以下幂等对象：

- `rtc join params`：重复拉取应返回最新可用参数
- `gift send`：必须支持客户端事件去重
- `kick/close/lock seat`：后台重复点击不能造成脏状态
- `snapshot reload`：客户端重复重拉不得产生副作用

## 2. 最低规则

- 状态改变类接口要么幂等成功，要么返回明确业务错误。
- 客户端重试前先判断是否属于“重新拉取状态再决策”的场景。

## 3. 建议幂等对象

- `send gift`：按 `(roomId, userId, clientEventId)` 去重
- `kick user`：同一用户已不在房内时返回幂等成功或明确已离房
- `lock seat` / `unlock seat`：重复操作应返回当前最终状态
- `close room`：重复关房不应报 500

