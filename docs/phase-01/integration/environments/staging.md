---
owner: "项目组待指定"
status: "Ready"
phase: "phase-01"
version: "v0.2"
last_updated: "2026-05-16"
links:
  - "dev.md"
  - "../../release/checklist.md"
  - "../../release/rollout-plan.md"
  - "../../release/rollback-plan.md"
---

# Staging 环境联调说明（一期）

说明：本文件中的地址、开关差异、回滚联系人属于运行时信息，需在真实 Staging 环境建立后回填。

## 1. 与 Dev 差异（必填）

| 项目 | Dev | Staging |
|---|---|---|
| HTTP Base URL | `见 dev.md` | `待填写` |
| WebSocket URL | `见 dev.md` | `待填写` |
| Swagger UI | `见 dev.md` | `待填写` |
| 配置开关差异 | `待填写` | `待填写` |

## 2. 发布前验证清单

- 按 `../../release/checklist.md` 执行并勾选完成。
- 核心主链路全量通过（登录、进房、上麦/下麦、聊天、RTC）。
- 回滚链路演练至少完成一次（可在低峰时间执行）。

## 3. 发布后 10 分钟验证

- 登录成功率正常，无明显失败峰值。
- 房间列表、进房、上麦/下麦功能可用。
- 聊天发送与广播可用。
- RTC 参数接口可用（一期允许 Mock）。

## 4. 回滚触发与联系人

- 回滚触发条件：以 `../../release/rollback-plan.md` 为准。
- 回滚决策人：`待填写`
- 回滚执行人：`待填写`
- 值班联系人：`待填写`
