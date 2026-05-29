---
owner: "Codex"
status: "Draft"
phase: "phase-02"
version: "v0.1"
last_updated: "2026-05-16"
links:
  - "来源: ../specs/SPEC-backend-client-contract.md"
---

# 跨端枚举口径（二期）

本文件用于沉淀“跨端必须一致”的枚举/状态口径，二期在一期基础上新增正式运营所需状态。

## 1. 用户类型

- `MEMBER`：移动端/客户端用户
- `ADMIN`：运营后台管理员

## 2. 房间状态

- `DRAFT`：草稿，仅后台可见
- `ONLINE`：上架，可进入
- `PAUSED`：暂停进入
- `CLOSED`：关闭，不可进入

## 3. 房间成员角色

- `OWNER`：房主
- `HOST`：主持
- `AUDIENCE`：听众
- `MODERATOR`：房管，二期后台干预预留

## 4. 麦位业务状态

- `EMPTY`：空位
- `OCCUPIED`：已占用
- `MUTED`：有用户但业务闭麦
- `LOCKED`：锁位，不允许普通用户上麦

## 5. 聊天审核状态

- `PENDING`：待审核
- `PASSED`：已通过
- `REJECTED`：已拒绝
- `SHIELDED`：已屏蔽

## 6. 礼物状态

- `ENABLED`：可发送
- `DISABLED`：不可发送

## 7. RTC 参数模式

- `mock=true`：Mock 参数，仅调试后备
- `mock=false`：真实参数，二期主路径

## 8. 离开原因

- `LEAVE`：主动离房
- `DISCONNECT_TIMEOUT`：断线超时
- `ROOM_CLOSED`：房间关闭
- `KICK_OUT`：被踢出
- `BANNED`：被封禁

## 9. 后台干预动作

- `CLOSE_ROOM`：关闭房间
- `KICK_USER`：踢出用户
- `LOCK_SEAT`：锁麦位
- `UNLOCK_SEAT`：解锁麦位
- `FORCE_MUTE`：强制闭麦

