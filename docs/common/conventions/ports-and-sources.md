# 各端“事实来源”与边界

目标：任何人都能回答“以谁为准”。

## 后端（Java）

- 业务规则：`SPEC`（本仓 `OpenSpec-lite`）
- 接口契约：`OpenAPI`（`phase-XX/backend-java/api/`）
- 架构决策：`MADR`（`phase-XX/backend-java/adr/`）
- 架构表达：`C4`（`common/architecture/` 或 `phase-XX/backend-java/design/`）

## 后台（运营 Web）

- 页面与权限事实：`pages/`（Reference）
- 交互与流程：`spec/`（SPEC）与 `design/`
- 依赖接口：引用后端 OpenAPI（不要复制一份接口定义）

## App（Godot）

- 协议使用与网络策略：`design/networking.md` 或 SPEC
- 客户端状态机与场景结构：`design/`
- 依赖接口：引用后端 OpenAPI（不要复制一份接口定义）

## 跨端（Integration）

- 枚举/错误码/幂等/时间金额：`phase-XX/integration/contracts/`
- 端到端流程：`phase-XX/integration/flows/`

