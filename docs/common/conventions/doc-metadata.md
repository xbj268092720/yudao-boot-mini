# 文档元信息头规范

所有“可执行/可评审”的文档（spec、设计、ADR、上线等）必须在开头包含以下元信息（建议用 YAML）：

```yaml
owner: "姓名/组"
status: "Draft|InReview|Approved|Deprecated"
phase: "common|phase-01|phase-02"
version: "v1.0"
last_updated: "2026-05-15"
links:
  - "需求/迭代号: XXX"
  - "PR: <url>"
```

最少字段：`owner`、`status`、`phase`、`last_updated`。

