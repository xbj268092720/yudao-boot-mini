---
owner: "Codex"
status: "Draft"
phase: "phase-03"
version: "v1.0"
last_updated: "2026-05-17"
links:
  - "README.md"
  - "release/checklist.md"
  - "integration/environments/dev.md"
---

# 三期运行时输入清单

说明：

- 本文只收集三期执行时必须回填的信息。
- 三期支付为 Mock 主路径，真实支付参数不纳入本期。

## 1. 环境信息

| 项目 | dev | test | staging |
|---|---|---|---|
| App API 地址 | `http://127.0.0.1:48080`（本地默认） | `由测试环境网关分配` | `由预发环境网关分配` |
| WebSocket 地址 | `ws://127.0.0.1:48080/infra/ws`（本地默认） | `由测试环境网关分配` | `由预发环境网关分配` |
| Admin Web 地址 | `http://127.0.0.1:3000`（本地默认） | `由测试环境前端域名分配` | `由预发环境前端域名分配` |
| 管理后台账号获取方式 | `system 管理员初始化账号` | `测试环境统一账号池` | `预发环境发布群登记账号` |

## 2. Mock 支付信息

| 项目 | 值 |
|---|---|
| 支付提供方 | `mock` |
| Mock 回调入口 | `由后端负责人回填` |
| 回调签名策略 | `mock-sign-v1（仅测试）` |
| 测试订单号规则 | `由后端负责人回填` |
| 异常演练清单 | `成功/失败/超时/重复回调` |

## 3. 三期开关

| 开关 | 默认值 | 说明 |
|---|---|---|
| `social.payment.mock-enabled` | `true` | Mock 支付总开关 |
| `social.payment.real-enabled` | `false` | 真实支付开关（三期保持关闭） |
| `social.wallet.enabled` | `false` | 钱包与资产能力 |
| `social.mall.enabled` | `false` | 商城与履约能力 |
| `social.relationship.enabled` | `false` | 关系链能力 |
| `social.activity.enabled` | `false` | 活动中心能力 |

## 4. 发布信息

| 项目 | 值 |
|---|---|
| 发布窗口 | `由发布负责人在发布单中回填（日期+起止时间）` |
| 回滚负责人 | `由项目经理指定并在发布群公示` |
| App 验收负责人 | `由 App 负责人回填` |
| 后端验收负责人 | `由后端负责人回填` |
| 后台验收负责人 | `由前端/Admin 负责人回填` |
