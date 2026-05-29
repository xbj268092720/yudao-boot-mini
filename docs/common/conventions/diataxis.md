# Diátaxis 文档分类（写法与归类）

同一个主题的文档尽量拆成四类之一，避免“百科式大杂烩”：

- Tutorial：带你从 0 到 1 做出来（面向新手/上手）
- How-to：面向任务的步骤指南（排障、配置、发布）
- Reference：可查表的事实（接口、参数、枚举、错误码）
- Explanation：解释“为什么”（权衡、架构、设计理念）

本仓建议：

- `spec/` 多数属于 Reference + Explanation（少量场景属于 How-to）
- `ops/runbook.md` 属于 How-to
- `api/error-codes.md` 属于 Reference
- `adr/` 属于 Explanation（决策与取舍）

