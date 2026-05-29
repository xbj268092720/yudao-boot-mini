# docs 文档索引（新人友好版）

这里是本仓所有文档的“唯一入口”。我们采用 **文档即代码（Docs as Code）**：文档与代码同仓、同评审、同追溯，避免“口头同步”和“私聊文档”导致的信息漂移。

如果你第一次看到这些文件夹不知道干嘛的——看完本 README 就能知道：

- 每个目录放什么、用来解决什么问题
- 同一件事应该写到哪里（以谁为准）
- 一次需求/迭代从 SPEC → 实现 → 上线，文档如何跟着走

## 最省事组合（是什么）

我们把文档体系压缩成 5 个“最小可用积木”，每个积木只解决一类问题：

- `OpenSpec-lite`（SPEC）：**写清“做什么/不做什么/怎么验收/跨端协作点”**
- `OpenAPI/AsyncAPI`（契约事实源）：**接口与消息的“以文件为准”**
- `MADR`（决策记录）：**写清“为什么这么做/为什么不选别的”**
- `C4`（架构表达）：**用统一语言画图（Context/Container/Component）**
- `Diátaxis`（写法分类）：**把文档分成 Tutorial/How-to/Reference/Explanation，避免大杂烩**

相关规范与模板：

- `common/conventions/`
- `common/templates/`

## 目录结构（怎么找）

### 1) `common/`：跨期通用

放“跨期都成立”的东西：规范、模板、已采纳的架构基线。

- 架构基线（跨期）：`common/architecture/overview.md`
- 规范：`common/conventions/`
- 模板：`common/templates/`

### 2) `phase-01/`（以及未来的 `phase-02/`）：按期沉淀差异

每一期只放本期的差异化文档，避免复制一期文档到二期形成分叉。

- 一期入口：`phase-01/README.md`
- 后端：`phase-01/backend-java/`
- 后台 Web：`phase-01/admin-web/`
- App（Godot）：`phase-01/app-godot/`
- 跨端联调与共同口径：`phase-01/integration/`
- 上线发布：`phase-01/release/`

### 3) `竞品项目/`：竞品研究（不影响交付）

这部分是资料库，不参与“以谁为准”的研发契约；建议不要在这里写一期/二期的协作文档。

### 4) 根目录的产品分析文档

目前仍在 docs 根目录（后续如需也可移入 `common/product/`）：

- `产品方向总结.md`
- `产品核心分析.MD`

## 工作原理（一次迭代怎么走）

把一次需求/迭代当成一个闭环，文档顺序通常是：

1. 写 `SPEC`（OpenSpec-lite）
   - 目标：对齐范围、验收口径、跨端协作点
   - 位置：优先放在 `phase-XX/integration/specs/`（跨端）或对应端的 `phase-XX/<port>/spec/`
2. 如果需要“做重大取舍/推翻旧方案”，写 `MADR`
   - 目标：记录“为什么这样做”，未来二期回看不纠结
   - 位置：`phase-XX/**/adr/`
3. 契约落到“事实源文件”
   - HTTP：`OpenAPI` 文件（建议放 `phase-XX/backend-java/api/`）
   - 事件/消息（如有）：`AsyncAPI` 文件
4. 实现与联调
   - 跨端统一口径（枚举/错误码/幂等/时间金额）：`phase-XX/integration/contracts/`
   - 端到端流程（泳道/时序）：`phase-XX/integration/flows/`
5. 上线与回滚
   - `phase-XX/release/` 存放检查清单、发布计划、回滚方案

## 以谁为准（最容易踩坑的点）

- “接口是什么、字段是什么”：以 `OpenAPI/AsyncAPI` 为准；文档只做补充解释，不复制一份接口定义。
- “需求到底要不要做、怎么验收”：以 `SPEC` 为准。
- “为什么要这样设计”：以 `MADR` 为准。
- “跨端口径（枚举/错误码/幂等/时间金额）”：以 `phase-XX/integration/contracts/` 为准。

更完整的“事实来源与边界”见：`common/conventions/ports-and-sources.md`。

## 一期现状（已落地）

- 一期 OpenAPI（导出的契约文件）：`phase-01/backend-java/api/openapi.yaml`

## 改动门槛（最低规则）

- 任何影响跨端协作的改动（接口/状态枚举/错误码/幂等/时间金额）必须同步更新 `phase-XX/integration/`。
- 任何推翻已采纳方案的改动必须新增 `MADR`（短也可以，但必须写清“为什么”）。
