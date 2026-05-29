---
owner: "Codex"
status: "Ready"
phase: "phase-01"
version: "v0.1"
last_updated: "2026-05-16"
links:
  - "../specs/SPEC-backend-client-contract.md"
  - "../../backend-java/api/openapi.yaml"
  - "enums.md"
---

# 核心字段字典（一期）

目标：

1. 统一 App、Admin Web、后端对核心字段的理解。
2. 降低联调时“字段看名字会错意”的成本。

说明：

1. 本文只覆盖一期核心对象。
2. 真正的接口结构以 `openapi.yaml` 为准。

## 1. 用户与登录

### 1.1 Mock 登录请求

| 字段 | 类型 | 含义 |
|---|---|---|
| `deviceId` | `string` | 设备唯一标识；为空时服务端可自动生成测试用户 |
| `nickname` | `string` | 测试昵称 |
| `avatar` | `string` | 头像资源标识或地址 |
| `gender` | `int` | 性别，见 `enums.md` |

### 1.2 Mock 登录响应

| 字段 | 类型 | 含义 |
|---|---|---|
| `accessToken` | `string` | 访问令牌 |
| `refreshToken` | `string` | 刷新令牌 |
| `expiresTime` | `long` | 令牌过期时间戳（毫秒） |
| `user.userId` | `long` | 一期业务用户 ID |
| `user.nickname` | `string` | 用户昵称 |
| `user.avatar` | `string` | 头像资源或地址 |
| `user.avatarCode` | `string` | 统一头像编码 |
| `user.gender` | `int` | 性别枚举值 |

## 2. 房间列表与房间快照

### 2.1 房间列表项

| 字段 | 类型 | 含义 |
|---|---|---|
| `roomId` | `long` | 房间主键 |
| `roomName` | `string` | 房间展示名称 |
| `coverUrl` | `string` | 房间封面 |
| `onlineCount` | `int` | 当前在线人数快照 |
| `ownerUserId` | `long` | 房主用户 ID |
| `ownerNickname` | `string` | 房主昵称 |
| `roomStatus` | `string` | 房间状态，见 `enums.md` |
| `spaceResourceId` | `string` | Godot 场景资源标识 |
| `recommendWeight` | `int` | 列表排序权重，越大越靠前 |

### 2.2 房间快照

| 字段 | 类型 | 含义 |
|---|---|---|
| `roomId` | `long` | 房间 ID |
| `roomName` | `string` | 房间名称 |
| `roomStatus` | `string` | 房间状态 |
| `ownerUserId` | `long` | 房主 ID |
| `hostUserId` | `long` | 主持 ID，可为空 |
| `onlineCount` | `int` | 当前在线人数 |
| `space.spaceTemplateId` | `long` | 空间模板 ID |
| `space.resourceId` | `string` | Godot 场景资源 ID |
| `space.resourceVersion` | `string` | 资源版本 |
| `space.seatLayout` | `array` | 座位挂点布局 |
| `members` | `array` | 当前成员列表 |
| `seats` | `array` | 当前麦位列表 |
| `latestMessages` | `array` | 最近聊天消息 |
| `serverTime` | `long` | 服务端当前时间 |
| `version` | `long` | 房态版本号 |

## 3. 成员与麦位

### 3.1 成员模型

| 字段 | 类型 | 含义 |
|---|---|---|
| `userId` | `long` | 用户 ID |
| `nickname` | `string` | 用户昵称 |
| `avatar` | `string` | 头像资源或地址 |
| `avatarCode` | `string` | 统一头像编码 |
| `role` | `string` | 房间角色：`OWNER/HOST/AUDIENCE` |
| `onlineStatus` | `string` | 在线状态：`ONLINE/OFFLINE` |
| `joinedAt` | `long` | 进房时间 |

### 3.2 麦位模型

| 字段 | 类型 | 含义 |
|---|---|---|
| `seatNo` | `int` | 麦位编号，`0` 为主持位，`1..8` 为嘉宾位 |
| `seatType` | `string` | 麦位类型：`HOST/GUEST` |
| `status` | `string` | 麦位业务状态：`EMPTY/OCCUPIED/MUTED/LOCKED` |
| `userId` | `long` | 占位用户 ID，空位时可为空 |
| `nickname` | `string` | 占位用户昵称 |
| `muted` | `boolean` | 是否闭麦 |
| `locked` | `boolean` | 是否锁位，一期预留 |
| `updatedAt` | `long` | 最后更新时间 |

## 4. 聊天与礼物

### 4.1 聊天消息

| 字段 | 类型 | 含义 |
|---|---|---|
| `messageId` | `long` | 消息主键 |
| `roomId` | `long` | 房间 ID |
| `senderUserId` | `long` | 发送者 ID |
| `senderNickname` | `string` | 发送者昵称 |
| `messageType` | `string` | 一期默认 `TEXT` |
| `content` | `string` | 文本内容 |
| `createdAt` | `long` | 发送时间 |

### 4.2 最小礼物事件

| 字段 | 类型 | 含义 |
|---|---|---|
| `eventId` | `long` | 事件主键 |
| `roomId` | `long` | 房间 ID |
| `senderUserId` | `long` | 发送者 ID |
| `senderNickname` | `string` | 发送者昵称 |
| `receiverUserId` | `long` | 接收者 ID |
| `receiverNickname` | `string` | 接收者昵称 |
| `giftCode` | `string` | 礼物编码 |
| `giftName` | `string` | 礼物名称 |
| `giftCount` | `int` | 礼物数量 |
| `createdAt` | `long` | 事件时间 |

## 5. RTC 入房参数

| 字段 | 类型 | 含义 |
|---|---|---|
| `vendor` | `string` | RTC 厂商，一期当前为 `ZEGO` |
| `appId` | `string` | 厂商应用 ID |
| `roomId` | `string` | RTC 房间 ID |
| `userId` | `string` | RTC 用户 ID |
| `userName` | `string` | RTC 用户昵称 |
| `token` | `string` | 入房凭证 |
| `mock` | `boolean` | 是否为 Mock 参数 |
| `expireAt` | `long` | 过期时间戳（毫秒） |

## 6. Admin Web 核心对象

### 6.1 空间模板

| 字段 | 类型 | 含义 |
|---|---|---|
| `id` | `long` | 模板主键 |
| `name` | `string` | 空间名称 |
| `resourceId` | `string` | Godot 场景资源 ID |
| `resourceVersion` | `string` | 资源版本 |
| `seatLayoutJson` | `string` | 座位挂点 JSON |
| `cameraConfigJson` | `string` | 镜头配置 JSON |
| `status` | `int` | 启用/禁用状态 |

### 6.2 房间模板

| 字段 | 类型 | 含义 |
|---|---|---|
| `id` | `long` | 模板主键 |
| `name` | `string` | 模板名称 |
| `hostSeatCount` | `int` | 主持位数量 |
| `guestSeatCount` | `int` | 嘉宾位数量 |
| `guestClickTake` | `boolean` | 嘉宾位是否允许点击即上 |
| `defaultSpaceTemplateId` | `long` | 默认空间模板 ID |
| `status` | `int` | 启用/禁用状态 |

### 6.3 房间实例

| 字段 | 类型 | 含义 |
|---|---|---|
| `id` | `long` | 房间主键 |
| `roomName` | `string` | 房间名称 |
| `coverUrl` | `string` | 房间封面 |
| `ownerUserId` | `long` | 房主 ID |
| `hostUserId` | `long` | 主持 ID |
| `roomTemplateId` | `long` | 房间模板 ID |
| `spaceTemplateId` | `long` | 空间模板 ID |
| `status` | `string/int` | 房间状态 |
| `recommendWeight` | `int` | 推荐权重 |
