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

# 流程：离房 + 断线重连恢复（一 期）

目标：把“离房清理”和“重连恢复”写成明确步骤，避免出现：

- 客户端认为已离房，但服务端还认为在线/占麦
- 断线重连后继续用本地旧房态操作

## 1. 正常离房

```mermaid
sequenceDiagram
  autonumber
  participant App as App(Godot)
  participant BE as Backend(Java)
  participant WS as WebSocket Push

  App->>BE: POST /app-api/social/rooms/{roomId}/leave
  BE->>BE: 校验登录(MEMBER)+确实在该房间
  BE->>BE: 如果本人在麦位上：自动下麦（释放 seat）
  BE->>BE: 清理在线状态/当前房间/TTL（Redis）
  BE-->>App: 200 OK
  BE-->>WS: 推送 social_member_left（可选）+ social_seat_changed（如触发下麦）
  WS-->>App: 相关事件（仍在房间的其他人收到）
  App->>App: 本地退回大厅路由，清理本地房态缓存
```

客户端最低要求：

- 离房成功后，不再发送任何房间内动作（上麦/聊天/送礼/RTC）请求。

## 2. 弱网断线（未显式离房）与恢复策略

### 2.1 断线发生

```mermaid
sequenceDiagram
  autonumber
  participant App as App(Godot)
  participant WS as WebSocket

  Note over App: 网络断开 / App 切后台
  App--xWS: connection lost
```

一期建议策略：

- **断线期间禁止“状态改变类动作”**（上麦/下麦/静音/聊天/礼物），避免不可预期。
- 以“重连 + 重新订阅 + 等待快照覆盖”为唯一恢复手段。

### 2.2 重连与快照覆盖（唯一真相）

```mermaid
sequenceDiagram
  autonumber
  participant App as App(Godot)
  participant WS as WS Listener
  participant BE as Backend(Java)

  App->>WS: reconnect(token=xxx)
  WS-->>App: connected
  App->>WS: send social_room_subscribe(roomId)
  WS->>BE: 校验 session + MEMBER + 房间可订阅
  BE-->>WS: 返回最新房间快照
  WS-->>App: social_room_snapshot（覆盖本地房态）
  App->>App: 以快照为准恢复 UI/可操作状态
```

### 2.3 “我到底还在不在房间里？”

建议优先使用“订阅返回的快照”判断；如果服务端不允许订阅（例如已被踢/房间关闭），则客户端退回大厅并提示。

## 3. 路径前缀说明（避免双前缀困惑）

文档中的 canonical 路径按 `SPEC` 约定使用：

- `/app-api/social/**`

如果你们有额外网关前缀（例如网关也加了 `/app-api`），可能出现：

- `/app-api/app-api/social/**`

客户端应统一使用你们最终部署的 base path；但在文档层面，我们仍以 `/app-api/social/**` 作为“业务前缀规范”。

