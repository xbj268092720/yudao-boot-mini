---
owner: "项目组待指定"
status: "Ready"
phase: "phase-01"
version: "v0.2"
last_updated: "2026-05-16"
links:
  - "../flows/flow-websocket.md"
  - "../flows/flow-room-enter.md"
  - "../flows/flow-seat.md"
  - "../flows/flow-chat.md"
  - "../flows/flow-rtc.md"
---

# Dev 环境联调说明（一期）

说明：本文件中的地址、账号、依赖实例属于运行时信息，需在真实 Dev 环境建立后回填，不在通用文档中预设造值。

## 1. 地址

- HTTP Base URL：`待填写`
- WebSocket URL：`待填写`
- Swagger UI：`待填写`

## 2. 账号与权限

- App（MEMBER）测试账号获取方式：`待填写`
- 后台（ADMIN）测试账号获取方式：`待填写`

## 3. 依赖服务

- MySQL：`待填写`
- Redis：`待填写`
- 第三方 RTC：`一期当前采用 ZEGO，默认 Mock`

建议服务端配置：

```text
SOCIAL_RTC_VENDOR=ZEGO
SOCIAL_RTC_MOCK_ENABLED=true
ZEGO_APP_ID=<服务端配置>
ZEGO_SERVER_SECRET=<仅服务端环境变量保存，不下发客户端>
```

## 4. 联调最小步骤

1. 获取 MEMBER Token，验证登录成功。
2. 调用房间列表接口，选择一个可进入房间。
3. 进入房间并建立 WebSocket 订阅。
4. 执行上麦/下麦，确认房态同步。
5. 发送聊天并验证广播。
6. 调用 RTC 参数接口，验证返回结构（一期可 Mock）。

## 5. 常见问题

- 连接失败：
  - 检查 HTTP Base URL 与网关路径是否一致。
  - 检查服务是否启动、端口是否开放。
- 鉴权失败：
  - 检查 Token 类型是否为 MEMBER。
  - 检查是否使用了过期 Token。
- RTC 入房失败：
  - 检查 `ZEGO_APP_ID`、`token`、`roomId`、`userId` 是否匹配。
  - 检查当前环境是否误把厂商服务端密钥暴露到客户端日志或返回体。
