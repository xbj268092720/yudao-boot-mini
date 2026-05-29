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

# 流程：聊天发送与广播（一期）

一期策略：不做审核，先打通“发送 -> 落库/缓存 -> WebSocket 广播”。

```mermaid
sequenceDiagram
  autonumber
  participant App as App(Godot)
  participant BE as Backend(Java)
  participant DB as MySQL
  participant WS as WebSocket Push

  App->>BE: POST /app-api/social/rooms/{roomId}/chat/messages
  BE->>BE: 校验登录(MEMBER)+在房间+内容非空
  BE->>DB: 写入 SocialChatMessageDO
  BE-->>App: 200 OK（可返回 messageId/createdAt）
  BE-->>WS: 推送 social_chat_message
  WS-->>App: social_chat_message（房间内所有人）
  App->>App: 渲染消息（按 createdAt 排序）
```

补充约束：

- 客户端展示以推送为准（避免“本地先显示，推送又来一条”）；如果要本地乐观展示，请用 `clientMsgId` 做去重。
- 消息顺序：以 `createdAt` + `version`（如有）为准；不要依赖到达顺序。
