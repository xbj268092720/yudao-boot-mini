---
owner: "项目组待指定"
status: "Ready"
phase: "phase-01"
version: "v0.2"
last_updated: "2026-05-16"
links:
  - "dev.md"
  - "../contracts/error-semantics.md"
  - "../contracts/idempotency.md"
---

# Test 环境联调说明（一期）

说明：本文件中的地址、账号、配置差异属于运行时信息，需在真实 Test 环境建立后回填。

## 1. 与 Dev 差异（必填）

| 项目 | Dev | Test |
|---|---|---|
| HTTP Base URL | `见 dev.md` | `待填写` |
| WebSocket URL | `见 dev.md` | `待填写` |
| Swagger UI | `见 dev.md` | `待填写` |
| 配置开关差异 | `待填写` | `待填写` |

## 2. 账号与权限

- App（MEMBER）测试账号获取方式：`待填写`
- 后台（ADMIN）测试账号获取方式：`待填写`

## 3. 联调目标

- 验证与 Dev 一致的主链路行为。
- 验证错误码语义与客户端处理口径。
- 验证上麦/下麦、聊天、礼物事件在弱网/重试场景下的可用性。

## 4. 回归用例（最小集）

- 登录失败/成功切换
- 进房成功与房间不存在
- 上麦冲突（被占位）
- 聊天频控命中
- RTC 参数获取失败回退提示
