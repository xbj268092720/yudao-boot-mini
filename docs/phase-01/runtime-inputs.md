---
owner: "项目组待指定"
status: "Ready"
phase: "phase-01"
version: "v0.1"
last_updated: "2026-05-16"
links:
  - "integration/environments/dev.md"
  - "integration/environments/test.md"
  - "integration/environments/staging.md"
  - "release/rollout-plan.md"
  - "release/rollback-plan.md"
  - "release/checklist.md"
---

# 一期运行时输入清单

说明：
- 本文件只收集“文档结构已完整，但需要在真实环境/真实发布时回填”的运行时信息。
- 这些内容不属于文档缺失，只属于执行阶段输入。

## 1. Dev / Test / Staging

| 项目 | Dev | Test | Staging |
|---|---|---|---|
| HTTP Base URL | 待回填 | 待回填 | 待回填 |
| WebSocket URL | 待回填 | 待回填 | 待回填 |
| Swagger UI | 待回填 | 待回填 | 待回填 |
| App 测试账号获取方式 | 待回填 | 待回填 | 待回填 |
| 后台测试账号获取方式 | 待回填 | 待回填 | 待回填 |
| MySQL 连接信息 | 待回填 | 待回填 | 待回填 |
| Redis 连接信息 | 待回填 | 待回填 | 待回填 |
| RTC 开关/厂商配置 | `ZEGO + Mock` | 待回填 | 待回填 |
| 回滚联系人 | 不适用 | 不适用 | 待回填 |

## 2. 发布输入

| 项目 | 内容 |
|---|---|
| 发布日期 | 待回填 |
| 发布窗口（开始/结束） | 待回填 |
| 发布负责人 | 待回填 |
| 执行人 | 待回填 |
| 值班联系人 | 待回填 |
| 通知群/频道 | 待回填 |
| 回滚决策人 | 待回填 |
| 回滚执行人 | 待回填 |
| 触发记录 | 待回填 |

## 3. 说明

1. 这些值应由项目实际部署/实际发布填写。
2. 不建议写死到通用文档或示例中。
3. 若环境有差异，只在本表记录差异，不改主规格。
