---
owner: ""
status: "Draft"
phase: "phase-01"
version: "v0.1"
last_updated: "2026-05-16"
links:
  - "接口契约: ../../backend-java/api/openapi.yaml"
---

# 流程：进房（一期）

目标：把端到端的关键步骤写成可对照的顺序，联调时按图排查。

```mermaid
sequenceDiagram
  autonumber
  participant App as App(Godot)
  participant BE as Backend(Java)
  participant WS as WebSocket
  participant RTC as RTC(ZEGO)

  App->>BE: 登录 / 获取 Token（Mock 或正式）
  App->>BE: GET /app-api/social/rooms（分页）
  App->>BE: POST /app-api/social/rooms/{roomId}/enter
  BE-->>App: 返回房间快照（成员/麦位/在线数）
  App->>WS: 建立连接 + 订阅房间 Topic
  WS-->>App: 推送房态更新（成员/麦位/聊天/礼物）
  App->>BE: GET /app-api/social/rooms/{roomId}/rtc/join-params（一期 Mock）
  BE-->>App: RTC join params（当前 ZEGO）
  App->>RTC: loginRoom(roomId, userId, token)
```
