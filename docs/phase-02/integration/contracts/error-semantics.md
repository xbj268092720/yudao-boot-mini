---
owner: "Codex"
status: "Draft"
phase: "phase-02"
version: "v0.1"
last_updated: "2026-05-16"
links:
  - "来源: ../specs/SPEC-backend-client-contract.md"
---

# 错误码语义与客户端处理（二期）

## 1. 总原则

- 客户端只能基于 `code` 做动作分支。
- 网络错误默认可重试，业务错误默认不可自动重试。
- 二期新增错误必须同步补齐 App 与 Admin Web 映射。

## 2. 二期关键错误码

| 错误码 | 含义 | App / Web 建议处理 | 是否可重试 |
|---|---|---|---|
| `SOCIAL_RTC_VENDOR_UNAVAILABLE` | RTC 厂商服务不可用 | 提示语音暂不可用，保留房间文本互动 | 否 |
| `SOCIAL_RTC_TOKEN_EXPIRED` | RTC 参数已过期 | 重新拉取 RTC 参数后重试 | 是 |
| `SOCIAL_GIFT_NOT_FOUND` | 礼物不存在 | 刷新礼物目录并提示 | 否 |
| `SOCIAL_GIFT_DISABLED` | 礼物已下架 | 刷新礼物目录并提示 | 否 |
| `SOCIAL_GIFT_SEND_TOO_FAST` | 送礼过快 | 本地提示稍后重试 | 是 |
| `SOCIAL_CHAT_AUDIT_REJECTED` | 聊天消息未通过审核 | 提示消息未发送成功 | 否 |
| `SOCIAL_CHAT_SEND_TOO_FAST` | 发言过快 | 本地提示稍后再发 | 是 |
| `SOCIAL_ROOM_OPERATION_FORBIDDEN` | 无权执行房间干预 | 后台提示无权限 | 否 |
| `SOCIAL_SEAT_LOCKED` | 麦位已锁定 | 刷新麦位并提示 | 否 |
| `SOCIAL_ROOM_SNAPSHOT_VERSION_EXPIRED` | 本地房态版本落后 | 强制重拉房间快照 | 是 |

