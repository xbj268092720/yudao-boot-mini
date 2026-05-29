# 系统整体架构方案（基线）

> 本文件来自仓库原 `docs/整体架构方案.md`，现移入 `common/architecture/` 作为跨期基线。

原文标题：虚拟社交项目整体架构方案（最终版）

## 1. 文档目的

本文档用于明确项目已采纳的整体技术路线、代码仓布局、前后端边界和实时能力接入方式，作为后续开发与协作基线。

## 2. 已采纳的总体结论

- `C:\idea\workspace\xbj268092720\yudao-boot-mini` 作为整个项目主工作空间
- Java 后端基于 `yudao-boot-mini` 进行自研扩展
- 手机端用户产品使用 `Godot 4 + GDScript`
- 音频 RTC 使用 `第三方 RTC SDK（一期当前 ZEGO RTC）`
- Godot 项目、后台管理前端、Java 后端统一纳入同一工作空间管理

## 3. 技术分层与职责

### 3.1 用户端

- 技术：`Godot 4 + GDScript`
- 目标平台：`Android`、`iOS`
- 职责：
  - 3D 空间渲染
  - 虚拟形象与房间交互
  - UI、场景切换、动画表现
  - 与 Java 后端的 HTTP / WebSocket 通信
  - 调用 RTC 原生 SDK 桥接实现实时语音，当前实现采用 ZEGO

### 3.2 业务后端

- 技术：`Java + Spring Boot + yudao-boot-mini`
- 职责：
  - 用户、房间、空间、礼物、关系链、活动、运营配置等业务数据管理
  - 鉴权、风控、封禁、内容审核接入
  - 房间状态同步与实时消息分发
  - 运营后台接口输出
  - 第三方能力编排（当前 ZEGO RTC Token、上传签名、推送服务等）

### 3.3 管理后台

- 技术：`Vue3`，基于 `yudao-ui/yudao-ui-admin-vue3`
- 职责：
  - 用户管理
  - 房间模板管理
  - 空间配置管理
  - 活动配置
  - 礼物、商城、资源位、Banner、推荐位管理
  - 审核、风控、日志、运营统计

### 3.4 实时媒体层

- 技术：`第三方 RTC SDK（当前 ZEGO RTC）`
- 职责：
  - 实时语音房
  - 麦位上下麦音频链路
  - 连麦、静音、耳返、音频设备处理

### 3.5 数据与中间件

- `MySQL`：核心业务数据
- `Redis`：缓存、热状态、会话、分布式锁、房间热数据
- `WebSocket`：实时事件推送

## 4. 通信链路边界

### 4.1 普通业务请求（HTTP / REST）

- 登录
- 个人资料
- 房间列表
- 空间配置拉取
- 背包与资产
- 礼物配置
- 活动配置
- 资源位配置

### 4.2 高频实时状态（WebSocket）

- 进入房间广播
- 座位状态变化
- 聊天消息
- 礼物飘屏事件
- 关注/互动即时反馈
- 房间人数变化
- 房主操作广播

### 4.3 实时语音媒体（第三方 RTC SDK，当前 ZEGO RTC）

- 加入语音房
- 音频上麦下麦
- 静音/解除静音
- 音频链路维护

### 4.4 强制边界

- 音频通话能力不进入业务 WebSocket
- Java 后端负责签发 RTC 入房参数
- Godot 客户端通过统一 `RtcBridge` 调用原生 RTC SDK，当前实现为 ZEGO
- 业务麦位/闭麦/踢麦状态由后端维护并广播
- 媒体流连通由当前 RTC Provider 负责，一期为 ZEGO

## 5. 总工作区目录结构

```text
yudao-boot-mini/
├─ docs/                                   # 项目级文档
│  ├─ 产品方向总结.md
│  ├─ 产品核心分析.MD
│  └─ 整体架构方案.md
├─ apps/
│  └─ virtual-social-godot/                # Godot 用户端项目
├─ yudao-server/                           # Spring Boot 启动容器
├─ yudao-module-system/                    # 系统模块
├─ yudao-module-infra/                     # 基础设施模块
├─ yudao-module-social/                    # 虚拟社交主业务模块
├─ yudao-ui/
│  └─ yudao-ui-admin-vue3/                 # 后台管理前端
├─ sql/                                    # 数据库脚本
├─ script/                                 # 启动、部署、工具脚本
└─ yudao-framework/                        # 通用能力
```

## 6. 后端模块拆分（已采纳）

### 6.1 Java 基座策略

本项目 Java 后端基座策略为：

**使用 `yudao-boot-mini` 作为主基座，按需从 `ruoyi-vue-pro` 完整版迁入模块，不整体切换到完整版主仓。**

原因：

1. `yudao-boot-mini` 已包含本项目一期必需的系统功能、基础设施、权限认证、Redis、WebSocket、后台基础能力。
2. 当前产品一期核心是虚拟社交语音房，不需要一次性引入商城、工作流、CRM、ERP、MES、AI、IoT 等完整业务模块。
3. 按需迁入能保持主仓边界清晰，降低无关表、菜单、权限、前端路由、依赖配置对一期开发的干扰。
4. 当会员、支付、虚拟资产、商城等能力进入明确阶段时，再从 `ruoyi-vue-pro` 对应模块迁入或参考实现。

执行规则：

1. 主仓仍为 `C:\idea\workspace\xbj268092720\yudao-boot-mini`。
2. 新增虚拟社交业务进入 `yudao-module-social`。
3. 不直接把 `ruoyi-vue-pro` 完整版作为主仓替换当前工程。
4. 迁入任何完整版模块前，必须先明确业务使用场景、依赖范围、数据库脚本、后台菜单和前端页面影响。

### 6.2 `ruoyi-vue-pro` 完整版模块清单与采纳策略

| 模块 | 完整版用途 | 当前采纳策略 |
|---|---|---|
| `yudao-dependencies` | Maven 依赖版本管理 | 已由 `yudao-boot-mini` 提供 |
| `yudao-framework` | Java 框架拓展 | 已由 `yudao-boot-mini` 提供 |
| `yudao-server` | 管理后台 + 用户 App 服务端启动容器 | 已由 `yudao-boot-mini` 提供 |
| `yudao-module-system` | 系统功能、权限、用户、角色、菜单、OAuth2、日志等 | 已由 `yudao-boot-mini` 提供 |
| `yudao-module-infra` | 基础设施、代码生成、文件、配置、监控、WebSocket 等 | 已由 `yudao-boot-mini` 提供 |
| `yudao-module-member` | 会员中心、C 端用户体系 | 二期按需迁入或参考；一期先由 `yudao-module-social` 承接社交资料扩展 |
| `yudao-module-pay` | 支付系统、支付订单、退款、回调 | 商业化阶段按需迁入或参考 |
| `yudao-module-mall` | 商城系统、商品、交易、营销等 | 暂不采纳；如后续做商城/背包/虚拟商品再评估 |
| `yudao-module-bpm` | 工作流程 | 暂不采纳 |
| `yudao-module-report` | 数据报表、大屏报表 | 暂不采纳；运营报表成熟后再评估 |
| `yudao-module-mp` | 微信公众号 | 暂不采纳 |
| `yudao-module-crm` | CRM 系统 | 暂不采纳 |
| `yudao-module-erp` | ERP 系统 | 暂不采纳 |
| `yudao-module-mes` | MES 系统 | 暂不采纳 |
| `yudao-module-ai` | AI 大模型 | 暂不采纳 |
| `yudao-module-iot` | IoT 物联网 | 暂不采纳 |

一期明确新增项目自有模块：

| 模块 | 用途 | 采纳策略 |
|---|---|---|
| `yudao-module-social` | 虚拟社交主业务：用户社交资料、房间、空间、麦位、聊天、礼物事件、RTC、WebSocket | 一期主业务模块，自研实现 |

### 6.3 一期后端模块

一期采用单主模块方案：

- `yudao-module-social`

包结构：

```text
yudao-module-social/
└─ src/main/java/.../module/social/
   ├─ controller/
   │  ├─ admin/
   │  └─ app/
   ├─ service/
   ├─ dal/
   │  ├─ dataobject/
   │  └─ mysql/
   ├─ convert/
   ├─ enums/
   ├─ framework/
   ├─ room/
   ├─ space/
   ├─ user/
   ├─ gift/
   ├─ relationship/
   ├─ rtc/
   └─ websocket/
```

一期领域范围：

- 用户扩展资料
- 虚拟空间
- 房间
- 麦位
- 聊天事件
- 礼物
- 关系链
- 推荐位与配置位

## 7. 客户端工程组织（已采纳）

客户端归位目录：

- `C:\idea\workspace\xbj268092720\yudao-boot-mini\apps\virtual-social-godot`

客户端开发协作背景：

- 软件作者具备 Java 工程化背景，应将架构、抽象、模块边界、API 与状态管理经验迁移到 Godot 客户端开发中。
- Godot 客户端采用 AI 驱动的导演式开发方式：先定义产品与系统，再拆场景、节点、功能，最后让 AI 按模块生成与迭代。
- AI 在 Godot 开发中承担技术团队与导师角色，需要审视提示词是否足够清晰、分阶段、可运行、可维护，而不是直接接受一次性生成完整游戏的大提示词。
- 详细提示词与导师规则见 `apps/virtual-social-godot/PROJECT_CONSTITUTION.md` 与 `apps/virtual-social-godot/docs/AI_GODOT_MENTOR_GUIDE.md`。

目录结构：

```text
apps/virtual-social-godot/
├─ addons/                 # Godot 插件、第三方 GDExtension、SDK 桥接
├─ assets/                 # 美术资源、材质、音效、图标
├─ docs/                   # 客户端文档
├─ scenes/                 # 场景资源
├─ scripts/                # 编辑器脚本、运行脚本
├─ src/
│  ├─ app/                 # App 启动、路由、会话
│  ├─ domain/              # 领域对象与状态模型
│  ├─ network/             # HTTP / WebSocket / DTO
│  ├─ rtc/                 # RTC 桥接层
│  ├─ scene/               # 3D 场景逻辑
│  ├─ ui/                  # UI 层
│  └─ service/             # 应用服务层
├─ project.godot
└─ README.md
```

客户端强制原则：

1. UI 层不直接拼接口细节
2. 3D 场景逻辑不直接处理业务协议
3. RTC 桥接层与业务房间状态解耦
4. 使用“服务层 + 状态层”承接房间、空间、用户、礼物交互

## 8. 手机端专项约束

### 8.1 性能约束

- 目标是稳定帧率、低发热、低内存
- 控制面数与材质复杂度
- 减少高成本实时阴影与后处理
- 优先简化碰撞
- 场景切片加载
- UI 避免过度动画与频繁重建节点

### 8.2 原生桥接能力

- ZEGO RTC（当前实现）
- 推送
- 第三方登录
- 支付
- 权限申请
- 相册/相机/文件能力

约束：主体业务逻辑保持在 `GDScript`，平台能力通过 Android/iOS 插件桥接。

### 8.3 弱网与恢复机制

- 重连机制
- 心跳与超时检测
- 房间重进恢复
- 资源懒加载
- 接口失败兜底页

## 9. 后端与状态设计

### 9.1 Java 后端职责

- 用户体系
- 登录态与 Token
- 房间生命周期与成员管理
- 麦位状态机
- 聊天、礼物、互动事件
- 空间模板与资源配置
- 推荐、活动、运营配置
- 审核、风控、封禁
- 后台管理
- 数据统计沉淀

### 9.2 状态分层

冷数据（MySQL）：

- 用户资料
- 房间模板
- 空间配置
- 礼物定义
- 运营配置
- 行为记录

热状态（Redis）：

- 当前房间在线成员
- 当前麦位状态
- 当前聊天热状态
- 房间热度
- 短时互动计数

事件流（WebSocket）：

- 进房
- 上麦
- 下麦
- 送礼
- 飘屏
- 系统广播

## 10. 仓库与协作规则（已生效）

### 10.1 仓库规则

- `yudao-boot-mini` 是主仓
- Godot 客户端作为子目录项目存在
- 第三方 SDK 不充当业务主仓

### 10.2 前后端边界规则

- 后端协议由 Java 侧定义
- 客户端只消费协议，不反向决定业务结构
- 3D 场景层不直接依赖数据库思维

### 10.3 实时规则

- 业务实时状态走 WebSocket
- 媒体实时能力走 RTC SDK
- 不混用、不串职责

### 10.4 文档规则

持续维护：

- 项目整体架构
- 后端模块图
- 客户端目录图
- 通信协议分层说明
- RTC 接入说明（当前 ZEGO，保留可替换抽象）

## 11. 落地顺序（执行版）

1. 确立并维护 `docs/` 体系文档
2. 完成 `apps/virtual-social-godot/` 归位
3. 新建 `yudao-module-social`
4. 打通最小业务闭环：登录、房间列表、进入 3D 房间、WebSocket 状态同步、ZEGO 语音入房
5. 后台先支持房间模板、空间配置、推荐位配置

## 12. 最终结论

本项目执行路线：`yudao-boot-mini + Godot 4 + ZEGO RTC（桥接层保留可替换抽象） + Vue3 Admin + HTTP/WebSocket/RTC 三层协作`。
