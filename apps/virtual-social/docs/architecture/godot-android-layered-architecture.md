# Godot + Android 原生分层架构方案

## 1. 总体原则

本项目采用 **Godot 作为应用业务主体，Android 原生作为平台桥接层** 的架构。

核心准则：

- Godot 承载产品业务、3D 场景、页面 UI、路由、状态、网络、缓存和资源更新。
- Android 原生只负责系统能力、渠道能力和第三方商用 SDK 的封装与适配。
- 第三方 SDK 不进入 Godot 工程，统一下沉到 Android AAR 桥接模块。
- Godot 与 Android 通过统一桥接协议双向通信，业务侧不直接依赖 JNI、Android 类名或 SDK 细节。
- 原生层禁止承载业务流程和业务决策，但允许处理平台适配、SDK 生命周期、权限状态和错误码转换。

## 2. 工程分层

```text
virtual-social
├─ godot-app
│  ├─ src
│  ├─ scenes
│  ├─ assets
│  └─ docs
├─ android-host
│  ├─ app
│  └─ native-bridge-aar
├─ ios-host
│  ├─ app
│  └─ native-bridge
└─ docs
```

## 3. Godot 层权责

Godot 是应用前端和业务主体，负责：

- 产品业务流程、页面路由、页面生命周期和全局状态。
- 3D 房间、虚拟社交场景、互动表现和 UI 渲染。
- HTTP、WebSocket 等后端业务接口封装。
- 登录态、会话令牌、本地用户缓存和业务数据缓存。
- UI 框架、弹窗、Toast、Loading、页面基类和全局事件。
- 资源分包、CDN 资源拉取、资源校验、版本管理和回滚。

Godot 不直接集成：

- 支付 SDK。
- IM / RTC 商用 SDK。
- 厂商推送 SDK。
- 相册、文件选择器、WebView、权限等 Android 系统能力。
- 实名认证、人脸核验、云存储等商用 SDK。

## 4. Godot 内部目录建议

当前项目按以下方向组织：

```text
godot-app
├─ src
├─ core
│  ├─ app          # AppRoot、Router、应用启动和全局路由
│  ├─ bridge       # PlatformBridge，Godot 调用原生能力的唯一入口
│  ├─ network      # HTTP / WebSocket 封装
│  └─ storage      # 会话、本地缓存、用户数据
├─ ui              # 页面基类、弹窗、UI 框架
└─ scenes          # 各业务页面和场景脚本

scenes
├─ app
├─ login
├─ world
├─ fate
├─ rooms
│  └─ social_room20
├─ cp
├─ bar
└─ house
```

每个复杂业务场景使用独立文件夹管理，例如：

```text
scenes/rooms/social_room20
└─ SocialRoom20.tscn
```

后续新增资产、贴图、局部脚本、场景配置时，也放在该场景自己的目录中，避免跨场景资源散落。

## 4.1 当前仓库落地形态

当前仓库已经按以下结构落地：

```text
apps/virtual-social
├─ godot-app
├─ android-host
├─ ios-host
└─ docs
```

## 5. Android 原生桥接层权责

Android 原生桥接层以独立 AAR 形式维护，只做三类事情：

- SDK 初始化。
- 系统 / SDK 接口转发。
- SDK 回调和系统事件回传。

允许原生层处理：

- SDK 参数基础校验。
- Android 权限状态判断。
- Activity 生命周期适配。
- `onActivityResult`、`onRequestPermissionsResult`、`onResume`、`onPause`、`onDestroy` 等事件转发。
- 渠道差异映射。
- SDK 原始错误码到统一错误码的转换。

禁止原生层处理：

- 产品业务流程。
- 用户业务状态计算。
- 页面跳转逻辑。
- 订单业务决策。
- 活动规则、房间规则、互动规则。

## 6. 统一桥接入口

Godot 侧只允许通过 `PlatformBridge` 调用原生能力。

示例：

```gdscript
PlatformBridge.dispatch("payment.payOrder", order_params, callback)
PlatformBridge.dispatch("gallery.pickImage", {}, callback)
PlatformBridge.dispatch("rtc.joinRoom", room_params, callback)
```

不允许业务脚本直接调用 Android 类、JNI 方法或 SDK 方法。

## 7. 桥接协议

Godot 到 Android 的请求统一使用 JSON：

```json
{
  "requestId": "uuid",
  "funcTag": "payment.payOrder",
  "version": "1.0",
  "params": {},
  "timestamp": 1780000000
}
```

Android 到 Godot 的回调统一使用 JSON：

```json
{
  "requestId": "uuid",
  "funcTag": "payment.payOrder",
  "code": 0,
  "msg": "success",
  "data": {},
  "raw": {}
}
```

字段说明：

- `requestId`：一次请求的唯一标识，用于并发异步回调匹配。
- `funcTag`：能力标识，按领域命名。
- `version`：协议版本，便于后续兼容。
- `params`：业务传入参数。
- `code`：统一错误码。
- `msg`：面向开发者的错误描述。
- `data`：Godot 业务可直接消费的数据。
- `raw`：SDK 原始回调信息，仅用于排查问题。

## 8. funcTag 命名规范

按领域组织能力标识：

```text
auth.login
auth.logout
payment.payOrder
gallery.pickImage
file.pickFile
webview.open
rtc.joinRoom
rtc.leaveRoom
im.login
im.sendMessage
push.bindUser
permission.request
```

Android 内部不建议使用一个巨大 `switch` 承载所有能力，应拆分为：

```text
NativeDispatcher
├─ AuthHandler
├─ PaymentHandler
├─ GalleryHandler
├─ FileHandler
├─ WebViewHandler
├─ RtcHandler
├─ ImHandler
├─ PushHandler
└─ PermissionHandler
```

## 9. 统一错误码

建议 Godot 与原生桥接统一使用分段错误码：

```text
0      success
100xx  permission
200xx  auth
300xx  payment
400xx  rtc
500xx  im
600xx  gallery / file / webview
800xx  hot update
900xx  native internal
```

SDK 原始错误码不直接作为业务错误码使用，应放入 `raw` 字段。

## 10. 生命周期同步

Android 原生层需要把关键生命周期同步给 SDK，并在必要时通知 Godot：

- `onCreate`
- `onResume`
- `onPause`
- `onDestroy`
- `onActivityResult`
- `onRequestPermissionsResult`
- deep link / scheme / universal link
- notification click event

Godot 侧由 `PlatformBridge` 接收原生事件，再分发给业务模块。

## 11. 热更边界

热更能力需要区分资源、配置和代码风险。

推荐允许热更：

- 图片、音频、模型、材质等资源。
- 场景配置、活动配置、UI 文案和玩法参数。
- 非安全敏感的普通业务脚本。

不建议热更：

- 支付逻辑。
- 账号安全逻辑。
- 实名认证、人脸核验逻辑。
- 风控逻辑。
- 与合规政策直接相关的核心逻辑。

热更包必须具备：

- 版本号。
- Hash 校验。
- 签名校验。
- 灰度策略。
- 回滚能力。
- CDN 失败降级策略。

## 12. 打包发布流程

```text
godot-app
→ 配置 Android 导出模板
→ 导出 Android 工程
→ android-host 引入 Native Bridge AAR
→ 配置签名、渠道、SDK Key 和环境变量
→ Gradle 编译生成 APK
→ 资源热更包上传 CDN
```

Godot 侧不保存渠道密钥、SDK Key 或厂商配置。

## 13. 落地收益

- 业务迭代集中在 Godot，适合 3D 社交业务快速迭代。
- Android 侧专注系统能力和 SDK 适配，便于多渠道和厂商兼容。
- 第三方 SDK 升级不会污染 Godot 业务层。
- 后续扩展 iOS、Windows 时，可保留 Godot 业务主体，只补齐对应平台桥接层。
- 项目目录和桥接协议可长期演进，不依赖临时 JNI 方法堆叠。
