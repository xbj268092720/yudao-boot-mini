---
owner: "Codex"
status: "Ready"
phase: "phase-01"
version: "v0.2"
last_updated: "2026-05-16"
links:
  - "../backend-java/api/openapi.yaml"
  - "../integration/contracts/"
  - "../integration/flows/"
  - "../integration/environments/"
  - "rollout-plan.md"
  - "rollback-plan.md"
  - "known-issues.md"
---

# 一期发布检查清单

说明：发布前按“勾选制”执行；`[ ]` 未完成，`[x]` 已完成。
说明：本文件结构已完整，勾选结果与结论表需在真实发布前后回填。

## 1. 契约与联调

- [x] `openapi.yaml` 已更新并与当前实现一致：`../backend-java/api/openapi.yaml`
- [x] 跨端口径已同步更新：`../integration/contracts/`
- [x] 核心流程文档与实现一致：`../integration/flows/`
- [ ] 核心联调链路验证通过：
  - [ ] 登录
  - [ ] 房间列表
  - [ ] 进房
  - [ ] 上麦/下麦
  - [ ] 聊天
  - [ ] RTC 参数获取（一期允许 Mock）
  - [ ] 后台模板与房间配置验证

## 2. 环境与配置

- [x] `dev/test/staging` 地址、账号获取方式已完善：`../integration/environments/`
- [ ] MySQL / Redis 依赖可用，服务启动无关键报错
- [x] 一期 API 加密豁免口径已确认（`/app-api/social/**`）
- [ ] 日志未打印敏感信息（Token / 密钥）
- [ ] 仓库未提交敏感信息（API Key / 密码 / 私钥）：`../../common/conventions/secrets.md`

## 3. 发布与回滚

- [ ] 发布计划已确认：`rollout-plan.md`
- [ ] 回滚方案已确认：`rollback-plan.md`
- [ ] 已知问题已登记并有临时规避：`known-issues.md`
- [ ] 发布通知渠道与联系人已确认
- [ ] 后台关键配置项已人工确认：
  - [ ] 空间模板可查询
  - [ ] 房间模板可查询/编辑
  - [ ] 房间实例可上下线、可设置房主/主持

## 4. 验证结论（执行后回填）

| 检查项 | 结果（通过/不通过） | 备注 |
|---|---|---|
| 契约一致性 | `通过` | `openapi.yaml` 已补齐 social 房间管理缺失接口，contracts/flows 已有一期口径文档 |
| 核心联调链路 | `不通过` | 本机完成代码与构建校验，但双端真机联调、ZEGO 实机链路尚未回填 |
| 环境与配置 | `不通过` | Maven compile 与 jar 打包通过；`local` 启动时 MySQL 返回 `Access denied for user 'root'@'10.50.50.209'`，运行态联通未通过 |
| 发布与回滚准备 | `通过` | rollout/rollback/known-issues 文档齐备，发布联系人与人工后台核验待真实发布前回填 |
