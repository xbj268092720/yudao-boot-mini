---
owner: "Codex"
status: "Draft"
phase: "phase-02"
version: "v0.1"
last_updated: "2026-05-16"
links:
  - "../specs/SPEC-backend-client-contract.md"
  - "enums.md"
---

# 核心字段字典（二期）

说明：

1. 二期延续一期对象模型，只补充正式版本所需字段。
2. 接口最终字段以 OpenAPI 为准。

## 1. RTC 入房参数

| 字段 | 类型 | 含义 |
|---|---|---|
| `vendor` | `string` | RTC 厂商 |
| `appId` | `string` | RTC 应用 ID |
| `roomId` | `string` | RTC 房间标识 |
| `userId` | `string` | RTC 用户标识 |
| `userName` | `string` | RTC 用户昵称 |
| `token` | `string` | 真实入房凭证 |
| `mock` | `boolean` | 是否为 Mock 参数 |
| `expireAt` | `long` | 过期时间戳 |

## 2. 礼物目录项

| 字段 | 类型 | 含义 |
|---|---|---|
| `giftId` | `long` | 礼物主键 |
| `giftCode` | `string` | 礼物编码 |
| `giftName` | `string` | 礼物名称 |
| `giftPrice` | `int` | 展示价格占位，整数最小单位 |
| `iconUrl` | `string` | 礼物图标 |
| `effectCode` | `string` | 动效标识 |
| `status` | `string` | 启用/禁用 |
| `sort` | `int` | 排序值 |

## 3. 送礼请求

| 字段 | 类型 | 含义 |
|---|---|---|
| `roomId` | `long` | 房间 ID |
| `receiverUserId` | `long` | 接收人 ID |
| `giftCode` | `string` | 礼物编码 |
| `giftCount` | `int` | 赠送数量 |
| `clientEventId` | `string` | 客户端幂等键 |

## 4. 礼物事件

| 字段 | 类型 | 含义 |
|---|---|---|
| `eventId` | `long` | 事件主键 |
| `roomId` | `long` | 房间 ID |
| `senderUserId` | `long` | 发送者 ID |
| `receiverUserId` | `long` | 接收者 ID |
| `giftCode` | `string` | 礼物编码 |
| `giftCount` | `int` | 数量 |
| `effectCode` | `string` | 动效标识 |
| `createdAt` | `long` | 创建时间 |

## 5. 聊天消息

| 字段 | 类型 | 含义 |
|---|---|---|
| `messageId` | `long` | 消息 ID |
| `roomId` | `long` | 房间 ID |
| `senderUserId` | `long` | 发送者 ID |
| `content` | `string` | 文本内容 |
| `auditStatus` | `string` | 审核状态 |
| `createdAt` | `long` | 创建时间 |

## 6. 房间干预记录

| 字段 | 类型 | 含义 |
|---|---|---|
| `operationId` | `long` | 操作记录 ID |
| `roomId` | `long` | 房间 ID |
| `action` | `string` | 干预动作 |
| `targetUserId` | `long` | 目标用户，可为空 |
| `seatNo` | `int` | 目标麦位，可为空 |
| `operatorId` | `long` | 后台操作人 ID |
| `reason` | `string` | 原因说明 |
| `createdAt` | `long` | 操作时间 |

