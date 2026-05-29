---
owner: ""
status: "Draft"
phase: "phase-01"
version: "v0.1"
last_updated: "2026-05-16"
links:
  - "SPEC: ../specs/SPEC-backend-client-contract.md"
  - "Contracts: ../contracts/error-semantics.md"
---

# 流程：异常踢人 / 封禁（一期优先）

目标：明确当用户被踢出房间、被封禁（账号/房间维度）时，**服务端怎么通知**、**客户端怎么退场**、**如何防止继续操作导致脏状态**。

一期现状说明：

- SPEC 中 `social_kick_out` 为“一期预留事件”；`leftReason=KICK_OUT` 标注为二期使用。
- 但“异常场景优先”要求我们先把口径写清楚：即便一期最终用 `social_member_left` 或 HTTP 403，也必须有一致的客户端行为。

## 1. 触发源（谁触发踢/封禁）

常见触发源：

- 运营后台（ADMIN）执行踢人/封禁（一期可先用“封禁账号”替代“踢出房间”）
- 风控/内容审核触发封禁
- 房间关闭导致强制离房（见 `flow-room-leave-and-recover.md`）

## 2. 服务端到客户端的“强制退场信号”（优先级）

客户端处理优先级从高到低：

1. WebSocket：`social_kick_out`（最直接）
2. WebSocket：`social_member_left` 且 `leftReason=KICK_OUT|BANNED`（若一期先复用 member_left）
3. HTTP 调用返回：403/401/业务错误码（用户继续操作时触发）
4. 订阅失败：重连后 `social_room_subscribe` 被拒绝（表示已无权限/已被踢/已封禁）

## 3. 被踢出房间（Kick Out）

### 3.1 推荐（有事件）：收到 `social_kick_out`

```mermaid
sequenceDiagram
  autonumber
  participant BE as Backend(Java)
  participant WS as WebSocket Push
  participant App as App(Godot)

  BE-->>WS: 推送 social_kick_out（target user）
  WS-->>App: social_kick_out(roomId, reason, serverTime)
  App->>App: 立即停止房间内所有动作入口（上麦/聊天/礼物/RTC）
  App->>App: 清理本地房态缓存（members/seats/latestMessages/version）
  App->>WS: send social_room_unsubscribe(roomId)（可选）
  App->>App: UI 退回大厅 + toast 提示（被踢出）
```

最低要求（客户端）：

- 收到该事件后，**无需再调用 leave 接口**（避免二次操作导致报错）；但可以调用也必须幂等。

### 3.2 备选（无 kick_out）：收到 `social_member_left` + leftReason

如果一期暂未实现 `social_kick_out`，建议复用：

- `social_member_left`：`userId` 为自己、`leftReason=KICK_OUT|BANNED`

客户端行为与 3.1 相同。

## 4. 被封禁（Ban）

封禁可能是“账号维度”（登录态失效）或“房间维度”（禁止进入/停留在某房间）。

### 4.1 账号维度封禁（推荐信号：401/踢下线）

```mermaid
sequenceDiagram
  autonumber
  participant App as App(Godot)
  participant BE as Backend(Java)

  Note over BE: 账号被封禁/强制下线
  App->>BE: 任意需要鉴权的请求
  BE-->>App: 401/业务错误码（例如 SOCIAL_AUTH_REQUIRED）
  App->>App: 清理会话 + 回登录页 + 提示封禁/登录失效
```

### 4.2 房间维度封禁（推荐信号：WS kick 或订阅拒绝）

```mermaid
sequenceDiagram
  autonumber
  participant App as App(Godot)
  participant WS as WebSocket
  participant BE as Backend(Java)

  App->>WS: send social_room_subscribe(roomId)
  WS->>BE: 校验权限（是否被封禁/是否可进入）
  BE-->>WS: 拒绝（reason=BANNED 或 forbidden）
  WS-->>App: subscribe failed / room_notice（实现方式自定）
  App->>App: 退回大厅 + 提示“无权限/已被封禁”
```

## 5. 客户端统一退场动作（必须一致）

无论 kick 还是 ban，一期统一做以下动作：

1. 立即禁用房间内交互入口（避免继续发 HTTP 造成噪音）
2. 停止 RTC（离开语音房/释放资源）
3. 清理本地 roomState（房间快照、version、成员/麦位缓存）
4. UI 回到大厅，并给出明确提示（可从 reason 映射）
5. 重连后不得自动进入房间，必须由用户重新选择（除非产品明确要求自动回房）

