---
owner: "Codex"
status: "Ready"
phase: "phase-02"
version: "v1.0"
last_updated: "2026-05-16"
links:
  - "../integration/flows/flow-room-leave-and-recover.md"
  - "../integration/flows/flow-kick-ban.md"
  - "../integration/flows/flow-rtc.md"
---

# 二期已知问题（登记）

| 问题 | 影响 | 临时规避 | 计划修复 |
|---|---|---|---|
| 真实 RTC 厂商参数与客户端桥接版本仍需真实环境回填 | 中 | 联调前统一确认 `runtime-inputs.md` 中 RTC 项 | 联调阶段补齐真实配置并冻结版本 |
| 礼物价格字段二期仅作展示占位，不代表真实资产能力 | 中 | 后台与 App 文案避免出现“充值/余额/扣费”语义 | 三期再接支付与资产体系 |
| 聊天审核当前按同步拒绝口径设计，若后续改异步需重审时序 | 中 | 二期仅采用同步审核口径 | 后续若切异步，补 ADR 与流程文档 |
