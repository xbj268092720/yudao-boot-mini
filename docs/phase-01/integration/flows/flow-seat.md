---
owner: ""
status: "Draft"
phase: "phase-01"
version: "v0.1"
last_updated: "2026-05-15"
links:
  - "SPEC: ../specs/SPEC-backend-client-contract.md"
  - "OpenAPI: ../../backend-java/api/openapi.yaml"
---

# 流程：上麦 / 下麦 / 自己静音（一期）

说明：一期建议“业务动作走 HTTP、状态变化靠 WebSocket 推送”。这样后端可以做权限/幂等/状态校验，客户端实现也更简单。

## 1. 上麦（take seat）

```mermaid
sequenceDiagram
  autonumber
  participant App as App(Godot)
  participant BE as Backend(Java)
  participant WS as WebSocket Push

  App->>BE: POST /app-api/social/rooms/{roomId}/seats/{seatNo}/take
  BE->>BE: 校验登录(MEMBER)+在房间+seat可用
  BE->>BE: Redis 原子占位 + version++
  BE-->>App: 200 OK（可返回最新 seat/版本）
  BE-->>WS: 推送 social_seat_changed
  WS-->>App: social_seat_changed（本人与他人都收到）
  App->>App: 更新本地 seat 状态（以最新 version 为准）
```

失败分支（示例）：

- `SOCIAL_SEAT_OCCUPIED`：提示“麦位已被占用”，并触发刷新（等待推送或主动拉快照）。
- `SOCIAL_HOST_SEAT_FORBIDDEN`：提示“无权上主持位”。

## 2. 下麦（leave my seat）

```mermaid
sequenceDiagram
  autonumber
  participant App as App(Godot)
  participant BE as Backend(Java)
  participant WS as WebSocket Push

  App->>BE: POST /app-api/social/rooms/{roomId}/seats/mine/leave
  BE->>BE: 校验本人确实在某个 seat 上
  BE->>BE: Redis 原子释放 + version++
  BE-->>App: 200 OK
  BE-->>WS: 推送 social_seat_changed
  WS-->>App: social_seat_changed
```

幂等建议：重复下麦应返回成功或明确业务错误码，但不能 500。

## 3. 自己闭麦/开麦（mute/unmute）

```mermaid
sequenceDiagram
  autonumber
  participant App as App(Godot)
  participant BE as Backend(Java)
  participant WS as WebSocket Push

  App->>BE: POST /app-api/social/rooms/{roomId}/seats/mine/mute (mute=true/false)
  BE->>BE: 校验本人在 seat 上
  BE->>BE: 更新 seat muted 状态 + version++
  BE-->>App: 200 OK
  BE-->>WS: 推送 social_seat_changed
  WS-->>App: social_seat_changed
```
