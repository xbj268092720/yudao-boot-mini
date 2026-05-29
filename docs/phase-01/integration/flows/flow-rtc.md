---
owner: ""
status: "Draft"
phase: "phase-01"
version: "v0.1"
last_updated: "2026-05-16"
links:
  - "SPEC: ../specs/SPEC-backend-client-contract.md"
  - "OpenAPI: ../../backend-java/api/openapi.yaml"
---

# 流程：RTC 入房参数获取（一期 Mock）

一期目标：一期当前按 ZEGO 跑通端侧链路与 UI，同时保持接口形态可替换为其他 RTC 厂商。

```mermaid
sequenceDiagram
  autonumber
  participant App as App(Godot)
  participant BE as Backend(Java)
  participant RTC as RTC SDK(ZEGO)

  App->>BE: GET /app-api/social/rooms/{roomId}/rtc/join-params
  BE->>BE: 校验登录(MEMBER)+在房间
  BE-->>App: 返回 mock Zego join params（含 expireAt）
  App->>RTC: loginRoom(roomId, userId, token, ...)
  RTC-->>App: joined / failed
```

建议约束：

- `expireAt` 到期后客户端需要重新获取参数再入房/续期（正式签发也会需要）。
- 失败提示区分“参数不可用”（业务错误码）与“SDK join 失败”（端侧错误）。
- 厂商服务端密钥只允许保存在服务端环境变量，不得写入客户端包体或日志。
