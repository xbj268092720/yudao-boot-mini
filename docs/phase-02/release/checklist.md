---
owner: "Codex"
status: "Ready"
phase: "phase-02"
version: "v1.0"
last_updated: "2026-05-16"
links:
  - "../backend-java/api/"
  - "../integration/contracts/"
  - "../integration/flows/"
  - "../integration/environments/"
  - "rollout-plan.md"
  - "rollback-plan.md"
  - "known-issues.md"
---

# 二期发布检查清单

说明：发布前按“勾选制”执行；`[ ]` 未完成，`[x]` 已完成。结构已完整，执行结果需在真实发布前后回填。

## 1. 契约与联调

- [x] 二期主规格已冻结：`../integration/specs/SPEC-backend-client-contract.md`
- [x] 二期跨端口径已同步更新：`../integration/contracts/`
- [x] 核心流程文档与实现一致：`../integration/flows/`
- [ ] 核心联调链路验证通过：
  - [ ] 真实 RTC
  - [ ] 礼物目录
  - [ ] 送礼
  - [ ] 聊天审核
  - [ ] 房间干预
  - [ ] WebSocket 重连恢复

## 2. 环境与配置

- [x] `dev/test/staging` 联调模板与默认约定已完善：`../integration/environments/`
- [x] 二期开关默认值已确认（默认关闭，灰度开启）：`../runtime-inputs.md`
- [ ] RTC 密钥、配置、桥接版本已确认
- [ ] 日志未打印敏感信息（Token / 密钥）
- [ ] 仓库未提交敏感信息：`../../common/conventions/secrets.md`

## 3. 发布与回滚

- [ ] 发布计划已确认：`rollout-plan.md`
- [ ] 回滚方案已确认：`rollback-plan.md`
- [ ] 已知问题已登记并有临时规避：`known-issues.md`
- [ ] 发布通知渠道与联系人已确认

## 4. 验证结论（执行后回填）

| 检查项 | 结果（通过/不通过） | 备注 |
|---|---|---|
| 契约一致性 | `通过` | 二期主规格、contracts、flows 已形成冻结基线；OpenAPI 当前为草案骨架，需在开发迭代中同步细化字段 |
| 核心联调链路 | `待填写` | `待填写` |
| 环境与配置 | `部分通过` | 模板与默认开关已就绪；真实环境地址、RTC 密钥与桥接版本待回填 |
| 发布与回滚准备 | `待填写` | `待填写` |
