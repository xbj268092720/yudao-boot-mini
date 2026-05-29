---
owner: ""
status: "Draft"
phase: "phase-01"
version: "v0.1"
last_updated: "2026-05-15"
links:
  - "来源: ../specs/SPEC-backend-client-contract.md"
---

# 幂等与重试口径（一期）

## 1. 为什么需要

移动端天然存在“弱网 + 重试 + 重连”，如果服务端没有幂等约束，会出现：

- 重复上麦/下麦
- 重复送礼事件
- 重复发言（或顺序错乱）

## 2. 一期最低规则

- 对“状态改变类接口”必须做到：
  - 要么幂等（重复请求返回同结果）
  - 要么返回明确业务错误码（例如 `ALREADY_*`），客户端据此刷新状态
- 对“查询类接口”可自由重试（GET/分页/详情）。

## 3. 建议幂等对象（一期）

- `enter room`：重复进入同一房间应返回成功并返回同样快照（或明确提示“已在房间”）。
- `take seat`：对同一 `(roomId, userId, seatNo)` 的重复占位请求应幂等；如果 seat 已被别人占用，返回 `SOCIAL_SEAT_OCCUPIED`。
- `leave seat`：重复下麦应幂等（不应报 500）。
- `chat send`：一期可不做严格幂等，但必须避免服务端重试导致“重复广播”；建议客户端生成 `clientMsgId`（UUID），服务端可选去重。
- `gift send`：一期建议客户端生成 `clientEventId`，服务端按 `(roomId, userId, clientEventId)` 去重，避免重复礼物事件。

