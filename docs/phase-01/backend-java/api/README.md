# backend-java/api（一期）

这里存放“一期后端 HTTP API”的契约事实源。

- `openapi.yaml`：接口定义（路径、参数、响应、schema），用于对接与生成文档/代码
- `openapi.json`：同一份契约的 JSON 导出（方便 diff / 工具使用）

原则：

- 接口字段以 `openapi.yaml` 为准；SPEC/设计文档只引用，不再复制一份字段表。

验证（可选）：

- 使用 Redocly 校验结构：`npx @redocly/cli lint docs/phase-01/backend-java/api/openapi.yaml --config docs/phase-01/backend-java/api/redocly.yaml`
