---
owner: "Codex"
status: "Ready"
phase: "phase-01"
version: "v0.1"
last_updated: "2026-05-16"
links:
  - "integration/specs/SPEC-backend-client-contract.md"
  - "app-godot/spec/SPEC-app-phase-01.md"
  - "backend-java/api/openapi.yaml"
---

# 一期 RTC 最小抽象落地清单

目标：
- 一期继续采用 `ZEGO`
- 同时把替换点控制在最小边界，后续可切换第三方 RTC

不做：
- 不抽象高级音效
- 不抽象云录制
- 不抽象房间扩展属性
- 不抽象厂商特有事件

## 1. 后端落地项

### 1.1 配置层

- 增加统一开关：
  - `SOCIAL_RTC_VENDOR=ZEGO`
  - `SOCIAL_RTC_MOCK_ENABLED=true|false`
- 增加 ZEGO 配置：
  - `ZEGO_APP_ID`
  - `ZEGO_SERVER_SECRET`

要求：
- 服务端密钥只保存在服务端环境变量
- 不写入客户端配置
- 不回传到接口响应

### 1.2 领域接口

建议接口：`SocialRtcProvider`

最小方法：

```java
RtcJoinParams buildJoinParams(Long roomId, Long userId, String userName, Instant expireAt);
RtcVendor getVendor();
```

要求：
- 业务层只依赖 `SocialRtcProvider`
- `SocialRtcService` 负责参数组装与 Mock/真实分支
- 当前默认实现为 `ZegoSocialRtcProvider`

### 1.3 返回模型

统一返回字段：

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

要求：
- 不返回厂商 secret
- 不混入 Agora 风格 `channelName/uid`
- 字段保持跨厂商稳定

### 1.4 服务编排

`SocialRtcService` 处理顺序：

1. 校验用户已在目标房间中
2. 判断是否允许获取 RTC 参数
3. 根据配置选择 Mock 或真实 ZEGO
4. 调用 `SocialRtcProvider.buildJoinParams`
5. 返回统一 `RtcJoinParamsRespVO`

### 1.5 测试清单

- Mock 模式返回稳定字段
- 真实 ZEGO 模式返回有效 token
- 非房内用户请求时返回业务错误
- 房间关闭时返回业务错误
- 缺少 ZEGO 配置时返回 `SOCIAL_RTC_PARAMS_UNAVAILABLE`

## 2. App 落地项

### 2.1 桥接接口

建议接口：`RtcBridge`

最小方法：

```text
join_room(params: RtcJoinParams)
leave_room()
mute_microphone(enabled: bool)
set_speaker_enabled(enabled: bool)
```

最小回调：

```text
on_joined
on_left
on_microphone_state_changed
on_error
```

要求：
- App 业务层只能依赖 `RtcBridge`
- 当前默认实现为 `ZegoRtcBridge`
- 先保留 `MockRtcBridge`

### 2.2 App 业务分层

- `RoomService`：房间业务真相
- `RtcService`：负责调用后端获取 RTC 参数，并调用 `RtcBridge`
- `RoomSceneController`：只消费状态，不直接拼厂商 SDK 逻辑

要求：
- 麦位真相以业务房态为准
- RTC 只负责媒体链路，不负责业务权限判断

### 2.3 进房与上麦策略

一期建议：

1. 用户进入房间后即可执行 RTC join
2. 未上麦用户默认关闭麦克风，只听不说
3. 用户上麦时只切换麦克风状态，不重新 join
4. 用户离房时执行 RTC leave

这样做的原因：
- 简化用户体验
- 减少重复入房
- 便于后续切换厂商

### 2.4 App 测试清单

- Mock 路径：
  - 获取参数成功
  - `RtcBridge.join_room` 被正确调用
  - 离房时调用 `leave_room`
  - 上麦/下麦触发 `mute_microphone`
- 真实 ZEGO 路径：
  - join 成功
  - leave 成功
  - 麦克风切换成功
  - 扬声器切换成功
  - 错误可上抛到统一提示层

## 3. 明确不抽象的部分

以下内容一期不要纳入统一 RTC 接口：

1. 厂商专有房间属性
2. 3A/变声/音效预设
3. CDN 推流
4. 录制
5. 跨房连麦
6. 音量指示高级策略

原因：
- 这些能力厂商差异极大
- 一期业务还没有真实需要
- 过早抽象会让代码和文档都变脆

## 4. 实施顺序

1. 后端先固定统一 `RtcJoinParams` 响应结构
2. 后端补 `SocialRtcProvider` 与 ZEGO 实现
3. App 补 `RtcBridge` 接口和 Mock 实现
4. App 接入 `ZegoRtcBridge`
5. 联调 Mock 路径
6. 联调真实 ZEGO 路径

## 5. 完成标准

满足以下条件即可认为一期 RTC 抽象落地完成：

1. 业务层代码不直接依赖 ZEGO SDK 类型
2. 切换厂商时只需要替换 Provider 和 Bridge 实现
3. HTTP 契约字段不需要因为换厂商而重写
4. Mock 与真实路径都可单独验证
