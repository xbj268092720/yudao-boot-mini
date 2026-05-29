---
owner: "Codex"
status: "In Progress"
phase: "phase-01"
version: "v0.1"
last_updated: "2026-05-16"
links:
  - "feature-tracker.md"
  - "app-godot/spec/SPEC-app-phase-01.md"
  - "integration/specs/SPEC-backend-client-contract.md"
  - "release/checklist.md"
---

# 一期验收推进记录（2026-05-16）

## 1. 总体验收

| 条目 | 状态 | 说明 |
|---|---|---|
| 文档齐备 | 已完成 | phase-01 下规格与契约文档已存在 |
| 主链路可跑通 | 联调中 | 代码已覆盖，待真实环境双端联调回填 |
| 后台配置能力 | 已完成 | 三页、分页、权限点、菜单 SQL 已补齐 |
| 发布材料齐备 | 联调中 | checklist/rollout/rollback 已存在，勾选待回填 |

## 2. 后端验收

| 条目 | 状态 | 说明 |
|---|---|---|
| 后台配置接口 | 已完成 | room/room-template/space-template 已实现 |
| MEMBER Token | 已完成 | mock-login 生成 MEMBER token |
| 房间列表/进房/快照 | 已完成 | rooms + enter + snapshot 已实现 |
| 上麦/下麦/聊天/礼物 | 已完成 | seat/chat/gift 接口与事件已实现 |
| RTC 参数接口 | 已完成 | rtc/join-params 已实现（一期可 Mock） |
| OpenAPI 与实现一致 | 已完成 | 已补齐 admin 房间 `kick-out`、`close` 接口并通过 Maven compile |
| 离房状态清理 | 已完成 | leave 与 kick/close 均释放座位并发事件 |

## 3. App 验收

| 条目 | 状态 | 说明 |
|---|---|---|
| 登录->大厅->房间 | 已完成 | 已实现路由与服务编排 |
| 成员/麦位/聊天展示 | 已完成 | RoomState + RoomView + RoomScene 已覆盖 |
| HTTP + WS 接入清晰 | 已完成 | service/network 分层清晰 |
| RTC 桥接边界清晰 | 已完成 | RtcBridge + RtcService |
| Mock 路径可跑 | 已完成 | bridge mock 可 join/leave/mute |
| 真实 ZEGO 路径 | 待验证 | 需移动端环境联调 |

## 4. Admin Web 验收

| 条目 | 状态 | 说明 |
|---|---|---|
| 三页面分页查询 | 已完成 | 后端 pageNo/pageSize + 前端 Pagination 已接入 |
| 三类实体新增编辑 | 已完成 | room/room-template/space-template 页面已实现 |
| 房间模板删除 | 已完成 | delete 接口与按钮已实现 |
| 房间上下线 | 已完成 | update-status 接口与按钮已实现 |
| 设置房主/主持 | 已完成 | 接口+弹窗操作入口已实现并联到 API |
| 权限点一一对应 | 已完成 | 前端 `v-hasPermi`、后端 `@PreAuthorize`、SQL 菜单权限已一致 |

## 5. 联调验收

| 条目 | 状态 | 说明 |
|---|---|---|
| 双端成员可见变化 | 联调中 | 后端已补 member_joined，待双端实测 |
| 上麦广播可见 | 联调中 | 代码就绪，待实测 |
| 聊天广播可见 | 联调中 | 代码就绪，待实测 |
| 礼物事件可见 | 联调中 | App 已补发送与反馈，待双端实测 |
| 断线重连快照修正 | 联调中 | open 后拉快照已补，待弱网实测 |
| 关房事件退场 | 联调中 | room_closed + leave 已补，待实测 |

## 6. 当前阻塞

1. 当前环境无 Godot CLI，无法自动化跑 App 场景回归。
2. 移动端 ZEGO 真机联调未在本机完成（需设备与厂商参数）。
3. `local` 配置默认 MySQL 凭据启动失败：`Access denied for user 'root'@'10.50.50.209'`，导致无法完成运行态联通验证。
