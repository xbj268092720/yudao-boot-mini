---
owner: ""
status: "Draft"
phase: "phase-01"
version: "v0.1"
last_updated: "2026-05-15"
links:
  - "SPEC: ../specs/SPEC-backend-client-contract.md"
---

# 流程：WebSocket 连接、订阅、重连（一期）

一期建议：**登录后建立全局 WebSocket，进房后订阅房间**。

## 1. 建连与鉴权

```mermaid
sequenceDiagram
  autonumber
  participant App as App(Godot)
  participant WS as WS(/infra/ws)

  App->>WS: connect(token=xxx)
  WS-->>App: connected / auth failed
```

## 2. 进房后订阅房间

```mermaid
sequenceDiagram
  autonumber
  participant App as App(Godot)
  participant WS as WS Listener
  participant BE as Backend(Java)

  App->>WS: send social_room_subscribe(roomId)
  WS->>BE: 校验 session 登录 + MEMBER + 房间可订阅
  BE-->>WS: OK + 当前快照
  WS-->>App: social_room_snapshot（覆盖本地状态）
```

## 3. 重连恢复

```mermaid
sequenceDiagram
  autonumber
  participant App as App(Godot)
  participant WS as WS

  Note over App: 网络断开 / App 切前后台
  App->>WS: reconnect(token=xxx)
  WS-->>App: connected
  App->>WS: 重新发送 subscribe(roomId)
  WS-->>App: social_room_snapshot（以此为准）
```

关键规则：

- 重连后必须“重新订阅 + 等待快照覆盖”，不要用本地旧状态继续操作。
- 所有 `social_*` 推送只发给 `MEMBER` 连接；非 MEMBER 不能订阅房间。

