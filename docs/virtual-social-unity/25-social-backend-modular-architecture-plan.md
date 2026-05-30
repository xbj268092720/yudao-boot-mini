# 25 社交后端模块化架构现状

文档版本：`v0.3`
确认时间：`2026-05-29 19:00`
适用项目：`yudao-boot-mini + 虚拟社交业务`
目标约束：

- 尽量不动开源脚手架 `yudao-boot-mini` 原有模块
- 你的业务代码不要继续全部压在 `yudao-module-social`
- 结构上体现高内聚、低耦合、便于后续升级脚手架
- 方案需要符合 Java 领域内成熟、稳妥、长期可维护的实践

---

## 0. 当前落地状态

当前代码已经完成第一轮模块化拆分，并可通过：

```bash
mvn -pl yudao-server -am -DskipTests compile
```

已落地模块：

- `yudao-module-social-support`
- `yudao-module-social-client`
- `yudao-module-social-user`
- `yudao-module-social-room`
- `yudao-module-social-interaction`
- `yudao-module-social-trade`
- `yudao-module-social-ops`

当前原则：

- `yudao-module-social` 继续保留为遗留过渡壳与共享存量 DO / Mapper / VO 容器
- `yudao-module-social-support` 承载跨领域共享的轻量支撑能力
- 新增业务代码优先进入对应领域模块，不再回填到 `yudao-module-social`
- 客户端入口、房间、互动、交易、运营、用户域已经有清晰的 Maven 模块边界

当前 `legacy social` 已不再承载核心业务 controller / service。

---

## 1. 核心判断

当前把所有业务能力都放在 `yudao-module-social` 中，短期能跑，长期不合适。

问题不在于这个模块名是否叫 `social`，而在于它同时承载了太多不同变化频率和不同职责的能力：

- 客户端接入
- 认证登录
- 房间
- 座位 / 麦位
- 聊天
- RTC
- 礼物
- 钱包 / 订单
- 关系链
- 资料
- 风控 / 审核
- 运营后台

这会导致：

1. 一个模块内耦合面过宽，改房间功能容易牵动聊天、支付、资料等代码。
2. Controller、Service、Mapper 虽然分层了，但业务边界不清晰，仍然是“按技术层分包”而不是“按业务模块聚合”。
3. 面向 Unity 的客户端接口会持续膨胀，最终把整个 `social` 变成一个超级 BFF + 超级领域模块。

所以建议采用：

`模块化单体（Modular Monolith） + 按领域分模块 + 模块内按职责分层 + 面向客户端单独接入层`

这是当前阶段对你最稳的解法。

---

## 2. 推荐的总体思想

### 2.1 不拆开源骨架，拆你自己的业务模块

保留以下模块不动：

- `yudao-framework`
- `yudao-module-system`
- `yudao-module-infra`
- `yudao-server`

新增并逐步迁移你自己的业务模块，不再继续扩大 `yudao-module-social`。

### 2.2 采用“模块化单体”而不是微服务

当前阶段不要上微服务。

原因：

- 业务规模还没到必须拆服务的程度
- 你现在更需要控制研发成本，而不是引入分布式复杂度
- Unity 客户端一期最需要的是稳定接口，不是服务治理体系

最适合的是：

- 一个 Spring Boot 进程
- 多个 Maven 业务模块
- 模块之间通过 Java 接口协作
- 数据库仍可共享，但按业务域分表

### 2.3 采用“按业务模块分包”而不是只按 controller/service/mapper 分包

这是最关键的调整。

不要继续主要按这种方式组织：

```text
controller
service
dal
```

建议以业务模块为一级目录，每个模块内部再做分层：

```text
room
chat
auth
profile
wallet
gift
rtc
client
ops
```

这才是真正体现高内聚、低耦合的结构。

### 2.4 引入“客户端接入层”作为 Anti-Corruption Layer

Unity / Android / iOS 的接口不要直接到处调用各领域 Controller。

建议新增一个独立的客户端接入模块：

- 统一承接 `/app-api/client/*`
- 统一做客户端协议装配
- 统一聚合 room/chat/profile/rtc/wallet 等领域服务
- 统一稳定返回结构

它本质上是：

`Client BFF / Application Facade / Anti-Corruption Layer`

这层非常适合 Unity 项目。

---

## 3. 推荐的 Maven 模块拆分

### 3.1 推荐拆分结果

当前已从单一 `yudao-module-social` 演进为以下业务模块：

```text
yudao-module-social-client
yudao-module-social-user
yudao-module-social-room
yudao-module-social-interaction
yudao-module-social-trade
yudao-module-social-ops
```

### 3.2 各模块职责

#### `yudao-module-social-client`

职责：

- Unity / Android / iOS 客户端入口
- `/app-api/client/*` 接口
- 兼容旧 app 路由的客户端接入 controller
- 客户端专用 Req / Resp / Assembler
- 客户端快照聚合
- 客户端版本、特性开关、引导页、启动页信息

这是 Unity 项目中最关键的新模块，当前已经作为客户端/BFF 接入层落地。

#### `yudao-module-social-user`

职责：

- 用户资料
- 社交关系
- 设备绑定
- 登录态下的社交身份信息
- 资料查询与修改

当前已落地：

- `SocialAuthService`
- `SocialAuthLoginCommand`
- `SocialAuthLoginResult`
- `SocialProfileService`
- `SocialRelationshipService`
- `SocialUserAssetService`
- 用户资料 / 关系 / 资产相关 controller

#### `yudao-module-social-room`

职责：

- 房间
- 房间成员
- 座位 / 麦位
- 房间事件
- 房间模板 / 空间模板
- 房间状态快照的领域基础数据

当前已落地：

- `SocialRoomEventService`
- `SocialRoomService`
- `SocialSeatService`
- `SocialRoomOperationLogService`
- `SocialAdminConfigService`
- `SocialRoomSubscribeListener`
- 房间 / 房间模板 / 空间模板 / 座位相关 controller

#### `yudao-module-social-interaction`

职责：

- 聊天
- 聊天审核
- 轻互动能力

当前已落地：

- `SocialChatService`
- `SocialChatAuditService`
- 聊天相关 controller

说明：

- 礼物已归到 `social-trade`
- 活动奖励已归到 `social-ops`
- RTC 当前仍以 `social-client` 接入编排为主，未来如果链路加重，可独立 `social-rtc`

#### `yudao-module-social-trade`

职责：

- 钱包
- 余额
- 支付单
- 商城商品
- 商城订单
- 打赏和礼物的计费链路

当前已落地：

- `SocialGiftService`
- `SocialGiftCatalogService`
- `SocialMallOrderService`
- `SocialWalletService`
- `SocialMallProductService`
- 礼物 / 钱包 / 商城相关 controller

#### `yudao-module-social-ops`

职责：

- 风控
- 举报
- 后台运营动作
- 封禁、审计、限流

当前已落地：

- `SocialActivityService`
- `SocialRiskControlService`
- `SocialReportService`
- `SocialPaymentMockService`
- 运营 / 活动 / 支付 mock / 风控相关 controller

#### `yudao-module-social-support`

职责：

- 跨领域共享的特性开关
- 轻量级内存限流
- 不依赖具体业务域的通用支撑能力

当前已落地：

- `SocialFeatureToggleService`
- `SocialRateLimitService`

### 3.3 为什么不建议拆得更细

当前阶段不建议一开始就拆成十几个 Maven 模块。

原因：

- Spring Boot 2.7 + JDK8 下，过细模块化会增加装配和维护成本
- 团队人不多时，过细拆分会让迁移成本高于收益
- 你现在要的是“边界清晰 + 可持续演进”，不是“模块数量越多越高级”

所以 5 到 7 个业务模块是比较稳妥的上限。

---

## 4. 每个业务模块内部的推荐包结构

建议每个业务模块内部统一采用以下结构：

```text
cn.iocoder.yudao.module.social.room
  ├─ controller
  │  ├─ admin
  │  ├─ app
  │  └─ internal
  ├─ application
  │  ├─ service
  │  ├─ command
  │  ├─ query
  │  └─ assembler
  ├─ domain
  │  ├─ model
  │  ├─ service
  │  ├─ repository
  │  └─ event
  ├─ infrastructure
  │  ├─ persistence
  │  │  ├─ dataobject
  │  │  ├─ mapper
  │  │  └─ repository
  │  ├─ rpc
  │  └─ config
  └─ api
     ├─ dto
     └─ facade
```

### 4.1 为什么这是更稳的 Java 思路

这是对以下思想的折中融合：

- DDD 的分层思想
- Hexagonal / Clean Architecture 的边界意识
- Spring 项目常见的 Application / Domain / Infrastructure 分层
- Java 企业项目里稳定的“模块内再分层”实践

它的好处是：

1. 比纯 DDD 更容易落地
2. 比只按 Controller/Service/Mapper 分层更能表达业务边界
3. 比微服务轻
4. 比“大包炖”更容易维护

### 4.2 现实中你可以简化成这个版本

如果一开始不想太重，可以先落这个简化版：

```text
room
  ├─ controller
  ├─ application
  ├─ domain
  └─ infrastructure
```

这是最推荐的第一阶段形态。

---

## 5. Unity 项目下最关键的客户端接入层设计

### 5.1 单独建立 `social-client` 模块

建议客户端统一入口放在：

```text
yudao-module-social-client
  └─ cn.iocoder.yudao.module.social.client
```

内部建议：

```text
client
  ├─ controller
  ├─ application
  │  ├─ bootstrap
  │  ├─ auth
  │  ├─ room
  │  ├─ rtc
  │  └─ home
  ├─ vo
  ├─ assembler
  └─ facade
```

### 5.2 这层负责什么

- `GET /app-api/client/bootstrap/ping`
- `POST /app-api/client/auth/exchange`
- `GET /app-api/client/home/snapshot`
- `POST /app-api/client/room/{roomId}/enter`
- `GET /app-api/client/rtc/join-params`
- 未来的 upload credential / pay order / im token / rtc token

### 5.3 这层不负责什么

- 不负责房间领域规则
- 不负责真实支付结算
- 不负责用户资料持久化规则
- 不直接写 Mapper

它只是聚合、装配、适配客户端协议。

### 5.4 为什么这层对 Unity 尤其重要

Unity 客户端天然更依赖“快照式接口”和“聚合式响应”。

如果没有这层：

- 房间接口会越写越像前端临时拼装器
- 不同客户端协议会反向污染领域层
- Controller 里会持续出现大量 `Map<String, Object>`

这正是当前要避免的方向。

---

## 6. 当前代码到新结构的迁移映射

### 6.1 当前 `yudao-module-social` 建议保留为过渡壳

短期内仍不建议立刻删除 `yudao-module-social`。

建议做法：

- 第一阶段：保留它，逐步把代码迁出
- 第二阶段：让它只保留共享遗留实现、极少数兼容类与公共存量 DO/Mapper
- 第三阶段：按 facade 化程度决定是否继续缩减或重命名

### 6.2 迁移建议表

| 当前能力 | 建议迁入模块 | 原因 |
| --- | --- | --- |
| `AppSocialAuthController`, `AppSocialRoomController`, `AppSocialRtcController` | 已迁入 `social-client` | 客户端/BFF 接入层 |
| `SocialProfileService`, `SocialRelationshipService`, `SocialUserAssetService` | 已迁入 `social-user` | 用户域 |
| `SocialRoomEventService`, `SocialRoomOperationLogService`, `SocialAdminConfigService` | 已迁入 `social-room` | 房间域支撑 |
| `SocialChatService`, `SocialChatAuditService` | 已迁入 `social-interaction` | 互动域 |
| `SocialGiftService`, `SocialMallOrderService` | 已迁入 `social-trade` | 交易域 |
| `SocialActivityService`, `SocialPaymentMockService`, `SocialRiskControlService`, `SocialReportService` | 已迁入 `social-ops` | 运营治理域 |
| `SocialRoomService`, `SocialSeatService`, `SocialWalletService`, `SocialMallProductService`, `SocialGiftCatalogService`, `SocialRoomSubscribeListener` | 已迁入对应领域模块 | 第二轮服务归位已完成 |
| `SocialAuthService` | 已迁入 `social-user` | 已去掉对 controller VO 的直接依赖 |
| `SocialFeatureToggleService`, `SocialRateLimitService` | 已迁入 `social-support` | 跨领域共享支撑能力 |

---

## 7. 几条必须执行的稳定性原则

### 7.1 服务层不得依赖 Controller VO

`SocialAuthService` 原先直接依赖 `controller.app.vo`，这一点已经完成清理。

正确方向：

- Controller 使用 `ReqVO / RespVO`
- Application 层使用 `Command / Query / DTO`
- Domain 层只处理领域对象和明确参数

### 7.2 客户端返回结构禁止长期使用 `Map<String, Object>`

短期可用，长期必须替换为显式类型。

例如：

- `ClientBootstrapPingRespVO`
- `ClientAuthExchangeRespVO`
- `ClientRoomSnapshotRespVO`
- `ClientRtcJoinParamsRespVO`
- `ClientHomeSnapshotRespVO`

### 7.3 模块间调用优先通过 `api` 或 `application facade`

不要直接跨模块互调 Mapper。

推荐：

- `room` 暴露 `RoomQueryFacade`
- `user` 暴露 `UserProfileFacade`
- `trade` 暴露 `WalletFacade`

这样模块边界会更稳。

### 7.4 优先使用“模块内聚合”，避免全局工具类化

不要把所有通用逻辑都放进 `common util`。

经验上最稳的是：

- 真正通用的放 `common`
- 领域专属的留在本领域

### 7.5 模块内可以使用 package-private 收紧可见性

这是很典型也很稳的 Java 技巧。

建议：

- 只暴露必要的 `public facade`
- 其余实现类尽量收窄可见性

这样能自然减少跨模块乱用实现类。

---

## 8. 推荐的实施顺序

### 第一阶段：先立边界，不大搬家

目标：

- 先把客户端接入层从 `social` 大杂烩里抽出来
- 先把 Unity 一期接口稳定下来

动作：

1. 新增 `yudao-module-social-client`
2. 新增 `/app-api/client/*` 入口
3. 迁出客户端聚合 controller
4. 建立领域模块基础依赖关系

### 第二阶段：拆核心领域模块

优先顺序建议：

1. `social-user`
2. `social-room`
3. `social-interaction`
4. `social-trade`
5. `social-ops`

原因：

- 这一步已经完成第一轮落地
- 当前重点不再是“新增模块”，而是继续把 legacy 中剩余核心服务收口

### 第三阶段：模块间 API 收口

动作：

- 逐步定义各模块 facade
- 清理直接跨模块 Mapper 访问
- 清理 service 对 controller.vo 的依赖
- 用显式 DTO / facade 替代跨模块直接引用实现类返回类型

### 第四阶段：遗留兼容层清理

动作：

- 下线旧 `/social/*` 中仅用于过渡的客户端接口
- 继续缩减 `yudao-module-social`
- 视后续演进决定是否再抽出更纯粹的 `social-common`

---

## 9. 最终推荐结构示意

```text
yudao
├─ yudao-framework
├─ yudao-module-system
├─ yudao-module-infra
├─ yudao-module-social-support
├─ yudao-module-social-client
├─ yudao-module-social-user
├─ yudao-module-social-room
├─ yudao-module-social-interaction
├─ yudao-module-social-trade
├─ yudao-module-social-ops
└─ yudao-server
```

其中客户端调用链建议统一为：

```text
Unity / Android / iOS
        ↓
social-client.controller
        ↓
social-client.application
        ↓
user / room / interaction / trade / ops facade
        ↓
各模块内部 domain / infrastructure
```

---

## 10. 最终结论

结合你当前项目约束，最合适的架构方向不是：

- 继续把所有业务压在一个 `social` 模块里
- 也不是直接上微服务
- 更不是改动 yudao 开源骨架层

当前已经验证可行、且编译通过的方案是：

`保留脚手架不动 + 采用模块化单体 + 你的业务按领域拆 Maven 模块 + 每个模块内部按 application/domain/infrastructure 分层 + 单独建立 social-client 作为 Unity 客户端接入层`

这版方案兼顾了：

- 高内聚低耦合
- Java 领域内成熟稳定
- 后续便于升级 yudao
- 适合 Unity 这种强客户端聚合接口形态
- 控制整体研发和维护成本
