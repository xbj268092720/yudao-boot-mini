---
owner: ""
status: "Ready"
phase: "phase-02"
version: "v1.0"
last_updated: "2026-05-16"
links:
  - "../../../common/architecture/overview.md"
  - "../../feature-tracker.md"
  - "../../runtime-inputs.md"
  - "../../app-godot/spec/SPEC-app-phase-02.md"
---

# SPEC：后端二期开发方案与客户端交互契约

## 1. 目标与结论

### 1.1 二期后端目标

后端二期目标是把一期中仍为 Mock、联调中、简要版的能力补齐为正式版本：

1. RTC 采用“基于第三方 SDK 的 Mock 主路径”，真实 RTC 保持预集成与开关预留
2. 礼物从最小事件广播补齐为完整业务链路
3. 聊天从基础收发补齐为审核、风控、错误语义完整版本
4. 房间管理从最小配置补齐到可干预、可追溯
5. WebSocket 从“可跑”补齐到“可恢复、可验收”

### 1.2 当前执行结论

1. 二期不承接 Avatar、关注关系、飘屏体系等增强项
2. 二期继续沿用一期的模块边界与 URL 前缀
3. 二期的重点是收口与稳定，不是继续膨胀功能面

## 2. 范围

### 2.1 纳入二期

1. 基于第三方 SDK 的 RTC Mock 主路径 + 真实 RTC 参数签发预集成
2. 礼物目录、礼物配置、送礼接口、礼物事件持久化
3. 聊天审核、敏感处理、频控
4. 房间干预接口：关房、踢人、锁麦、强制闭麦
5. WebSocket 版本一致性与快照恢复

### 2.2 不纳入二期

1. 支付、背包、资产扣减
2. 关注关系
3. Avatar 摘要与轻装扮
4. 飘屏体系与热度推荐体系

## 3. 模块规划

二期继续在 `yudao-module-social` 内演进，重点影响以下领域：

1. `rtc`
2. `gift`
3. `chat`
4. `room`
5. `websocket`

建议补齐的服务与对象：

1. `SocialRtcService`：第三方 SDK Mock 参数签发、真实参数预集成、过期处理、降级开关
2. `SocialGiftService`：礼物目录、送礼校验、事件落库、广播
3. `SocialChatAuditService`：审核策略、敏感校验、拒绝原因
4. `SocialRoomOperationService`：关房、踢人、锁麦、强制闭麦
5. `SocialRoomSnapshotService`：快照生成、版本控制、重拉一致性

## 4. App API 范围

二期建议新增或补齐以下接口：

1. `GET /app-api/social/rtc/join-params`
2. `GET /app-api/social/gifts/list`
3. `POST /app-api/social/gifts/send`
4. `POST /app-api/social/chat/send`
5. `GET /app-api/social/rooms/{id}/snapshot`

说明：

- 具体路径以后续 OpenAPI 为准
- 二期不要求一次性重构一期所有接口命名

## 5. Admin API 范围

二期建议新增或补齐以下后台接口：

1. 礼物配置管理
2. 礼物流水查询
3. 聊天审核列表与处理
4. 房间关闭、踢人、锁麦、强制闭麦
5. 房间运行态基础查询

## 6. WebSocket 事件

二期重点事件：

1. `social_room_snapshot`
2. `social_seat_changed`
3. `social_chat_message`
4. `social_gift_sent`
5. `social_room_closed`
6. `social_member_left`
7. `social_room_operation`

要求：

1. 关键事件携带房态版本
2. 客户端允许通过快照覆盖本地状态
3. 强制退场类事件必须带 `leftReason`
4. 礼物事件与聊天事件必须带服务端时间

## 7. 存储与状态

MySQL：

1. 礼物目录
2. 礼物事件
3. 聊天消息与审核状态
4. 房间干预记录

Redis：

1. 房间在线热状态
2. 麦位热状态
3. WebSocket 恢复所需短期状态
4. 送礼、聊天、干预频控

## 8. 风控与错误语义

二期必须补齐：

1. 聊天频控
2. 送礼频控
3. 房间干预权限校验
4. RTC 参数过期与重拉机制
5. 统一错误码与客户端处理语义

建议默认阈值：

1. 同用户同房间每 `1` 秒最多发送 `1` 条聊天
2. 同用户同房间每 `1` 秒最多发送 `3` 次礼物请求
3. 同一后台操作人对单房间的高风险干预动作需保留操作日志

## 9. 联调顺序

1. 先完成“第三方 SDK Mock RTC 主路径”与开关策略
2. 再完成礼物目录与送礼
3. 再完成聊天审核
4. 再完成房间干预
5. 最后做 WebSocket 弱网恢复与回归
6. 真实 RTC 仅做预集成验收，不阻塞二期主验收

## 10. 验收标准

1. 第三方 SDK Mock RTC 主路径可稳定入房与离房，真实 RTC 可开关切换验证
2. 送礼事件可落库、广播、追溯
3. 聊天审核可拒绝并返回明确错误
4. 关房、踢人、锁麦可稳定触发客户端处理
5. 客户端重连后可通过快照恢复正确房态

## 11. 风险与依赖

1. 真实 RTC 签发依赖厂商密钥与移动端桥接版本同步
2. 聊天审核若未来改为异步，需要重新评估“先广播还是先审核”策略
3. 礼物能力二期不接支付，必须在文案和字段定义上避免被误解为已完成商业闭环
4. 房间干预接口引入后，后台权限模型必须一并补齐

## 12. 交付边界

二期完成的标准：

1. 一期未收口能力已具备正式规格
2. 后端、App、Admin Web 联调边界清晰
3. 三期增强项明确排除在当前交付外

## 13. 开发冻结基线（2026-05-17）

自 2026-05-17 起，本规格作为二期开发冻结基线，团队按以下规则执行：

1. 范围冻结：仅交付本文 `2.1 纳入二期` 项，不新增二期外能力。
2. 契约冻结：跨端行为以 `phase-02/integration/contracts/` 与 `phase-02/integration/flows/` 为准。
3. 开关冻结：`social.rtc.real-enabled`、`social.gift.enabled`、`social.chat.audit-enabled`、`social.room.operation-enabled` 默认关闭，按发布计划灰度开启。
4. 变更治理：若新增/修改接口、事件、错误码，必须同步更新本 SPEC、contracts、flows 与 OpenAPI 草案。
5. 环境输入：真实域名、账号、RTC 密钥与桥接版本不写入仓库，统一回填到 `phase-02/runtime-inputs.md`。
