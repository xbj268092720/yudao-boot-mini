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

# 流程：最小礼物事件（一期）

一期策略：只做“礼物事件广播”，不做支付/背包/资产扣减。

```mermaid
sequenceDiagram
  autonumber
  participant App as App(Godot)
  participant BE as Backend(Java)
  participant DB as MySQL
  participant WS as WebSocket Push

  App->>BE: POST /app-api/social/rooms/{roomId}/gift-events
  BE->>BE: 校验登录(MEMBER)+在房间+礼物参数合法
  BE->>DB: 写入 SocialGiftEventDO（最小字段）
  BE-->>App: 200 OK
  BE-->>WS: 推送 social_gift_event
  WS-->>App: social_gift_event（房间内所有人）
  App->>App: 播放礼物动效/飘屏（本地效果）
```

幂等建议：客户端生成 `clientEventId`（UUID），服务端可按 `(roomId, userId, clientEventId)` 去重，避免弱网重试导致重复礼物。
