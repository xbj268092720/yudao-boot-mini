---
owner: ""
status: "Draft"
phase: "phase-01"
version: "v1.0"
last_updated: "2026-05-15"
links:
  - "架构基线: ../../../common/architecture/overview.md"
  - "产品方向总结: ../../../产品方向总结.md"
  - "产品核心分析: ../../../产品核心分析.MD"
---

# SPEC：App（Godot）一期开发方案

原文标题：3D 虚拟社交客户端一期开发方案

---

## 1. 目标与范围

### 1.1 一期目标

客户端一期目标是打通可运行的最小闭环：

**登录 -> 房间列表 -> 进入单一 3D 房间 -> 房态同步 -> 麦位操作 -> 聊天互动 -> ZEGO 语音入房。**

该目标服务于现有产品定位：以 Avatar 为身份外壳，以房间为关系舞台，以语音为亲密通道，优先验证用户在房间内“被看见、被回应、能互动”的基础体验。

### 1.2 一期范围

一期只做一个可联调、可演示、可继续扩展的房间社交基础版本：

1. 登录与会话恢复。
2. 房间列表与进房。
3. 单一 3D 房间模板。
4. 本人 Avatar 展示与基础移动。
5. 房间在线成员基础展示。
6. 麦位状态展示与上麦、下麦、开麦、闭麦操作入口。
7. 房间聊天消息展示与发送。
8. WebSocket 接收房态、麦位、聊天、成员变化事件。
9. RTC 入房参数获取与客户端桥接占位，一期当前实现采用 ZEGO。
10. 基础弱网提示、断线重连提示、房间重进入口。

### 1.3 一期不做

以下能力不进入一期主线，避免过早扩大客户端复杂度：

1. 礼物系统完整闭环。
2. 商城、背包、资产消费。
3. Avatar 深度换装与捏脸。
4. 亲密度、守护、CP、榜单。
5. 多房间模板编辑器。
6. 客户端自建多人服务器。
7. 客户端承载业务状态真相。
8. 复杂战斗、敌人 AI、任务剧情、关卡闯关。

---

## 2. 技术路线

### 2.1 已采纳技术

| 分层 | 技术 | 一期职责 |
|---|---|---|
| 客户端 | Godot 4 + GDScript | 移动端 UI、3D 房间表现、交互、协议消费 |
| 业务后端 | Java + Spring Boot + yudao-boot-mini | 登录、房间、成员、麦位、聊天、配置、业务状态真相 |
| 实时状态 | WebSocket | 房态、麦位、聊天、成员变化事件推送 |
| 普通请求 | HTTP / REST | 登录、房间列表、进房、配置拉取、RTC 参数获取 |
| 实时媒体 | 第三方 RTC SDK（当前 ZEGO） | 语音媒体链路、设备控制、媒体状态回调 |

### 2.2 客户端原则

1. UI 层不直接拼接口细节。
2. 3D 场景逻辑不直接处理业务协议。
3. RTC 桥接层与业务房间状态解耦。
4. 服务层负责把 HTTP、WebSocket、RTC 调用组合成客户端用例。
5. 状态层负责保存当前会话、房间、成员、麦位、聊天等客户端可展示状态。
6. 后端是业务状态真相，客户端只做表现、交互和本地临时状态。

---

## 3. 工程目录

正式客户端工程目录固定为：

```text
apps/virtual-social-godot/
├─ addons/                         # Godot 插件、第三方 GDExtension、RTC 原生桥接（当前 ZEGO）
├─ assets/                         # 美术、材质、音效、图标、字体
│  ├─ quaternius/                  # Quaternius 素材原始导入区
│  ├─ avatars/                     # Avatar 模型与动画
│  ├─ rooms/                       # 房间、家具、舞台、座位资产
│  ├─ ui/                          # UI 图标、字体、贴图
│  └─ audio/                       # UI 音效与环境音
├─ docs/                           # 客户端专项文档
├─ scenes/                         # 可直接打开的 Godot 场景
│  ├─ app/                         # 启动、根场景、路由容器
│  ├─ login/                       # 登录场景
│  ├─ lobby/                       # 房间列表/大厅场景
│  ├─ room/                        # 3D 房间主场景
│  └─ common/                      # 通用弹窗、加载、错误页
├─ scripts/                        # 启动、导出、素材处理、编辑器工具脚本
├─ src/
│  ├─ app/                         # App 启动、路由、会话恢复
│  ├─ domain/                      # 领域对象与状态模型
│  ├─ network/                     # HTTP、WebSocket、DTO、错误处理
│  ├─ rtc/                         # RTC 桥接接口、平台实现、Mock 实现（当前 ZEGO）
│  ├─ scene/                       # 3D 房间、Avatar、麦位、空间表现
│  ├─ ui/                          # UI 控制器与视图逻辑
│  └─ service/                     # 应用服务层
├─ project.godot
└─ README.md
```

### 3.1 目录边界

| 目录 | 可做 | 不可做 |
|---|---|---|
| `src/app` | 启动、页面路由、会话恢复、全局状态挂载 | 直接写业务接口细节 |
| `src/domain` | 用户、房间、成员、麦位、消息、RTC 状态模型 | 访问 HTTP、WebSocket、具体 RTC SDK |
| `src/network` | 请求封装、WebSocket 连接、DTO 转换、错误码处理 | 操作 Godot 3D 节点 |
| `src/rtc` | RTC 参数接收、入房、退房、静音、设备状态（当前 ZEGO） | 维护业务麦位真相 |
| `src/service` | AuthService、RoomService、ChatService、RtcService 编排 | 直接操作具体 UI 节点细节 |
| `src/scene` | Avatar、房间、座位点、3D 状态表现 | 拼接接口 URL 或解析后端错误码 |
| `src/ui` | 登录页、房间列表、麦位面板、聊天面板、Toast | 保存业务状态真相 |

---

## 4. 模块设计

### 4.1 App 模块

职责：

1. 加载根场景。
2. 初始化全局配置。
3. 恢复本地 Token 与用户会话。
4. 控制登录页、大厅页、房间页跳转。
5. 统一处理网络断开、登录失效、版本不兼容等全局事件。

建议文件：

```text
src/app/App.gd
src/app/AppRouter.gd
src/app/SessionStore.gd
src/app/AppConfig.gd
```

### 4.2 Domain 模块

职责：

1. 定义客户端领域模型。
2. 保存当前可展示状态。
3. 屏蔽后端 DTO 字段变化对 UI 和 3D 场景的直接影响。

一期模型：

| 模型 | 说明 |
|---|---|
| `UserProfile` | 当前用户基础资料 |
| `RoomSummary` | 房间列表项 |
| `RoomState` | 当前房间状态 |
| `RoomMember` | 房间成员 |
| `SeatState` | 麦位状态 |
| `ChatMessage` | 聊天消息 |
| `RtcJoinParams` | 第三方 RTC 入房参数（一期当前 ZEGO） |
| `NetworkState` | 网络连接状态 |

### 4.3 Network 模块

职责：

1. 封装 HTTP 请求。
2. 封装 WebSocket 连接、心跳、重连。
3. 将后端 DTO 转换为 domain 模型。
4. 统一处理错误码、登录失效、超时。

建议文件：

```text
src/network/HttpClient.gd
src/network/WebSocketClient.gd
src/network/ApiEndpoints.gd
src/network/dto/AuthDto.gd
src/network/dto/RoomDto.gd
src/network/dto/ChatDto.gd
src/network/dto/RtcDto.gd
src/network/DtoMapper.gd
```

### 4.4 Service 模块

职责：

1. 为 UI 和场景提供用例级接口。
2. 组合 HTTP、WebSocket、RTC 和本地状态。
3. 控制业务动作的客户端侧顺序。

一期服务：

| 服务 | 职责 |
|---|---|
| `AuthService` | 登录、退出、会话恢复 |
| `LobbyService` | 房间列表拉取、房间推荐展示 |
| `RoomService` | 进房、退房、成员状态、房态同步 |
| `SeatService` | 上麦、下麦、开麦、闭麦、踢麦事件消费 |
| `ChatService` | 聊天发送、聊天事件消费、本地消息队列 |
| `RtcService` | 获取 RTC 参数、调用 `RtcBridge`、处理 RTC 回调 |

### 4.5 Scene 模块

职责：

1. 渲染 3D 房间。
2. 管理 Avatar 节点。
3. 管理座位点、麦位表现、昵称牌。
4. 根据 domain 状态刷新空间表现。

一期场景对象：

| 对象 | 说明 |
|---|---|
| `RoomSceneController` | 当前房间 3D 场景主控制器 |
| `AvatarController` | 单个 Avatar 的模型、动画、朝向、昵称牌 |
| `SeatAnchor` | 麦位/座位挂点 |
| `RoomCameraController` | 房间视角与移动端镜头策略 |
| `RoomTemplateLoader` | 加载单一房间模板，后续扩展多模板 |

### 4.6 UI 模块

职责：

1. 承接页面交互。
2. 展示业务状态。
3. 将用户操作交给 service。

一期页面组件：

| 组件 | 说明 |
|---|---|
| `LoginView` | 登录页 |
| `LobbyView` | 房间列表 |
| `RoomHud` | 房间内主 HUD |
| `SeatPanel` | 麦位列表与上麦/下麦 |
| `ChatPanel` | 聊天消息与输入 |
| `MemberPanel` | 在线成员简表 |
| `NetworkToast` | 网络与错误提示 |
| `LoadingOverlay` | 加载态 |

### 4.7 RTC 模块

职责：

1. 暴露稳定的客户端 RTC 接口。
2. Android/iOS 通过原生桥接调用 RTC SDK，当前实现采用 ZEGO。
3. 桥接接口保持厂商无关，一期只覆盖 `join/leave/mute/speaker` 四类最小能力。
4. 编辑器环境使用 Mock 实现，保证非移动平台也能调试业务流程。

接口建议：

```text
RtcBridge.join_room(params: RtcJoinParams)
RtcBridge.leave_room()
RtcBridge.mute_microphone(enabled: bool)
RtcBridge.set_speaker_enabled(enabled: bool)
RtcBridge.on_joined
RtcBridge.on_left
RtcBridge.on_microphone_state_changed
RtcBridge.on_error
```

---

## 5. 页面流

### 5.1 启动流

```text
AppRoot
  -> 读取本地会话
  -> 无 Token：进入 LoginView
  -> 有 Token：调用会话恢复
  -> 恢复成功：进入 LobbyView
  -> 恢复失败：清理会话并进入 LoginView
```

### 5.2 登录流

```text
LoginView
  -> 用户提交登录
  -> AuthService.login()
  -> HTTP 登录接口
  -> 保存 Token 与用户资料
  -> 进入 LobbyView
```

### 5.3 大厅流

```text
LobbyView
  -> LobbyService.fetch_rooms()
  -> 展示房间列表
  -> 用户选择房间
  -> RoomService.enter_room(room_id)
  -> HTTP 进房
  -> 建立 WebSocket 房间订阅
  -> 获取初始 RoomState
  -> 进入 RoomScene
```

### 5.4 房间流

```text
RoomScene
  -> RoomSceneController 加载 3D 模板
  -> 根据 RoomState 创建 Avatar、座位、昵称牌
  -> RoomHud 展示麦位、聊天、成员
  -> WebSocket 持续刷新房态
  -> 用户操作交给对应 Service
```

### 5.5 上麦与语音流

```text
用户点击上麦
  -> SeatService.request_take_seat()
  -> HTTP 或 WebSocket 发送上麦请求
  -> 后端确认麦位状态
  -> WebSocket 推送 social_seat_changed
  -> 客户端刷新麦位表现
  -> RtcService.get_join_params()
  -> RtcBridge.join_room()
```

说明：业务麦位状态以 Java 后端推送为准，ZEGO 只负责媒体链路。客户端不能用 ZEGO 入房成功直接判定业务上麦成功。

### 5.6 聊天流

```text
用户发送聊天
  -> ChatService.send_message()
  -> HTTP 或 WebSocket 提交消息
  -> 后端审核/落库/广播
  -> WebSocket 推送 social_chat_message
  -> ChatPanel 展示消息
```

---

## 6. 协议边界

### 6.1 HTTP 接口

一期客户端需要以下接口能力；当前契约以 `phase-01/backend-java/api/openapi.yaml`、`phase-01/integration/contracts/`、`phase-01/integration/flows/` 为准：

| 能力 | 用途 | 客户端处理 |
|---|---|---|
| 登录 | 获取 Token 与用户资料 | 保存会话，进入大厅 |
| 会话恢复 | 校验 Token 是否有效 | 有效进入大厅，无效回登录 |
| 房间列表 | 展示可进入房间 | 映射为 `RoomSummary` |
| 进入房间 | 获取当前房间初始状态 | 映射为 `RoomState` |
| 退出房间 | 主动离开房间 | 清理房间状态与 RTC |
| 麦位操作 | 上麦、下麦、开麦、闭麦 | 等待后端状态推送刷新 |
| 发送聊天 | 提交聊天内容 | 等待广播消息展示 |
| 获取 RTC 参数 | 获取 RTC 入房参数（当前 ZEGO） | 交给 `RtcBridge` |

### 6.2 WebSocket 事件

一期至少支持以下事件类型：

| 事件 | 说明 | 客户端动作 |
|---|---|---|
| `social_room_snapshot` | 房间初始或重同步快照 | 覆盖当前 `RoomState` |
| `social_member_joined` | 成员进入 | 添加成员与 Avatar |
| `social_member_left` | 成员离开 | 移除成员或标记离线 |
| `social_seat_changed` | 麦位变化 | 刷新麦位与 Avatar 挂点 |
| `social_chat_message` | 聊天消息 | 加入聊天列表 |
| `social_gift_event` | 最小礼物事件 | 展示房间公开反馈 |
| `social_room_notice` | 房间公告/系统提示 | 展示系统消息 |
| `social_room_closed` | 房间关闭 | 退出房间并提示 |
| `social_kick_out` | 用户被踢出房间（一期预留，若服务端已实现则消费） | 退出房间并提示 |

补充要求：

1. 一期客户端必须兼容 `social_member_left.leftReason=KICK_OUT/BANNED` 的强制退场口径。
2. 如果服务端后续补齐独立 `social_kick_out`，客户端可直接复用统一退场逻辑。

### 6.3 RTC 边界

| 事项 | 归属 |
|---|---|
| 是否能进房 | Java 后端 |
| 是否能上麦 | Java 后端 |
| 当前麦位归属 | Java 后端 |
| 入房 Token / 参数签发 | Java 后端 |
| 音频媒体传输 | 第三方 RTC SDK（当前 ZEGO） |
| 麦克风、扬声器、设备状态 | 第三方 RTC SDK（当前 ZEGO） |
| 麦位 UI 展示 | Godot 客户端 |

### 6.4 客户端禁止事项

1. 禁止客户端自行判定用户已经业务上麦。
2. 禁止客户端把 ZEGO 回调直接写成房间业务状态。
3. 禁止 3D 场景脚本直接解析 WebSocket 原始消息。
4. 禁止 UI 直接拼接接口 URL。
5. 禁止把调试用多人同步方案替代 Java 后端房间状态。

---

## 7. 3D 房间与交互方案

### 7.1 房间定位

一期房间不是地图探索空间，而是“可被围观的关系舞台”。视觉设计优先服务以下目标：

1. 看清谁在房间里。
2. 看清谁在麦位上。
3. 看清谁被回应、被关注、被互动。
4. 看清聊天和状态反馈。

### 7.2 场景布局

建议采用一个固定房间模板：

1. 中央主舞台/主麦区。
2. 4 到 8 个麦位或座位挂点。
3. 周边围观站位或沙发区。
4. 顶部或侧边展示房间名、在线人数、网络状态。
5. 底部展示聊天、上麦、静音、离房等主操作。

### 7.3 Avatar 表现

一期 Avatar 只需要具备：

1. 默认模型。
2. 站立待机。
3. 走动。
4. 坐下或上麦状态姿态。
5. 简单招手或互动动作。
6. 昵称牌。
7. 麦克风开关状态标识。

### 7.4 移动端操作

一期移动端操作保持简单：

1. 默认固定或半固定镜头。
2. 点击麦位或成员打开操作面板。
3. 可选虚拟摇杆移动，但不作为一期核心验证点。
4. 聊天、上麦、静音、离房必须始终容易触达。

---

## 8. 素材选型

### 8.1 主素材库

一期优先使用 Quaternius 素材库，原因：

1. 低多边形风格统一，适合快速搭建移动端原型。
2. 模块化资源多，适合拼装房间、家具、公共区域。
3. 角色与动画资源可用于默认 Avatar。
4. 授权相对友好，正式商用前仍需逐包复核授权页面。

### 8.2 推荐素材方向

| 素材方向 | 用途 | 优先级 |
|---|---|---|
| 室内模块 | 单一 3D 房间模板 | 高 |
| 家具/沙发/桌椅 | 房间氛围和座位区 | 高 |
| 角色模型 | 默认 Avatar | 高 |
| 通用动画 | 待机、走动、坐下、招手 | 高 |
| UI 图标 | 房间操作入口 | 中 |
| 环境装饰 | 氛围补充 | 中 |
| 武器、敌人、战斗特效 | 不进入一期 | 低 |

### 8.3 素材导入规则

1. 原始素材放入 `assets/quaternius/`。
2. 项目实际使用资源整理到 `assets/avatars/`、`assets/rooms/`、`assets/ui/`。
3. 每个素材包保留授权说明文件或来源记录。
4. 移动端优先压缩贴图、减少实时阴影、简化碰撞体。
5. 不直接把大型 demo 的全部资产导入正式工程。

---

## 9. Demo 参考取舍

### 9.1 可参考

| 来源 | 可参考内容 |
|---|---|
| `godot-multiplayer-main` | 昵称牌、在线角色展示、空间同步表现思路 |
| `top-down-action-adventure-starter-kit` | 局部角色控制、状态机、镜头、基础动画组织 |
| GDQuest 第三人称控制 demo | 第三人称角色移动与相机控制 |

### 9.2 不采纳为主框架

`top-down-action-adventure-starter-kit` 不作为正式客户端主框架，原因：

1. 方向偏动作冒险，核心是关卡、敌人、对话、开关与战斗。
2. 依赖 Beehave、Dialogic 等与一期社交房间无关的插件。
3. 目录组织不符合当前项目已采纳的客户端分层。
4. 会增加后续删除、改造和移动端优化成本。

`godot-multiplayer-main` 也不作为主框架，原因：

1. 其多人同步基于 Godot/ENet 思路。
2. 当前项目业务状态必须由 Java 后端维护。
3. 可借鉴表现方式，但不能替代 HTTP/WebSocket/RTC 三层协作。

---

## 10. 实施顺序

### 10.1 第 1 步：创建正式 Godot 工程骨架

交付：

1. `apps/virtual-social-godot/project.godot`。
2. 固定目录结构。
3. 根场景 `scenes/app/AppRoot.tscn`。
4. README 说明工程定位、运行方式、目录边界。

验收：

1. Godot 4 可打开工程。
2. 运行后进入空白 AppRoot 或登录占位页。
3. 目录与本文档一致。

### 10.2 第 2 步：实现本地 Mock 流程

交付：

1. 登录占位页。
2. 房间列表占位数据。
3. 单一 3D 房间占位场景。
4. 麦位、聊天、成员面板占位状态。
5. Mock WebSocket 事件注入能力。

验收：

1. 不依赖后端即可演示页面流。
2. 房间内能看到 Avatar、麦位、聊天面板。
3. Mock 事件能驱动 UI 与 3D 表现变化。

### 10.3 第 3 步：接入 HTTP 登录与房间接口

交付：

1. HTTP 客户端封装。
2. 登录接口接入。
3. 房间列表接口接入。
4. 进房接口接入。
5. DTO 到 domain 的映射。

验收：

1. 可通过后端登录进入大厅。
2. 可拉取真实房间列表。
3. 可进入真实房间并获得初始房态。

### 10.4 第 4 步：接入 WebSocket 房态

交付：

1. WebSocket 连接、心跳、重连。
2. 房间事件分发。
3. 房态、成员、麦位、聊天事件消费。

验收：

1. 多端进入房间能看到成员变化。
2. 麦位变化能刷新 UI 与 Avatar 挂点。
3. 聊天消息能广播展示。

### 10.5 第 5 步：接入 RTC 桥接（当前 ZEGO）

交付：

1. `RtcBridge` 接口。
2. 编辑器 Mock 实现。
3. Android/iOS ZEGO 桥接接入方案。
4. 获取 RTC 参数并调用入房。

验收：

1. 编辑器可走通业务流程。
2. 移动端可完成 ZEGO 入房。
3. 静音/解除静音与业务麦位状态保持解耦。

---

## 11. 验证方案

### 11.1 客户端自测

1. 首次启动进入登录页。
2. Token 有效时自动进入大厅。
3. Token 失效时回登录页。
4. 房间列表为空时显示空态。
5. 进房失败时保留大厅并提示。
6. 房间内断网时显示重连状态。
7. WebSocket 重连后可触发房间快照重同步。
8. 离开房间时清理房间状态、WebSocket 订阅和 RTC 状态。

### 11.2 联调验证

1. 单用户登录、进房、退房。
2. 双用户进入同一房间，互相看到成员变化。
3. 用户 A 上麦，用户 B 看到麦位变化。
4. 用户 A 发送聊天，用户 B 收到消息。
5. 用户 A 断线重连后房态恢复。
6. 用户上麦后获取 RTC 参数。

### 11.3 RTC 验证

Mock 路径：

1. 能获取 `mock=true` 的 RTC 参数。
2. `RtcBridge.join_room()` 被正确调用。
3. 离房时调用 `RtcBridge.leave_room()`。
4. 上麦/下麦只切换麦克风状态，不重复 join。

真实 ZEGO 路径：

1. 能获取 `mock=false` 的 RTC 参数。
2. 用户进入房间后可成功 join ZEGO 房间。
3. 上麦/下麦可正确切换麦克风状态。
4. 离房时可成功 leave ZEGO 房间。
5. RTC 错误可被统一提示层接收。

### 11.4 性能验证

1. 移动端目标稳定帧率。
2. 单房间基础场景低发热、低内存。
3. UI 不因聊天消息频繁重建大量节点。
4. 3D 房间碰撞体简化。
5. 素材贴图与模型规模可控。

---

## 12. 风险与依赖

| 风险 | 影响 | 处理方式 |
|---|---|---|
| 后端协议未定 | 客户端无法真实联调 | 先用 Mock DTO，最终以 Java 后端接口文档为准 |
| ZEGO 原生桥接未完成 | 移动端无法真实语音 | 先保留 `RtcBridge` 接口和 Mock 实现 |
| 素材包过大 | 移动端性能下降 | 只导入一期用到的素材，压缩贴图和简化碰撞 |
| Demo 代码污染正式工程 | 架构边界失控 | 只定向复制少量可用脚本思路，禁止整包迁入 |
| WebSocket 事件乱序 | 房态表现错误 | 需要后端事件版本号或快照重同步机制，具体契约待后端定义 |
| 业务麦位与 RTC 状态不一致 | UI 和语音体验冲突 | 业务状态以 Java 后端为准，RTC 仅反馈媒体链路 |

---

## 13. 交付边界

一期客户端完成的标准：

1. 正式 Godot 工程位于 `apps/virtual-social-godot`。
2. 目录结构符合本文档。
3. 能从登录进入大厅，再进入单一 3D 房间。
4. 房间内能展示 Avatar、麦位、聊天、成员基础信息。
5. HTTP 与 WebSocket 接入位置清晰。
6. RTC 桥接接口清晰，Mock 与移动端实现边界清晰。
7. Quaternius 素材导入路径和授权记录清晰。
8. 不引入动作冒险、敌人 AI、剧情关卡等非一期核心系统。

---

## 14. 后续扩展方向

一期闭环稳定后，再按产品方向逐步扩展：

1. Avatar 展示与装扮摘要。
2. 礼物入口与礼物事件。
3. 飘屏和公开反馈。
4. 关注关系基础能力。
5. 个人空间基础展示。
6. 亲密度、守护、榜单等关系资产。
