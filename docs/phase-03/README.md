---
owner: "Codex"
status: "Draft"
phase: "phase-03"
version: "v1.0"
last_updated: "2026-05-17"
links:
  - "feature-tracker.md"
  - "execution-plan.md"
  - "runtime-inputs.md"
  - "completeness-review-2026-05-17.md"
---

# phase-03（三期）

这里存放三期差异化文档；跨期基线与规范继续沿用 `common/`。

## 项目背景

三期按“竞品导向 + 可落地开发”推进，核心是把二期的联调能力升级为可运营、可审计、可增长的业务闭环。

三期固定约束：

1. 支付路径采用 `Mock` 主路径。
2. 可建设完整货币体系和交易闭环。
3. 不接真实第三方支付与真实提现清结算。

## 入口

- 三期功能清单与进度看板：`phase-03/feature-tracker.md`
- 三期可执行任务拆解：`phase-03/execution-plan.md`
- 三期运行时输入：`phase-03/runtime-inputs.md`
- 三期完整度检查：`phase-03/completeness-review-2026-05-17.md`

## 文档结构

1. `backend-java/`：后端方案、API、ADR
2. `app-godot/`：App 方案、设计与 ADR
3. `admin-web/`：后台页面规格
4. `integration/`：跨端契约、流程、环境与联调规格
5. `release/`：发布、回滚、已知问题、检查清单

## 当前结论

三期文档骨架已按一期/二期框架补齐，可直接进入模块设计细化、接口回填与开发执行。
