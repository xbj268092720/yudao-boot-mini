---
owner: ""
status: "Draft"
phase: "phase-01"
version: "v1.2"
last_updated: "2026-05-15"
links:
  - "架构基线: ../../../common/architecture/overview.md"
  - "产品方向总结: ../../../产品方向总结.md"
  - "产品核心分析: ../../../产品核心分析.MD"
  - "客户端一期开发方案: ../../app-godot/spec/SPEC-app-phase-01.md"
---

# SPEC：后端一期开发方案与客户端交互契约

原文标题：虚拟社交后端一期开发方案与客户端交互契约

---

## 1. 目标与结论

### 1.1 一期后端目标

后端一期目标是支撑客户端完成以下闭环：

**移动端登录 -> 房间列表 -> 进入语音房 -> 房态同步 -> 固定麦位上麦/下麦 -> 聊天广播 -> RTC 入房参数 Mock -> 后台配置房间模板与空间配置。**

### 1.2 当前执行结论

1. 新增 `yudao-module-social` 作为虚拟社交主业务模块。
2. 移动端接口统一走 `/app-api/social/**`。
3. 管理后台接口统一走 `/admin-api/social/**`。
4. 移动端用户按 `UserTypeEnum.MEMBER` 隔离，不复用后台运营管理员账号。
5. 一期建议新建社交用户资料扩展表，承接 Avatar、昵称、性别、头像等产品资料。
6. 房间基础配置、空间模板、房间模板放 MySQL。
7. 房间在线成员、当前麦位、在线人数、短期房态放 Redis。
8. 聊天一期不审核；从正式运营角度，保留审核字段与审核入口。
9. 礼物一期建议做“最小礼物事件广播”，不做支付、背包、资产扣减。
10. 一期继续采用 ZEGO，由后端接口返回 RTC Mock 参数；同时在服务层保留第三方 RTC Provider 抽象，便于后续更换。

---

## 2. yudao 现有体系判断

### 2.1 已具备的隔离能力

当前仓库具备后台运营和移动端用户隔离的底层基础：

| 能力 | 当前现状 | 判断 |
|---|---|---|
| 用户类型 | `UserTypeEnum` 已定义 `MEMBER=1`、`ADMIN=2` | 具备端侧用户类型隔离基础 |
| URL 前缀 | Web 框架默认 `/app-api` 映射会员端，`/admin-api` 映射后台端 | 具备接口前缀隔离基础 |
| Token 校验 | `TokenAuthenticationFilter` 会按 URL 前缀校验 token 的 `userType` | 具备 Token 类型隔离基础 |
| WebSocket Session | WebSocket Session 按 `userType + userId` 管理 | 具备实时连接隔离基础 |
| OAuth2 Token | token 数据包含 `userId`、`userType`、`clientId`、`scopes` | 具备统一 Token 承载能力 |

### 2.2 当前不足

当前仓库是 `yudao-boot-mini`，并没有完整会员模块：

1. 根 `pom.xml` 中 `yudao-module-member` 被注释。
2. `yudao-module-social` 目录当前不存在，需要新建并纳入 Maven。
3. `MemberServiceImpl` 通过反射依赖 `module.member.api.user.MemberUserApi`，说明会员用户能力在 mini 仓里不是完整落地状态。
4. 管理后台认证能力完整度高于移动端用户认证能力。

### 2.3 建议

一期不要让 Godot 移动端直接使用后台运营账号，也不要把真实 C 端用户塞进后台管理员表。

推荐方案：

1. 保留 yudao 的 `UserTypeEnum.MEMBER`、OAuth2 Token、`/app-api` 隔离机制。
2. 在 `yudao-module-social` 内建立移动端社交用户资料扩展。
3. 一期登录可先做 `social app mock login` 或接入现有 OAuth2 Token 创建能力，生成 `MEMBER` 类型 token。
4. 后续如果引入完整 `yudao-module-member`，再把社交用户资料关联到会员用户主表。

---

## 3. 后端模块规划

### 3.1 Maven 模块

新增：

```text
yudao-module-social/
├─ pom.xml
└─ src/main/java/cn/iocoder/yudao/module/social/
```

根 `pom.xml` 需要增加：

```xml
<module>yudao-module-social</module>
```

`yudao-server` 需要依赖 `yudao-module-social-biz` 或当前项目采用的模块打包方式。具体 Maven 拆分以现有 `yudao-module-system`、`yudao-module-infra` 的结构为准。

当前 `yudao-boot-mini` 的 `yudao-module-system`、`yudao-module-infra` 均为单 `jar` 模块，一期 `yudao-module-social` 也采用单模块 `jar` 结构，不做 `api/biz` 拆分。后续如模块边界扩大，再评估拆出 `social-api`。

一期 `yudao-module-social/pom.xml` 依赖建议：

| 依赖 | 用途 |
|---|---|
| `yudao-module-system` | OAuth2 Token、用户类型、权限、日志、字典等 |
| `yudao-module-infra` | WebSocket、Redis、基础设施能力 |
| `yudao-spring-boot-starter-security` | 登录态与鉴权 |
| `yudao-spring-boot-starter-mybatis` | MyBatis Plus 数据访问 |
| `yudao-spring-boot-starter-redis` | Redis 热状态与锁 |
| `spring-boot-starter-validation` | 参数校验 |

### 3.2 包结构

```text
cn.iocoder.yudao.module.social
├─ controller
│  ├─ app
│  │  ├─ auth
│  │  ├─ profile
│  │  ├─ room
│  │  ├─ seat
│  │  ├─ chat
│  │  └─ rtc
│  └─ admin
│     ├─ room
│     ├─ space
│     └─ template
├─ service
│  ├─ auth
│  ├─ profile
│  ├─ room
│  ├─ seat
│  ├─ chat
│  ├─ rtc
│  └─ websocket
├─ dal
│  ├─ dataobject
│  ├─ mysql
│  └─ redis
├─ convert
├─ enums
├─ framework
└─ websocket
```

### 3.3 领域职责

| 领域 | 职责 |
|---|---|
| `auth` | 移动端登录、Mock 登录、Token 创建与会话信息 |
| `profile` | 社交资料、Avatar 摘要、展示资料 |
| `room` | 房间配置、房间生命周期、进房退房 |
| `seat` | 主持位、嘉宾位、上麦、下麦、闭麦状态 |
| `chat` | 房间文本消息、系统消息、广播 |
| `rtc` | RTC 入房参数 Mock、当前 ZEGO 接入、后续可替换其他 RTC 厂商 |
| `websocket` | 房间事件推送、房间订阅、消息分发 |
| `space` | 空间模板、房间 3D 配置、资源引用 |

### 3.4 开发文件清单

一期建议按以下文件粒度落地，名称可按实际编码规范微调。

#### 3.4.1 App Controller

| 文件 | 职责 |
|---|---|
| `AppSocialAuthController` | Mock 登录、退出登录 |
| `AppSocialProfileController` | 当前用户资料查询与修改 |
| `AppSocialRoomController` | 房间列表、房间详情、进房、离房 |
| `AppSocialSeatController` | 上麦、下麦、自己开麦/闭麦 |
| `AppSocialChatController` | 发送聊天消息 |
| `AppSocialGiftController` | 发送最小礼物事件 |
| `AppSocialRtcController` | 获取 RTC Mock 入房参数（当前 ZEGO） |

#### 3.4.2 Admin Controller

| 文件 | 职责 |
|---|---|
| `AdminSocialRoomController` | 房间实例分页、创建、更新、上下架、设置房主/主持 |
| `AdminSocialRoomTemplateController` | 房间模板 CRUD |
| `AdminSocialSpaceTemplateController` | 空间模板 CRUD |

#### 3.4.3 Service

| 文件 | 职责 |
|---|---|
| `SocialAuthService` | Mock 用户识别、资料初始化、MEMBER Token 创建 |
| `SocialProfileService` | 社交资料查询与更新 |
| `SocialRoomService` | 房间配置、列表、详情、进房、离房、快照构建 |
| `SocialSeatService` | 麦位原子占用、释放、闭麦、麦位变更记录 |
| `SocialChatService` | 聊天落库、最近消息缓存、广播 |
| `SocialGiftService` | 最小礼物事件落库与广播 |
| `SocialRtcService` | RTC Mock 参数生成、统一调用 `SocialRtcProvider`、当前由 ZEGO 实现 |
| `SocialRoomEventService` | 房间事件统一封装与推送 |

#### 3.4.4 DAL

| 文件 | 职责 |
|---|---|
| `SocialUserProfileDO` / `SocialUserProfileMapper` | 社交资料 |
| `SocialRoomDO` / `SocialRoomMapper` | 房间实例 |
| `SocialRoomTemplateDO` / `SocialRoomTemplateMapper` | 房间模板 |
| `SocialSpaceTemplateDO` / `SocialSpaceTemplateMapper` | 空间模板 |
| `SocialRoomMemberRecordDO` / `SocialRoomMemberRecordMapper` | 进出房记录 |
| `SocialChatMessageDO` / `SocialChatMessageMapper` | 聊天消息 |
| `SocialGiftEventDO` / `SocialGiftEventMapper` | 礼物事件 |
| `SocialSeatChangeRecordDO` / `SocialSeatChangeRecordMapper` | 麦位变更记录 |
| `SocialRoomRedisDAO` | 在线成员、当前房间、版本号 |
| `SocialSeatRedisDAO` | 麦位状态、麦位原子占用 |
| `SocialChatRedisDAO` | 最近消息缓存 |

#### 3.4.5 WebSocket

| 文件 | 职责 |
|---|---|
| `SocialRoomSubscribeMessage` | 订阅房间请求 DTO |
| `SocialRoomUnsubscribeMessage` | 取消订阅请求 DTO |
| `SocialRoomSubscribeListener` | 校验 MEMBER、订阅房间、推送快照 |
| `SocialRoomUnsubscribeListener` | 取消房间订阅 |
| `SocialRoomWebSocketSender` | 按房间成员批量推送 `social_*` 事件 |

### 3.5 分层调用规则

1. Controller 只做参数校验、登录用户获取、调用 Service、返回 VO。
2. Service 承担业务规则、事务边界、Redis/MySQL 协同、WebSocket 事件触发。
3. Mapper 只做 MySQL 访问，不处理业务规则。
4. RedisDAO 只封装 key 和原子操作，不直接拼业务响应。
5. WebSocket Listener 只处理连接侧订阅和鉴权，不承接上麦、聊天等核心业务写操作。
6. Convert 统一负责 DO、VO、DTO、事件 payload 转换。

### 3.6 事务与事件边界

| 场景 | MySQL 事务 | Redis 操作 | WebSocket 推送 |
|---|---|---|---|
| Mock 登录 | 创建/更新资料、创建 Token | 无或写登录辅助缓存 | 不推送 |
| 进入房间 | 写进房记录 | 写在线成员、当前房间、刷新 TTL | 推送 `social_member_joined` 和快照 |
| 离开房间 | 更新离房记录、必要时写麦位变更记录 | 清理在线状态、当前房间、本人麦位 | 推送 `social_member_left`、必要时推送 `social_seat_changed` |
| 上麦 | 可写麦位变更记录 | 原子占位、递增 version | 推送 `social_seat_changed` |
| 下麦 | 可写麦位变更记录 | 原子释放、递增 version | 推送 `social_seat_changed` |
| 闭麦/开麦 | 可写麦位变更记录 | 更新麦位状态、递增 version | 推送 `social_seat_changed` |
| 聊天 | 消息落库 | 写最近消息、递增 version | 推送 `social_chat_message` |
| 礼物事件 | 事件落库 | 递增 version | 推送 `social_gift_event` |
| 关闭房间 | 更新房间状态 | 清理房态热数据 | 推送 `social_room_closed` |

原则：

1. MySQL 事务提交成功后再推送 WebSocket 事件。
2. Redis 原子操作失败时，不写 MySQL 变更记录。
3. WebSocket 推送失败不回滚已完成的业务状态，但需要记录日志。
4. 涉及 MySQL 与 Redis 双写时，Service 需要定义失败补偿策略；一期优先保证核心状态以 Redis 当前房态为准、MySQL 记录用于追溯。

---

## 4. 用户与权限模型

### 4.1 用户类型

| 端侧 | URL 前缀 | 用户类型 | 说明 |
|---|---|---|---|
| 移动端 Godot | `/app-api` | `UserTypeEnum.MEMBER` | C 端用户、房间用户、主播、房主 |
| 管理后台 | `/admin-api` | `UserTypeEnum.ADMIN` | 运营、审核、配置人员 |

### 4.2 数据模型建议

一期建议采用“账号身份 + 社交资料扩展”的方式：

| 表 | 用途 |
|---|---|
| `social_user_profile` | 移动端用户社交资料扩展 |
| `social_room` | 房间主表 |
| `social_room_template` | 房间模板 |
| `social_space_template` | 3D 空间模板 |
| `social_room_member_record` | 进出房记录 |
| `social_chat_message` | 聊天消息记录 |
| `social_gift_event` | 一期最小礼物事件记录，支付能力不做 |

说明：

1. 若后续引入完整会员模块，`social_user_profile.user_id` 关联会员用户 ID。
2. 在当前 mini 仓阶段，可先让 `social_user_profile.user_id` 对应 OAuth2 Token 中的 `MEMBER` 用户 ID。
3. 不建议用 `AdminUserDO` 承载移动端用户资料。

### 4.3 后台权限

后台一期需要配置页面：

1. 房间模板管理。
2. 空间配置管理。
3. 房间实例管理。
4. 房间上下架。
5. 房主/主持初始配置。

后台接口走 `/admin-api/social/**`，使用现有 ADMIN Token 和权限体系。菜单、按钮权限在正式开发时按 yudao 菜单权限表补 SQL。

---

## 5. 传统语音房业务模型建议

### 5.1 通用角色

传统语音房通常有三类核心角色：

| 角色 | 通用定义 | 一期建议 |
|---|---|---|
| 房主 | 房间资产和规则的拥有者，通常具备最高房间管理权 | 作为房间 owner，负责房间归属和后台配置 |
| 主持 | 当前场次的秩序与氛围组织者，负责控场 | 设置 1 个主持位，进入房间后可上主持位 |
| 嘉宾 | 参与语音互动的人 | 固定 8 个嘉宾位，点击即上 |

### 5.2 房主与主持区别

房主更偏“产权和治理”，主持更偏“当前场次控场”。

| 能力 | 房主 | 主持 |
|---|---|---|
| 房间归属 | 是 | 否 |
| 修改房间资料 | 是 | 否，或仅部分 |
| 设置主持 | 是 | 否 |
| 踢人/踢麦 | 通常有 | 可授权有 |
| 控麦/闭麦他人 | 通常有 | 通常有 |
| 组织聊天氛围 | 可做 | 核心职责 |
| 离开后身份是否保留 | 保留 | 当前场次角色，可变 |

一期建议：

1. 数据模型保留 `ownerUserId`、`hostSeatUserId`。
2. 一期只实现主持位和 8 个嘉宾位的展示与点击即上。
3. 房主高级管理能力不做复杂化，只保留字段和后台配置入口。
4. 踢人、踢麦、锁麦、房管、主持转让放二期。

### 5.3 麦位规则

一期固定：

1. 1 个主持位。
2. 8 个嘉宾位。
3. 嘉宾位点击即上。
4. 同一用户同一时间只能占一个麦位。
5. 用户下麦后释放麦位。
6. 用户离房自动下麦。
7. 主持位是否允许普通用户点击即上，由房间配置控制；默认建议仅房主或后台指定用户可上主持位。

### 5.4 房间状态

房间状态建议：

| 状态 | 说明 |
|---|---|
| `DRAFT` | 草稿，仅后台可见 |
| `ONLINE` | 上架，可进入 |
| `PAUSED` | 暂停进入 |
| `CLOSED` | 关闭，不可进入 |

麦位状态建议：

| 状态 | 说明 |
|---|---|
| `EMPTY` | 空位 |
| `OCCUPIED` | 有用户 |
| `MUTED` | 有用户但业务闭麦 |
| `LOCKED` | 锁定位，一期可预留不实现 |

---

## 6. HTTP 接口契约

### 6.1 移动端接口

统一前缀：`/app-api/social`

| 接口 | 方法 | 用途 | 一期说明 |
|---|---|---|---|
| `/auth/mock-login` | `POST` | Mock 登录 | 返回 MEMBER Token，后续替换正式登录 |
| `/auth/logout` | `POST` | 退出登录 | 清理 token |
| `/profile/get` | `GET` | 当前用户资料 | 返回社交资料 |
| `/profile/update` | `PUT` | 修改资料 | 一期可只支持昵称、头像、Avatar 摘要 |
| `/rooms` | `GET` | 房间列表 | 只返回上架房间 |
| `/rooms/{roomId}` | `GET` | 房间详情 | 返回房间基础信息 |
| `/rooms/{roomId}/enter` | `POST` | 进入房间 | 写入在线状态，返回房间快照 |
| `/rooms/{roomId}/leave` | `POST` | 离开房间 | 清理在线状态，自动下麦 |
| `/rooms/{roomId}/seats/{seatNo}/take` | `POST` | 上麦 | 嘉宾位点击即上 |
| `/rooms/{roomId}/seats/mine/leave` | `POST` | 下麦 | 释放本人麦位 |
| `/rooms/{roomId}/seats/mine/mute` | `POST` | 自己闭麦/开麦 | 更新业务麦位状态 |
| `/rooms/{roomId}/chat/messages` | `POST` | 发送聊天 | 不审核，直接广播和记录 |
| `/rooms/{roomId}/rtc/join-params` | `GET` | 获取 RTC 入房参数 | 一期 Mock |
| `/rooms/{roomId}/gift-events` | `POST` | 最小礼物事件 | 不扣费，仅广播 |

### 6.2 管理后台接口

统一前缀：`/admin-api/social`

| 接口 | 方法 | 用途 |
|---|---|---|
| `/room-templates/page` | `GET` | 房间模板分页 |
| `/room-templates/create` | `POST` | 创建房间模板 |
| `/room-templates/update` | `PUT` | 更新房间模板 |
| `/room-templates/delete` | `DELETE` | 删除房间模板 |
| `/space-templates/page` | `GET` | 空间模板分页 |
| `/space-templates/create` | `POST` | 创建空间模板 |
| `/space-templates/update` | `PUT` | 更新空间模板 |
| `/rooms/page` | `GET` | 房间实例分页 |
| `/rooms/create` | `POST` | 创建房间 |
| `/rooms/update` | `PUT` | 更新房间 |
| `/rooms/update-status` | `PUT` | 上架、暂停、关闭 |
| `/rooms/set-owner` | `PUT` | 设置房主 |
| `/rooms/set-host` | `PUT` | 设置默认主持 |

### 6.3 返回模型原则

1. HTTP 返回使用 yudao 现有 `CommonResult<T>`。
2. 分页使用 yudao 现有 `PageResult<T>`。
3. 时间字段使用现有项目序列化策略。
4. 移动端 DTO 不返回后台权限字段。
5. 后台 DTO 不暴露实时 Redis 内部结构，只通过聚合字段展示在线状态。

### 6.4 一期核心 DTO 草案

以下 DTO 为一期默认契约草案，字段命名在正式编码时应转为 Java VO/DTO，并保持 Godot 客户端 DTO 同步。

#### 6.4.1 Mock 登录

请求：

```json
{
  "deviceId": "editor-device-001",
  "nickname": "测试用户",
  "avatar": "default_avatar_01",
  "gender": 0
}
```

响应：

```json
{
  "accessToken": "mock-member-access-token",
  "refreshToken": "mock-member-refresh-token",
  "expiresTime": 1778835600000,
  "user": {
    "userId": 10001,
    "nickname": "测试用户",
    "avatar": "default_avatar_01",
    "avatarCode": "avatar_default",
    "gender": 0
  }
}
```

Mock 登录规则：

1. `deviceId` 为空时由服务端生成测试用户。
2. `deviceId` 已存在时复用同一个 `social_user_profile`。
3. 首次登录自动创建 `social_user_profile`。
4. OAuth2 Token 必须创建为 `UserTypeEnum.MEMBER`。
5. `clientId` 一期使用 `social-godot-app`，并写入初始化数据。
6. `scopes` 一期使用 `social:app`。
7. Mock 登录必须支持 refresh token；若当前 OAuth2 实现不满足，应先补齐服务端能力。

#### 6.4.2 房间列表项

```json
{
  "roomId": 1001,
  "roomName": "星光语音房",
  "coverUrl": "https://example.com/cover.png",
  "onlineCount": 12,
  "ownerUserId": 10001,
  "ownerNickname": "房主昵称",
  "roomStatus": "ONLINE",
  "spaceResourceId": "room_stage_01",
  "recommendWeight": 100
}
```

#### 6.4.3 房间快照

```json
{
  "roomId": 1001,
  "roomName": "星光语音房",
  "roomStatus": "ONLINE",
  "ownerUserId": 10001,
  "hostUserId": 10002,
  "onlineCount": 12,
  "space": {
    "spaceTemplateId": 2001,
    "resourceId": "room_stage_01",
    "resourceVersion": "v1",
    "seatLayout": []
  },
  "members": [],
  "seats": [],
  "latestMessages": [],
  "serverTime": 1778832000000,
  "version": 1024
}
```

#### 6.4.4 成员模型

```json
{
  "userId": 10001,
  "nickname": "用户昵称",
  "avatar": "default_avatar_01",
  "avatarCode": "avatar_default",
  "role": "AUDIENCE",
  "onlineStatus": "ONLINE",
  "joinedAt": 1778831000000
}
```

#### 6.4.5 麦位模型

```json
{
  "seatNo": 1,
  "seatType": "GUEST",
  "status": "OCCUPIED",
  "userId": 10001,
  "nickname": "用户昵称",
  "muted": false,
  "locked": false,
  "updatedAt": 1778831000000
}
```

麦位编号规则：

1. `seatNo=0` 表示主持位。
2. `seatNo=1..8` 表示 8 个嘉宾位。
3. `seatType=HOST` 表示主持位。
4. `seatType=GUEST` 表示嘉宾位。

#### 6.4.6 聊天消息

```json
{
  "messageId": 90001,
  "roomId": 1001,
  "senderUserId": 10001,
  "senderNickname": "用户昵称",
  "messageType": "TEXT",
  "content": "你好",
  "createdAt": 1778831000000
}
```

#### 6.4.7 最小礼物事件

```json
{
  "eventId": 80001,
  "roomId": 1001,
  "senderUserId": 10001,
  "senderNickname": "用户昵称",
  "receiverUserId": 10002,
  "receiverNickname": "接收用户",
  "giftCode": "test_flower",
  "giftName": "测试鲜花",
  "giftCount": 1,
  "createdAt": 1778831000000
}
```

#### 6.4.8 RTC 入房参数

```json
{
  "vendor": "ZEGO",
  "appId": "mock-zego-app-id",
  "roomId": "social-room-1001",
  "userId": "10001",
  "userName": "用户昵称",
  "token": "mock-zego-token",
  "mock": true,
  "expireAt": 1778835600000
}
```

### 6.5 一期错误码建议

| 错误码 | 说明 | 客户端处理 |
|---|---|---|
| `SOCIAL_AUTH_REQUIRED` | 未登录或 Token 失效 | 清理会话并回登录 |
| `SOCIAL_USER_TYPE_INVALID` | 用户类型不是 MEMBER | 断开连接或拒绝请求 |
| `SOCIAL_ROOM_NOT_FOUND` | 房间不存在 | 返回大厅并提示 |
| `SOCIAL_ROOM_NOT_ONLINE` | 房间未上架或已关闭 | 返回大厅并提示 |
| `SOCIAL_ROOM_MEMBER_LIMIT` | 房间人数达到上限 | 保留大厅并提示 |
| `SOCIAL_USER_ALREADY_IN_ROOM` | 用户已在其他房间 | 先退出原房间或提示重进 |
| `SOCIAL_SEAT_NOT_FOUND` | 麦位不存在 | 刷新房间快照 |
| `SOCIAL_SEAT_OCCUPIED` | 麦位已被占用 | 刷新麦位并提示 |
| `SOCIAL_USER_ALREADY_ON_SEAT` | 用户已在麦位上 | 刷新麦位 |
| `SOCIAL_HOST_SEAT_FORBIDDEN` | 无权上主持位 | 提示无权限 |
| `SOCIAL_CHAT_CONTENT_EMPTY` | 聊天内容为空 | 本地提示 |
| `SOCIAL_RTC_PARAMS_UNAVAILABLE` | RTC 参数不可用 | 提示语音暂不可用 |

### 6.6 API 加密策略

一期确认 `/app-api/social/**` 配置 API 加密豁免，Godot 客户端不实现接口加解密。理由：

1. Godot 客户端先打通 HTTP/WebSocket/RTC 主链路。
2. 当前项目 API 加密能力主要服务通用 Web 前端接入，Godot 侧实现成本会影响一期效率。
3. 正式上线前再统一评估移动端加密、签名、防重放和设备风控。

开发要求：

1. 如果当前环境全局启用 API 加密，需要为 `/app-api/social/**` 配置豁免。
2. Mock 登录、房间、聊天、RTC 参数接口在正式运营前必须复核传输安全策略。
3. 登录与 Token 接口即使一期 Mock，也不得在日志中输出完整 Token。

### 6.7 VO 文件建议

按 yudao 现有风格，每个接口建议建立独立 VO，避免 Map 或裸 DTO 穿透到 Controller。

| 接口域 | 请求 VO | 响应 VO |
|---|---|---|
| Auth | `SocialMockLoginReqVO` | `SocialLoginRespVO`、`SocialUserProfileRespVO` |
| Profile | `SocialProfileUpdateReqVO` | `SocialUserProfileRespVO` |
| Room | `SocialRoomPageReqVO` | `SocialRoomSummaryRespVO`、`SocialRoomDetailRespVO`、`SocialRoomSnapshotRespVO` |
| Seat | `SocialSeatTakeReqVO`、`SocialSeatMuteReqVO` | `SocialSeatRespVO` |
| Chat | `SocialChatSendReqVO` | `SocialChatMessageRespVO` |
| Gift | `SocialGiftSendReqVO` | `SocialGiftEventRespVO` |
| RTC | 无或 `SocialRtcJoinParamsReqVO` | `SocialRtcJoinParamsRespVO` |
| Admin Room | `SocialRoomSaveReqVO`、`SocialRoomPageReqVO`、`SocialRoomUpdateStatusReqVO`、`SocialRoomSetOwnerReqVO`、`SocialRoomSetHostReqVO` | `SocialRoomRespVO` |
| Admin Template | `SocialRoomTemplateSaveReqVO`、`SocialRoomTemplatePageReqVO` | `SocialRoomTemplateRespVO` |
| Admin Space | `SocialSpaceTemplateSaveReqVO`、`SocialSpaceTemplatePageReqVO` | `SocialSpaceTemplateRespVO` |

### 6.8 Controller 鉴权要求

1. `/app-api/social/auth/mock-login` 允许匿名访问。
2. 除 Mock 登录外，所有 `/app-api/social/**` 接口必须登录且用户类型为 `MEMBER`。
3. 所有 `/admin-api/social/**` 接口必须登录且用户类型为 `ADMIN`。
4. 后台写操作必须配置按钮权限。
5. 移动端接口不使用后台菜单权限，但必须校验用户是否在房间、是否在麦位、是否有主持位权限。

### 6.9 接口开发顺序

建议按以下顺序实现，避免前端联调等待：

1. `POST /auth/mock-login`
2. `GET /profile/get`
3. 后台空间模板 CRUD
4. 后台房间模板 CRUD
5. 后台房间实例 CRUD 与上下架
6. `GET /rooms`
7. `POST /rooms/{roomId}/enter`
8. WebSocket 订阅与 `social_room_snapshot`
9. `POST /rooms/{roomId}/seats/{seatNo}/take`
10. `POST /rooms/{roomId}/seats/mine/leave`
11. `POST /rooms/{roomId}/chat/messages`
12. `GET /rooms/{roomId}/rtc/join-params`
13. `POST /rooms/{roomId}/gift-events`
14. `POST /rooms/{roomId}/leave`

---

## 7. WebSocket 交互契约

### 7.1 建连方案建议

传统语音房常见方案有两类：

| 方案 | 说明 | 优缺点 |
|---|---|---|
| 登录后全局连接，进房后订阅房间 | 一个连接承载全局事件和房间事件 | 适合长期在线、消息统一、重连恢复清晰 |
| 进入房间后才连接 | 房间内才有 WebSocket | 简单，但跨页面消息和恢复能力弱 |

一期建议采用：**登录后建立全局 WebSocket，进入房间后发送订阅房间消息。**

原因：

1. 语音房用户常在大厅和房间之间切换，全局连接更利于统一在线态。
2. 后续可承载私信、关注反馈、系统通知、礼物全服飘屏等事件。
3. 重连后可以按当前客户端路由重新订阅房间。
4. yudao 当前 WebSocket Session 已按 `userType + userId` 管理，适合全局连接。

### 7.2 连接地址

沿用当前配置：

```text
/infra/ws?token={accessToken}
```

说明：

1. 当前 WebSocket 握手支持通过 `token` 参数认证。
2. Token 中应是 `UserTypeEnum.MEMBER`。
3. 房间业务订阅通过 WebSocket 消息完成，不通过新建多个连接完成。

### 7.2.1 用户类型校验

由于当前 WebSocket 路径 `/infra/ws` 不属于 `/app-api`，不能只依赖 URL 前缀完成 `MEMBER` 校验。

一期要求：

1. 所有 `social_*` WebSocket 监听器必须读取 session 中的 `LoginUser`。
2. `LoginUser.userType` 必须等于 `UserTypeEnum.MEMBER`。
3. 不是 MEMBER 的连接不得订阅房间，不得接收房间业务事件。
4. 未登录连接只允许底层心跳，不允许处理业务消息。
5. 服务端推送房间事件时，只向 `MEMBER` 类型用户发送。

### 7.3 客户端发送事件

yudao WebSocket 消息格式：

```json
{
  "type": "social_room_subscribe",
  "content": "{\"roomId\":1001}"
}
```

一期客户端发送：

| type | 用途 |
|---|---|
| `social_room_subscribe` | 订阅房间事件 |
| `social_room_unsubscribe` | 取消订阅房间事件 |
| `social_ping` | 可选业务心跳，底层已支持文本 `ping` |

说明：

1. 上麦、下麦、聊天等业务动作一期优先走 HTTP，避免客户端直接绕过业务校验。
2. WebSocket 主要用于服务端推送状态变化。

### 7.4 服务端推送事件

统一事件命名建议：

| type | 说明 |
|---|---|
| `social_room_snapshot` | 房间快照 |
| `social_member_joined` | 成员进入 |
| `social_member_left` | 成员离开 |
| `social_seat_changed` | 麦位变化 |
| `social_chat_message` | 聊天消息 |
| `social_gift_event` | 最小礼物事件 |
| `social_room_notice` | 系统提示 |
| `social_room_closed` | 房间关闭 |
| `social_kick_out` | 被踢出，一期预留 |

### 7.5 快照模型

`social_room_snapshot` 至少包含：

```json
{
  "roomId": 1001,
  "roomStatus": "ONLINE",
  "onlineCount": 12,
  "members": [],
  "seats": [],
  "latestMessages": [],
  "serverTime": 1778832000000,
  "version": 1024
}
```

说明：

1. `version` 用于处理乱序和重连恢复。
2. 重连后客户端应重新订阅房间并等待快照覆盖本地状态。
3. 增量事件只做表现更新，快照是最终修正手段。

### 7.6 WebSocket Payload 结构

服务端统一推送格式沿用 yudao WebSocket 消息结构：

```json
{
  "type": "social_seat_changed",
  "content": "{\"roomId\":1001,\"version\":1025,\"seat\":{}}"
}
```

各事件 `content` 草案如下。

#### 7.6.1 `social_room_snapshot`

`content` 使用 6.4.3 的房间快照模型。

#### 7.6.2 `social_member_joined`

```json
{
  "roomId": 1001,
  "version": 1025,
  "member": {
    "userId": 10001,
    "nickname": "用户昵称",
    "avatar": "default_avatar_01",
    "avatarCode": "avatar_default",
    "role": "AUDIENCE",
    "onlineStatus": "ONLINE",
    "joinedAt": 1778831000000
  }
}
```

#### 7.6.3 `social_member_left`

```json
{
  "roomId": 1001,
  "version": 1026,
  "userId": 10001,
  "leftReason": "LEAVE",
  "leftAt": 1778831200000
}
```

`leftReason` 建议值：

| 值 | 说明 |
|---|---|
| `LEAVE` | 主动离房 |
| `DISCONNECT_TIMEOUT` | 断线超时 |
| `ROOM_CLOSED` | 房间关闭 |
| `KICK_OUT` | 被踢出，二期使用 |

#### 7.6.4 `social_seat_changed`

```json
{
  "roomId": 1001,
  "version": 1027,
  "changeType": "TAKE",
  "seat": {
    "seatNo": 1,
    "seatType": "GUEST",
    "status": "OCCUPIED",
    "userId": 10001,
    "nickname": "用户昵称",
    "muted": false,
    "locked": false,
    "updatedAt": 1778831000000
  }
}
```

`changeType` 建议值：

| 值 | 说明 |
|---|---|
| `TAKE` | 上麦 |
| `LEAVE` | 下麦 |
| `MUTE` | 闭麦 |
| `UNMUTE` | 开麦 |
| `LOCK` | 锁麦，预留 |
| `UNLOCK` | 解锁，预留 |

#### 7.6.5 `social_chat_message`

```json
{
  "roomId": 1001,
  "version": 1028,
  "message": {
    "messageId": 90001,
    "roomId": 1001,
    "senderUserId": 10001,
    "senderNickname": "用户昵称",
    "messageType": "TEXT",
    "content": "你好",
    "createdAt": 1778831000000
  }
}
```

#### 7.6.6 `social_gift_event`

```json
{
  "roomId": 1001,
  "version": 1029,
  "giftEvent": {
    "eventId": 80001,
    "roomId": 1001,
    "senderUserId": 10001,
    "senderNickname": "用户昵称",
    "receiverUserId": 10002,
    "receiverNickname": "接收用户",
    "giftCode": "test_flower",
    "giftName": "测试鲜花",
    "giftCount": 1,
    "createdAt": 1778831000000
  }
}
```

#### 7.6.7 `social_room_notice`

```json
{
  "roomId": 1001,
  "version": 1030,
  "noticeType": "SYSTEM",
  "content": "欢迎进入房间",
  "createdAt": 1778831000000
}
```

#### 7.6.8 `social_room_closed`

```json
{
  "roomId": 1001,
  "version": 1031,
  "reason": "ADMIN_CLOSE",
  "closedAt": 1778831000000
}
```

### 7.7 事件版本与重同步

1. 每个房间维护递增 `version`。
2. 快照和增量事件都携带 `version`。
3. 客户端收到低于本地版本的事件应丢弃。
4. 客户端检测到版本跳跃时，应主动重新订阅并等待 `social_room_snapshot`。
5. 服务端重连后优先发送快照，再发送后续增量事件。

### 7.8 WebSocket Listener 开发要求

`SocialRoomSubscribeListener`：

1. `getType()` 返回 `social_room_subscribe`。
2. 读取 `LoginUser`，必须为 `MEMBER`。
3. 校验房间存在且 `ONLINE`。
4. 校验用户当前已进入该房间；未进入时拒绝订阅并推送 `social_room_notice` 或直接忽略。
5. 记录 `userId -> roomId` 的订阅关系，建议复用 Redis 当前房间状态。
6. 订阅成功后立即推送 `social_room_snapshot`。

`SocialRoomUnsubscribeListener`：

1. `getType()` 返回 `social_room_unsubscribe`。
2. 只取消事件订阅，不等同于离房。
3. 主动离房必须走 HTTP `/leave`。

`SocialRoomWebSocketSender`：

1. 输入 `roomId + eventType + payload`。
2. 从 Redis 查询当前房间在线成员。
3. 使用 yudao `WebSocketMessageSender` 按 `UserTypeEnum.MEMBER + userId` 推送。
4. 推送失败只记录日志，不阻塞主业务。

### 7.9 客户端重连配合

客户端断线后：

1. 立即显示重连中。
2. 60 秒内重连成功，重新发送 `social_room_subscribe`。
3. 收到 `social_room_snapshot` 后覆盖本地房态。
4. 超过 60 秒后如服务端已自动离房，客户端应回大厅或重新执行进房。
5. 客户端不得仅凭本地状态恢复麦位，必须以后端快照为准。

---

## 8. Redis 与 MySQL 分工

### 8.1 长期主义原则

正式运营场景下，房间系统要同时满足实时性、可恢复、可审计和可扩展。因此建议：

1. MySQL 保存可追溯、可运营、可统计的数据。
2. Redis 保存高频、短期、可重建的热状态。
3. 所有关键状态变化先经过后端 service，不由客户端直接写热状态。
4. Redis 状态必须能从 MySQL 配置和用户当前行为重建。

### 8.2 MySQL

| 数据 | 是否落 MySQL | 原因 |
|---|---|---|
| 用户社交资料 | 是 | 长期资产 |
| 房间基础配置 | 是 | 后台运营配置 |
| 房间模板 | 是 | 后台运营配置 |
| 空间模板 | 是 | 后台运营配置 |
| 进出房记录 | 是 | 统计、风控、审计 |
| 聊天消息 | 建议是 | 运营追溯、举报、风控 |
| 礼物事件 | 是 | 后续支付和资产系统基础 |
| 当前在线成员 | 否 | 高频热状态 |
| 当前麦位状态 | Redis 为主，必要时记录变更日志 | 高频热状态 |

### 8.3 Redis

建议 key 设计：

| Key | 用途 |
|---|---|
| `social:room:{roomId}:online_members` | 当前在线成员集合 |
| `social:room:{roomId}:member:{userId}` | 成员房间内临时状态 |
| `social:room:{roomId}:seats` | 当前主持位与嘉宾位状态 |
| `social:room:{roomId}:chat:latest` | 最近消息缓存 |
| `social:room:{roomId}:version` | 房态版本号 |
| `social:user:{userId}:current_room` | 用户当前所在房间 |

### 8.4 Redis TTL、断线重连与房态恢复

一期默认策略：

| 场景 | 策略 |
|---|---|
| HTTP 进入房间 | 写入在线成员、成员临时状态、用户当前房间，初始化必要 TTL |
| WebSocket 断开 | 不立即离房，标记用户为短暂断线 |
| 断线 60 秒内重连 | 保留房间成员状态和麦位，重连后重新推送快照 |
| 断线超过 60 秒 | 自动离房，若在麦位则自动下麦 |
| 主动离房 | 立即清理在线成员、用户当前房间、本人麦位 |
| 后台关闭房间 | 清理房间在线成员、麦位、最近消息缓存，推送关闭事件 |
| 服务重启 | Redis 热状态可能丢失，客户端需重新进房获取快照 |

TTL 建议：

| Key | TTL |
|---|---|
| `social:room:{roomId}:online_members` | 房间在线时不过期，房间关闭时删除 |
| `social:room:{roomId}:member:{userId}` | 90 秒，心跳或重连刷新 |
| `social:room:{roomId}:seats` | 房间在线时不过期，房间关闭时删除 |
| `social:room:{roomId}:chat:latest` | 24 小时 |
| `social:user:{userId}:current_room` | 90 秒，心跳或房间操作刷新 |

说明：

1. TTL 是一期默认值，正式运营前可根据客户端心跳间隔和弱网情况调整。
2. 主动离房优先级高于 TTL，必须立即清理。
3. 自动离房必须广播 `social_member_left` 和必要的 `social_seat_changed`。

### 8.5 麦位并发控制

固定麦位点击即上必须保证原子性。

一期建议：

1. 上麦使用 Redis Lua 脚本或 Redisson 分布式锁。
2. 同一 `roomId + seatNo` 同一时刻只能有一个用户占用成功。
3. 同一用户同一房间只能占一个麦位。
4. 上麦成功后递增房间 `version`。
5. 上麦成功后广播 `social_seat_changed`。
6. 上麦失败返回 `SOCIAL_SEAT_OCCUPIED` 或 `SOCIAL_USER_ALREADY_ON_SEAT`。

默认原子流程：

```text
校验房间 ONLINE
  -> 校验用户已在房间
  -> 校验 seatNo 合法
  -> 校验主持位权限
  -> 加锁或执行 Lua
  -> 校验麦位为空
  -> 校验用户未在其他麦位
  -> 写入 Redis 麦位状态
  -> 递增 version
  -> 释放锁
  -> 广播 social_seat_changed
```

### 8.6 MySQL 核心字段矩阵

字段为一期草案，正式建表前再细化长度、索引和字典值。

| 表 | 核心字段 |
|---|---|
| `social_user_profile` | `id`、`user_id`、`nickname`、`avatar`、`avatar_code`、`gender`、`status`、`create_time`、`update_time`、`deleted`、`tenant_id` |
| `social_room` | `id`、`room_no`、`room_name`、`cover_url`、`owner_user_id`、`default_host_user_id`、`room_template_id`、`space_template_id`、`status`、`recommend_weight`、`create_time`、`update_time`、`deleted`、`tenant_id` |
| `social_room_template` | `id`、`template_name`、`host_seat_count`、`guest_seat_count`、`allow_direct_take_seat`、`default_space_template_id`、`status`、`create_time`、`update_time`、`deleted`、`tenant_id` |
| `social_space_template` | `id`、`space_name`、`resource_id`、`resource_version`、`seat_layout_json`、`camera_config_json`、`status`、`create_time`、`update_time`、`deleted`、`tenant_id` |
| `social_room_member_record` | `id`、`room_id`、`user_id`、`enter_time`、`leave_time`、`leave_reason`、`duration_seconds`、`create_time`、`update_time`、`deleted`、`tenant_id` |
| `social_chat_message` | `id`、`room_id`、`sender_user_id`、`message_type`、`content`、`audit_status`、`create_time`、`update_time`、`deleted`、`tenant_id` |
| `social_gift_event` | `id`、`room_id`、`sender_user_id`、`receiver_user_id`、`gift_code`、`gift_name`、`gift_count`、`asset_status`、`create_time`、`update_time`、`deleted`、`tenant_id` |
| `social_seat_change_record` | `id`、`room_id`、`seat_no`、`seat_type`、`user_id`、`change_type`、`before_status`、`after_status`、`create_time`、`tenant_id` |

索引建议：

1. `social_user_profile.user_id` 唯一索引。
2. `social_room.room_no` 唯一索引。
3. `social_room.status + recommend_weight` 联合索引。
4. `social_room_member_record.room_id + user_id + enter_time` 联合索引。
5. `social_chat_message.room_id + create_time` 联合索引。
6. `social_gift_event.room_id + create_time` 联合索引。
7. `social_seat_change_record.room_id + create_time` 联合索引。

### 8.7 聊天消息建议

虽然一期“不审核”，但正式运营建议聊天消息落库：

1. 支持用户举报后追溯。
2. 支持运营查看房间历史。
3. 支持后续敏感词和风控补充。
4. 支持异常争议处理。

一期可以采用“落库 + 广播”的简单路径，不做异步审核。

### 8.8 SQL 交付清单

进入开发时至少需要交付以下 SQL：

| SQL | 内容 |
|---|---|
| `social_tables.sql` | `social_*` 业务表结构 |
| `social_menu.sql` | 后台菜单、按钮权限 |
| `social_dict.sql` | 房间状态、麦位状态、麦位类型、用户房间角色、消息类型等字典 |
| `social_seed.sql` | 一期默认空间模板、房间模板、测试房间、测试礼物 |

表结构要求：

1. 所有业务主表按项目规范包含 `create_time`、`update_time`、`creator`、`updater`、`deleted`。
2. 按当前 yudao 多租户配置启用，所有 social 业务表包含 `tenant_id`。
3. 运营后台配置表必须支持逻辑删除。
4. 聊天、礼物、进出房记录表不建议物理删除。
5. 字段长度、索引、唯一约束进入 SQL 前必须二次复核。

### 8.9 字典建议

| 字典类型 | 值 |
|---|---|
| `social_room_status` | `DRAFT`、`ONLINE`、`PAUSED`、`CLOSED` |
| `social_room_member_role` | `OWNER`、`HOST`、`GUEST`、`AUDIENCE` |
| `social_seat_type` | `HOST`、`GUEST` |
| `social_seat_status` | `EMPTY`、`OCCUPIED`、`MUTED`、`LOCKED` |
| `social_seat_change_type` | `TAKE`、`LEAVE`、`MUTE`、`UNMUTE`、`LOCK`、`UNLOCK` |
| `social_chat_message_type` | `TEXT`、`SYSTEM` |
| `social_chat_audit_status` | `PASS`、`PENDING`、`REJECT` |
| `social_gift_asset_status` | `MOCK`、`PENDING`、`CONFIRMED`、`FAILED` |
| `social_leave_reason` | `LEAVE`、`DISCONNECT_TIMEOUT`、`ROOM_CLOSED`、`KICK_OUT`、`BANNED` |

说明：

1. 一期聊天不审核，`audit_status` 默认 `PASS`。
2. 一期礼物不扣资产，`asset_status` 默认 `MOCK`。
3. 字典值使用字符串更利于 Godot 客户端调试；若项目统一要求数值字典，需在客户端 DTO 层转换。

### 8.10 默认初始化数据

一期建议初始化：

1. 一个空间模板：`room_stage_01`。
2. 一个房间模板：1 个主持位 + 8 个嘉宾位，允许嘉宾位点击即上。
3. 一个上架测试房间：`星光语音房`。
4. 一个测试房主用户资料。
5. 一个测试主持用户资料，可为空。
6. 一个测试礼物：`test_flower`。

默认空间模板的 `seat_layout_json` 建议包含：

```json
[
  {"seatNo": 0, "seatType": "HOST", "anchorName": "HostSeat", "x": 0, "y": 0, "z": 0},
  {"seatNo": 1, "seatType": "GUEST", "anchorName": "GuestSeat1", "x": -2, "y": 0, "z": 1},
  {"seatNo": 2, "seatType": "GUEST", "anchorName": "GuestSeat2", "x": -1, "y": 0, "z": 1},
  {"seatNo": 3, "seatType": "GUEST", "anchorName": "GuestSeat3", "x": 0, "y": 0, "z": 1},
  {"seatNo": 4, "seatType": "GUEST", "anchorName": "GuestSeat4", "x": 1, "y": 0, "z": 1},
  {"seatNo": 5, "seatType": "GUEST", "anchorName": "GuestSeat5", "x": 2, "y": 0, "z": 1},
  {"seatNo": 6, "seatType": "GUEST", "anchorName": "GuestSeat6", "x": -1, "y": 0, "z": 2},
  {"seatNo": 7, "seatType": "GUEST", "anchorName": "GuestSeat7", "x": 0, "y": 0, "z": 2},
  {"seatNo": 8, "seatType": "GUEST", "anchorName": "GuestSeat8", "x": 1, "y": 0, "z": 2}
]
```

说明：坐标只是后端配置占位，最终以 Godot 场景实际挂点为准。

---

## 9. RTC 方案

### 9.1 一期 Mock

接口保留：

```text
GET /app-api/social/rooms/{roomId}/rtc/join-params
```

返回内容建议：

```json
{
  "vendor": "ZEGO",
  "appId": "mock-zego-app-id",
  "roomId": "social-room-1001",
  "userId": "10001",
  "userName": "用户昵称",
  "token": "mock-zego-token",
  "mock": true,
  "expireAt": 1778835600000
}
```

一期默认采用 ZEGO，同时建议把第三方 RTC 供应商配置收敛为统一环境变量口径：

```text
SOCIAL_RTC_VENDOR=ZEGO
SOCIAL_RTC_MOCK_ENABLED=true
ZEGO_APP_ID=<服务端配置>
ZEGO_SERVER_SECRET=<仅服务端保存，不下发客户端>
```

### 9.2 当前 ZEGO 接入与可替换抽象

一期继续采用 ZEGO，同时建议保留以下抽象边界：

1. 后端根据 `roomId`、`userId`、过期时间生成 ZEGO Token。
2. 后端业务层只依赖统一 `SocialRtcProvider` 接口，当前由 ZEGO Provider 实现。
3. 客户端业务层只依赖统一 `RtcBridge` 接口，当前由 ZEGO Bridge 实现。
4. 通用入房参数保持 `vendor/appId/roomId/userId/userName/token/mock/expireAt` 这组稳定字段。
5. 一期只抽象“入房、离房、麦克风开关、扬声器控制”四类最小能力，不统一高级音效、房间属性、云录制等差异化能力。
6. 业务麦位成功后再获取入房参数。
7. 业务下麦不等于 RTC 退房；一期建议用户进房即可 RTC 入房，只有上麦时打开麦克风。
8. 客户端只消费参数，不保存厂商服务端密钥。

### 9.3 传统语音房建议

正式语音房更常见的做法：

1. 用户进入房间后加入 RTC 房间。
2. 未上麦用户只听，不推流。
3. 上麦成功后打开麦克风并开始推流。
4. 下麦后关闭麦克风或停止推流，但仍留在 RTC 房间继续听。
5. 业务麦位状态由 Java 后端控制，ZEGO 回调只用于媒体状态提示和异常处理。

---

## 10. 最小礼物事件

用户要求在“不做、只预留、做最小礼物事件广播”三者中选择。建议一期采用：**做最小礼物事件广播。**

原因：

1. 产品核心强调“礼物是情绪表达”和“公开反馈”。
2. 不接支付、不扣资产，成本可控。
3. 可以提前验证房间内公开反馈、飘屏和关系舞台效果。
4. 后续接入真实礼物资产时，WebSocket 表现链路可复用。

一期边界：

1. 不做充值。
2. 不做背包。
3. 不做资产扣减。
4. 不做真实礼物价格。
5. 只允许固定测试礼物。
6. 记录 `social_gift_event`，广播 `social_gift_event`。

---

## 11. 后台配置方案

### 11.1 一期后台页面

同步开发：

1. 房间模板管理。
2. 空间配置管理。
3. 房间实例管理。

### 11.2 房间模板

字段方向：

| 字段 | 说明 |
|---|---|
| 模板名称 | 后台识别 |
| 主持位数量 | 一期固定 1 |
| 嘉宾位数量 | 一期固定 8 |
| 是否允许点击即上 | 一期默认是 |
| 默认空间模板 | 关联空间配置 |
| 状态 | 启用/禁用 |

### 11.3 空间配置

字段方向：

| 字段 | 说明 |
|---|---|
| 空间名称 | 后台识别 |
| Godot 场景资源 ID | 客户端加载用 |
| 资源版本 | 客户端缓存与更新用 |
| 座位点配置 JSON | 主持位、嘉宾位在 3D 场景中的挂点 |
| 默认镜头配置 JSON | 客户端镜头初始参数 |
| 状态 | 启用/禁用 |

### 11.4 房间实例

字段方向：

| 字段 | 说明 |
|---|---|
| 房间名称 | App 展示 |
| 房间封面 | App 展示 |
| 房主用户 ID | 房间归属 |
| 默认主持用户 ID | 可为空 |
| 房间模板 ID | 关联模板 |
| 空间模板 ID | 关联空间 |
| 状态 | 草稿/上架/暂停/关闭 |
| 推荐权重 | 房间列表排序 |

### 11.5 后台菜单与权限标识

一期后台菜单建议：

| 菜单 | 路由建议 | 权限标识建议 |
|---|---|---|
| 房间实例管理 | `/social/room` | `social:room:*` |
| 房间模板管理 | `/social/room-template` | `social:room-template:*` |
| 空间配置管理 | `/social/space-template` | `social:space-template:*` |

按钮权限建议：

| 操作 | 权限标识 |
|---|---|
| 房间查询 | `social:room:query` |
| 房间创建 | `social:room:create` |
| 房间更新 | `social:room:update` |
| 房间删除 | `social:room:delete` |
| 房间上下架 | `social:room:update-status` |
| 设置房主 | `social:room:set-owner` |
| 设置主持 | `social:room:set-host` |
| 房间模板查询 | `social:room-template:query` |
| 房间模板创建 | `social:room-template:create` |
| 房间模板更新 | `social:room-template:update` |
| 房间模板删除 | `social:room-template:delete` |
| 空间模板查询 | `social:space-template:query` |
| 空间模板创建 | `social:space-template:create` |
| 空间模板更新 | `social:space-template:update` |
| 空间模板删除 | `social:space-template:delete` |

说明：

1. 权限标识在正式开发时需写入 yudao 菜单权限 SQL。
2. 超级管理员默认拥有全部权限。
3. 普通运营角色需按菜单和按钮显式授权。
4. 后台接口必须叠加 `@PreAuthorize` 或项目现有权限注解风格，不只依赖前端按钮隐藏。

---

## 12. 实施顺序

### 12.1 后端第一步

1. 新建 `yudao-module-social`。
2. 纳入 Maven。
3. 建立 `controller.app`、`controller.admin`、`service`、`dal` 基础包。
4. 建立枚举：房间状态、麦位状态、麦位类型、房间成员状态。

### 12.2 用户与认证

1. 实现移动端 Mock 登录。
2. 生成 `UserTypeEnum.MEMBER` Token。
3. 建立 `social_user_profile`。
4. 提供当前用户资料接口。

### 12.3 后台配置

1. 实现空间模板管理。
2. 实现房间模板管理。
3. 实现房间实例管理。
4. 支持房间上架、暂停、关闭。

### 12.4 房间闭环

1. 房间列表。
2. 进入房间。
3. 退出房间。
4. Redis 在线成员。
5. 房间快照。

### 12.5 麦位闭环

1. 初始化 1 个主持位和 8 个嘉宾位。
2. 点击即上。
3. 自己下麦。
4. 自己开麦/闭麦。
5. 离房自动下麦。
6. 广播 `social_seat_changed`。

### 12.6 聊天与礼物

1. 文本聊天落库。
2. 广播聊天消息。
3. 最小礼物事件落库。
4. 广播礼物事件。

### 12.7 RTC Mock

1. 提供 RTC 入房参数 Mock 接口。
2. 参数结构保持可替换其他 RTC 厂商，但一期当前实现按 ZEGO 口径落地。
3. 客户端先完成桥接 Mock 流程。

### 12.8 开发任务拆解

| 阶段 | 任务 | 产物 |
|---|---|---|
| 1 | 新建 `yudao-module-social` 并纳入 Maven | 模块可编译 |
| 2 | 定义枚举、DO、Mapper、Convert、VO | 基础类型和数据访问层 |
| 3 | 编写表结构 SQL、字典 SQL、菜单 SQL、初始化 SQL | 可初始化数据库 |
| 4 | 实现 Mock 登录与资料接口 | 移动端可拿 MEMBER Token |
| 5 | 实现后台空间模板、房间模板、房间实例 CRUD | 后台可配置测试房间 |
| 6 | 实现房间列表、详情、进房、离房 | 移动端可进入房间 |
| 7 | 实现 Redis 房态、快照、WebSocket 订阅 | 移动端可收到快照 |
| 8 | 实现麦位原子操作 | 多人抢麦结果正确 |
| 9 | 实现聊天和最小礼物事件 | 房间公开反馈可用 |
| 10 | 实现 RTC Mock 参数 | 客户端可接入 RTC Mock |
| 11 | 联调 Godot 客户端 | 完成一期闭环 |

### 12.9 推荐提交顺序

1. `social` 模块骨架和 Maven 配置。
2. SQL 与 DO/Mapper。
3. 后台配置接口。
4. 移动端 Mock 登录和资料接口。
5. 房间列表、进房、离房。
6. Redis 房态与 WebSocket 订阅。
7. 麦位、聊天、礼物、RTC Mock。
8. 文档与联调用例补充。

---

## 13. 验收标准

### 13.1 后端验收

1. 管理后台可配置空间模板、房间模板、房间实例。
2. 移动端可获取 MEMBER Token。
3. 移动端可拉取房间列表。
4. 移动端可进入上架房间并获得房间快照。
5. 移动端可上 8 个嘉宾位之一。
6. 移动端可下麦。
7. 移动端可发送聊天消息并收到广播。
8. 移动端可发送最小礼物事件并收到广播。
9. 移动端可获取 RTC Mock 参数。
10. 用户离房后 Redis 在线状态与麦位状态被清理。

### 13.2 联调验收

1. 两个移动端用户进入同一房间，双方看到成员变化。
2. 用户 A 上麦，用户 B 收到麦位变化。
3. 用户 A 发送聊天，用户 B 收到聊天消息。
4. 用户 A 发送测试礼物，用户 B 收到礼物事件。
5. 用户断线重连后重新订阅房间，收到快照修正。
6. 后台关闭房间后，房间内用户收到 `social_room_closed`。

---

## 14. 开发指导补充

本章用于把方案转换为可执行开发任务。正式开发时，后端、客户端和测试人员应按本章对齐交付物、用例和验收口径。

### 14.1 接口用例与联调脚本

后端开发时建议同步交付 HTTP 调试文件，放在 `docs/http/social-api.http` 或项目约定目录中。

至少覆盖：

| 用例 | 接口 |
|---|---|
| Mock 登录 | `POST /app-api/social/auth/mock-login` |
| 查询当前资料 | `GET /app-api/social/profile/get` |
| 修改当前资料 | `PUT /app-api/social/profile/update` |
| 房间列表 | `GET /app-api/social/rooms` |
| 房间详情 | `GET /app-api/social/rooms/{roomId}` |
| 进入房间 | `POST /app-api/social/rooms/{roomId}/enter` |
| 订阅 WebSocket | `/infra/ws?token={accessToken}` + `social_room_subscribe` |
| 上麦 | `POST /app-api/social/rooms/{roomId}/seats/{seatNo}/take` |
| 自己下麦 | `POST /app-api/social/rooms/{roomId}/seats/mine/leave` |
| 自己闭麦/开麦 | `POST /app-api/social/rooms/{roomId}/seats/mine/mute` |
| 发送聊天 | `POST /app-api/social/rooms/{roomId}/chat/messages` |
| 发送测试礼物 | `POST /app-api/social/rooms/{roomId}/gift-events` |
| 获取 RTC Mock 参数 | `GET /app-api/social/rooms/{roomId}/rtc/join-params` |
| 主动离房 | `POST /app-api/social/rooms/{roomId}/leave` |
| 后台关闭房间 | `PUT /admin-api/social/rooms/update-status` |

联调脚本要求：

1. 每个请求带明确的成功样例。
2. 每类核心错误至少保留一个样例。
3. `accessToken`、`roomId`、`seatNo` 使用变量，便于多用户复用。
4. WebSocket 事件样例与本文 `7.6 WebSocket Payload 结构` 保持一致。

### 14.2 测试矩阵

后端一期至少按以下矩阵自测。

| 类型 | 必测场景 | 验收点 |
|---|---|---|
| 单元测试 | 房间状态判断 | 非 `ONLINE` 房间不可进入 |
| 单元测试 | 麦位编号校验 | `seatNo=0` 是主持位，`1..8` 是嘉宾位，其他拒绝 |
| 单元测试 | 主持位权限 | 普通用户不能占主持位 |
| 单元测试 | 同用户重复上麦 | 返回 `SOCIAL_USER_ALREADY_ON_SEAT` |
| 单元测试 | 聊天长度限制 | 超过上限拒绝 |
| 集成测试 | Mock 登录 | 生成 `MEMBER` Token，不能生成 `ADMIN` Token |
| 集成测试 | 进房/离房 | MySQL 记录、Redis 在线状态、当前房间状态一致 |
| 集成测试 | 并发抢麦 | 同一麦位只有一个用户成功 |
| 集成测试 | 聊天广播 | 消息落库且推送 `social_chat_message` |
| 集成测试 | 礼物广播 | 事件落库且推送 `social_gift_event` |
| 集成测试 | 房间关闭 | 清理 Redis 房态并推送 `social_room_closed` |
| 手工联调 | 双端同房 | 成员、麦位、聊天、礼物事件可互相看到 |
| 手工联调 | 断线重连 | 60 秒内重连收到快照并修正状态 |

### 14.3 安全、频控与风控底线

一期即使是 Mock 和演示版本，也应保留正式运营的基本底线：

1. `/app-api/social/**` 只接受 `UserTypeEnum.MEMBER`。
2. `/admin-api/social/**` 只接受 `UserTypeEnum.ADMIN`，并叠加后台权限标识。
3. WebSocket `social_*` 监听器必须再次校验 `LoginUser.userType == MEMBER`。
4. 聊天内容默认限制 1 到 500 字。
5. 聊天发送频率建议限制为同用户同房间每 1 秒最多 1 条。
6. 礼物事件建议限制为同用户同房间每 1 秒最多 3 次。
7. 上麦、下麦、闭麦建议限制为同用户每 1 秒最多 2 次，避免重复点击造成广播风暴。
8. 所有移动端写接口必须校验用户已进入房间，不能只校验登录态。
9. 不允许客户端传入 `senderUserId` 作为最终身份，发送人必须以后端登录态为准。
10. 后台关闭房间、修改房间状态必须写操作日志。

频控一期可优先用 Redis 计数器实现；若项目已有限流组件，可复用现有组件。

### 14.4 日志与观测

一期建议记录以下关键日志，便于联调和定位问题：

| 场景 | 日志字段 |
|---|---|
| Mock 登录 | `deviceId`、`userId`、`clientId`、`userType` |
| 进入房间 | `roomId`、`userId`、`recordId`、`onlineCount` |
| 离开房间 | `roomId`、`userId`、`leaveReason`、`durationSeconds` |
| 上麦失败 | `roomId`、`userId`、`seatNo`、`errorCode` |
| 麦位变化 | `roomId`、`seatNo`、`userId`、`changeType`、`version` |
| 聊天发送 | `roomId`、`senderUserId`、`messageId`、`contentLength` |
| 礼物事件 | `roomId`、`senderUserId`、`receiverUserId`、`giftCode` |
| WebSocket 订阅 | `roomId`、`userId`、`sessionId` |
| WebSocket 推送失败 | `roomId`、`eventType`、`targetUserId`、`exception` |

日志要求：

1. 不记录 accessToken 明文。
2. 不记录用户隐私字段或过长聊天全文；调试期最多记录长度和摘要。
3. WebSocket 推送失败不阻塞主业务，但必须可追踪。
4. 后续可扩展房间在线人数、消息发送量、推送失败量、抢麦失败量等指标。

### 14.5 Controller 与 Service 验收清单

每个 App Controller 完成时至少检查：

1. URL 前缀是 `/app-api/social`。
2. 参数使用 Validation 注解校验。
3. 登录用户从上下文获取，不从请求体信任用户 ID。
4. 返回值使用 `CommonResult<T>`。
5. 错误码使用 social 模块错误码，不抛裸异常给客户端。

每个 Admin Controller 完成时至少检查：

1. URL 前缀是 `/admin-api/social`。
2. 写操作具备后台权限注解。
3. 创建、更新、删除、上下架行为写操作日志。
4. 分页接口不返回 Redis 内部结构。

每个 Service 完成时至少检查：

1. 事务边界清晰。
2. Redis key 统一由 RedisDAO 维护。
3. MySQL 提交成功后再推送 WebSocket。
4. 并发写麦位使用锁或 Lua 保证原子性。
5. 对客户端重复请求具备幂等或明确错误。

### 14.6 前后端联调顺序

推荐按以下顺序联调，避免后端和 Godot 同时阻塞：

1. 后端先交付 Mock 登录、房间列表、房间详情。
2. 客户端完成登录页、大厅页、房间页 Mock 到真实接口切换。
3. 后端交付进房、离房、房间快照。
4. 客户端接入房间初始状态和 3D 座位挂点渲染。
5. 后端交付 WebSocket 订阅和 `social_room_snapshot`。
6. 客户端完成 WebSocket 连接、订阅、重连和快照覆盖。
7. 后端交付麦位操作。
8. 客户端完成点击上麦、下麦、闭麦和麦位表现刷新。
9. 后端交付聊天和最小礼物事件。
10. 客户端完成聊天面板和礼物公开反馈表现。
11. 后端交付 RTC Mock 参数。
12. 客户端完成 `RtcBridge` Mock 调用，后续替换为真实 ZEGO SDK 接入；若切厂商，只替换 Bridge/Provider 实现。

### 14.7 开发就绪定义

进入代码开发前，应满足以下条件：

1. 本文 `social_*` 事件命名不再变更。
2. 一期 HTTP 接口路径不再变更。
3. 麦位数量固定为 1 个主持位 + 8 个嘉宾位。
4. Mock 登录采用 `MEMBER` 用户类型。
5. 后台运营用户和移动端用户不混用。
6. 一期房间模板、空间模板、房间实例后台同步开发。
7. 一期聊天不审核，但消息落库并保留 `audit_status`。
8. 一期礼物只做最小事件广播。
9. RTC 参数一期 Mock，接口形态按第三方 RTC 可替换设计，当前实现为 ZEGO。
10. SQL、字典、菜单、初始化数据作为后端一期必交付物。
11. 客户端以房间快照作为重同步真相，不依赖本地状态自愈。

---

## 15. 关键风险

| 风险 | 说明 | 处理 |
|---|---|---|
| mini 仓缺完整会员模块 | 当前 Member 能力不完整 | 一期在 social 模块实现 Mock 登录与资料扩展 |
| WebSocket 默认路径是 `/infra/ws` | 命名偏基础设施，不是业务路径 | 一期沿用，避免改框架；业务通过 type 区分 |
| Redis 热状态丢失 | 重启后在线状态会丢 | 房间快照可重建，用户重新进房刷新 |
| 不审核聊天 | 正式运营有风险 | 一期不审核，但消息落库并预留审核状态 |
| 礼物只做事件 | 不具备商业闭环 | 明确为一期情绪反馈验证，不接支付资产 |
| RTC Mock | 无真实语音 | 先固定接口，后续接入真实 ZEGO；如需换厂商，仅替换 RTC Provider/Bridge |

---

## 16. 本次确认记录

已确认：

1. 麦位采用固定 8 个嘉宾位置 + 1 个主持位。
2. 嘉宾位点击即上。
3. 聊天一期不审核。
4. ZEGO 参数一期先 Mock，并保留第三方 RTC 抽象边界。
5. 一期同步做房间模板/空间配置后台。
6. 本次只写方案文档，不写代码和 SQL。

本文建议并采纳：

1. 后台运营与移动端用户必须隔离。
2. 移动端用户走 `UserTypeEnum.MEMBER`。
3. 房主和主持分离建模。
4. WebSocket 采用登录后全局连接、进房后订阅房间事件。
5. MySQL 保存长期配置和可追溯数据，Redis 保存房间热状态。
6. 礼物一期做最小礼物事件广播。

## 17. 开发前复核结论

以下事项已在进入开发前确认，后续编码、SQL、客户端联调均按本节作为最终口径执行。

| 序号 | 复核项 | 确认结论 |
|---|---|---|
| 1 | WebSocket 事件命名 | 采用当前文档的 `social_*` 事件命名作为唯一口径 |
| 2 | API 加密策略 | `/app-api/social/**` 配置 API 加密豁免，Godot 一期不实现接口加解密 |
| 3 | Mock 登录 refresh token | Mock 登录支持 refresh token |
| 4 | OAuth2 `clientId` | 使用 `social-godot-app`，并写入初始化数据 |
| 5 | Redis 断线与 TTL | Redis 断线保留 60 秒、TTL 90 秒满足一期 Godot 移动端弱网表现 |
| 6 | 单用户跨房间策略 | 同一用户只允许在一个房间，不做跨房间自动进入并保留原房间状态 |
| 7 | 主持位权限 | 主持位只允许房主或后台指定主持上麦 |
| 8 | 聊天长度与频控 | 一期需要最小长度、最大长度和频控；默认聊天内容限制 1 到 500 字，同用户同房间每 1 秒最多 1 条 |
| 9 | 测试礼物来源 | 一期测试礼物 `giftCode` 使用服务端常量 |
| 10 | 多租户 | 按当前 yudao 多租户配置启用；所有 social 业务表按项目规范包含 `tenant_id` |
| 11 | Maven 模块结构 | `yudao-module-social` 参考现有 mini 模块结构，采用单模块 `jar`，暂不拆 `api/biz` |
| 12 | SQL 交付物 | 后台菜单 SQL、字典 SQL、初始化房间模板 SQL 均作为一期开发计划的独立交付物 |

开发执行约束：

1. 若后续需要修改本节任一结论，必须同步更新 HTTP 契约、WebSocket 契约、SQL 设计和客户端一期开发方案。
2. 若实际 yudao 多租户开关与本节冲突，以当前部署配置为准，并在 SQL 与 DO 字段中保留 `tenant_id` 扩展能力。
3. 若 Mock 登录 refresh token 受当前 OAuth2 实现限制，应先补齐服务端能力，不允许客户端自行延长 access token 有效期。
