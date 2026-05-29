# OpenSpec-lite（最小规格文档）

目的：用一份短 `SPEC` 同时约束范围、验收口径、跨端协作点，防止需求漂移。

## 必填结构（最小）

1. 元信息头（见 `common/conventions/doc-metadata.md`）
2. Goals / Non-goals（必须写“哪些不做”）
3. Requirements（建议使用 RFC2119：MUST/SHOULD/MAY）
4. Scenarios（Given/When/Then 验收场景）
5. Interfaces（引用 OpenAPI/AsyncAPI/协议说明）
6. Compatibility & Migration（破坏性变更必须写迁移/回滚）

