---
owner: ""
status: "Draft"
phase: "phase-01"
version: "v0.1"
last_updated: "2026-05-15"
links:
  - "来源: ../specs/SPEC-backend-client-contract.md"
  - "接口契约: ../../backend-java/api/openapi.yaml"
---

# 错误码语义与客户端处理（一期）

目标：同一错误在 App/Web 的提示与动作一致；同时明确哪些错误可重试、哪些必须回到登录/大厅。

## 1. 总原则

- 服务端必须返回结构化错误（不要把栈/裸异常透传给客户端）。
- 客户端不得通过“字符串匹配 message”判断行为，只能根据错误码（`code`）做分支。
- 对于网络超时/502/网断：客户端可重试；对于业务错误码：默认不重试。

## 2. 一期建议错误码（App 侧）

| 错误码 | 含义 | App 建议处理 | 是否可重试 |
|---|---|---|---|
| `SOCIAL_AUTH_REQUIRED` | 未登录或 Token 失效 | 清理会话并回登录 | 否 |
| `SOCIAL_USER_TYPE_INVALID` | 用户类型不是 MEMBER | 断开连接或拒绝请求 | 否 |
| `SOCIAL_ROOM_NOT_FOUND` | 房间不存在 | 返回大厅并提示 | 否 |
| `SOCIAL_ROOM_NOT_ONLINE` | 房间未上架或已关闭 | 返回大厅并提示 | 否 |
| `SOCIAL_ROOM_MEMBER_LIMIT` | 房间人数达到上限 | 保留大厅并提示 | 否 |
| `SOCIAL_USER_ALREADY_IN_ROOM` | 用户已在其他房间 | 提示“先退出原房间/重进” | 否 |
| `SOCIAL_SEAT_NOT_FOUND` | 麦位不存在 | 刷新房间快照 | 否 |
| `SOCIAL_SEAT_OCCUPIED` | 麦位已被占用 | 刷新麦位并提示 | 否 |
| `SOCIAL_USER_ALREADY_ON_SEAT` | 用户已在麦位上 | 刷新麦位 | 否 |
| `SOCIAL_HOST_SEAT_FORBIDDEN` | 无权上主持位 | 提示无权限 | 否 |
| `SOCIAL_CHAT_CONTENT_EMPTY` | 聊天内容为空 | 本地提示 | 否 |
| `SOCIAL_RTC_PARAMS_UNAVAILABLE` | RTC 参数不可用 | 提示语音暂不可用 | 否 |
| `SOCIAL_FORBIDDEN` | 被封禁/无权限（房间或账号） | 退回大厅或回登录（按场景） | 否 |

## 3. 统一错误结构（建议）

如果你们后端已有统一返回结构（例如 `R<T>`），这里仅约束最小字段：

- `code`：错误码（字符串或数字，但推荐字符串）
- `message`：可展示/可日志的简短信息
- `data`：可选，给客户端补充上下文（例如 `roomId`、`seatNo`）
