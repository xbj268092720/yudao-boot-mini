# 密钥与敏感信息（必须遵守）

## 1. 不要写进仓库

以下内容禁止提交到 Git：

- API Key（OpenAI/三方平台等）
- 数据库密码、Redis 密码
- 私钥、证书
- 生产环境地址与真实账号（如涉及合规）

## 2. 推荐做法

- 本地用 `application-local.yaml` + 环境变量覆盖
- 用示例值（`YOUR_API_KEY_HERE`）替代真实值
- 在 `release/checklist.md` 做“上线前扫描”项

