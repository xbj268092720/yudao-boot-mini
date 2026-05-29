---
owner: "Codex"
status: "Ready"
phase: "phase-01"
version: "v0.2"
last_updated: "2026-05-16"
links:
  - "../integration/flows/flow-room-leave-and-recover.md"
  - "../integration/flows/flow-kick-ban.md"
  - "../integration/flows/flow-rtc.md"
---

# 一期已知问题（登记）

| 问题 | 影响 | 临时规避 | 计划修复 |
|---|---|---|---|
| 弱网重连后房态可能短暂不同步 | 中 | 重连成功后立即执行房态快照拉取并覆盖本地状态 | 二期完善增量重放与一致性修复 |
| 踢人/封禁事件一期可能复用 `social_member_left` | 中 | 客户端统一按 `leftReason=KICK_OUT/BANNED` 处理离房并提示 | 二期补齐独立 `social_kick_out` 事件 |
| RTC 参数为 Mock，无法验证真实语音质量 | 中 | 联调阶段仅验证参数获取与 UI 流程，不做音质验收 | 二期接入真实 ZEGO 签发与音频链路；若切厂商，仅替换 RTC Provider / Bridge |
