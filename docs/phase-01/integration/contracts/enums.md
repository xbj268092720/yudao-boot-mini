---
owner: "Codex"
status: "Ready"
phase: "phase-01"
version: "v0.2"
last_updated: "2026-05-16"
links:
  - "来源: ../specs/SPEC-backend-client-contract.md"
  - "../../backend-java/api/openapi.yaml"
---

# 跨端枚举口径（一期）

本文件用于沉淀“跨端必须一致”的枚举/状态口径，避免 App/Web/后端各写一份。

## 1. 用户类型

- `MEMBER`：移动端/客户端用户（一期业务用户）
- `ADMIN`：运营后台管理员

## 2. 房间与麦位（一期最小闭环）

一期建议以“房间是否可进入”“麦位是否可占用”为最小口径；更复杂的状态（比如房间玩法、付费状态）留到二期扩展。

### 2.1 房间状态

- `DRAFT`：草稿，仅后台可见
- `ONLINE`：上架，可进入
- `PAUSED`：暂停进入
- `CLOSED`：关闭，不可进入

### 2.2 房间可进入性（客户端判断）

- `ENTERABLE`：可进入，对应 `ONLINE`
- `NOT_ENTERABLE`：不可进入，对应 `DRAFT/PAUSED/CLOSED`

### 2.3 房间成员角色

- `OWNER`：房主
- `HOST`：主持
- `AUDIENCE`：听众

### 2.4 房间成员在线状态

- `ONLINE`：当前在线
- `OFFLINE`：已离开或断开

### 2.5 麦位占用状态（客户端展示）

- `FREE`：空闲
- `OCCUPIED`：已被占用

### 2.6 麦位业务状态

- `EMPTY`：空位
- `OCCUPIED`：有用户
- `MUTED`：有用户但业务闭麦
- `LOCKED`：锁定位，一期预留

### 2.7 麦位类型

- `HOST`：主持位
- `GUEST`：嘉宾位

### 2.8 麦位静音状态（客户端展示）

- `MUTED`：静音
- `UNMUTED`：非静音

### 2.9 空间模板/房间模板状态

- `ENABLED`：启用
- `DISABLED`：禁用

### 2.10 RTC 供应商

- `ZEGO`：一期当前实现

### 2.11 RTC 参数模式

- `mock=true`：Mock 参数
- `mock=false`：真实参数

### 2.12 性别

- `0`：未知
- `1`：男
- `2`：女

> 注：以上 2.x 枚举为“跨端口径”，具体字段名以 `openapi.yaml` 为准。

## 3. 离开原因（leftReason）

用于 `social_member_left` 等事件，客户端依据该值决定提示文案与退场动作。

- `LEAVE`：主动离房
- `DISCONNECT_TIMEOUT`：断线超时
- `ROOM_CLOSED`：房间关闭
- `KICK_OUT`：被踢出
- `BANNED`：被封禁（房间维度或账号维度的“强制退场”）

## 4. 建议映射规则

### 4.1 Admin Web 状态映射

| 对象 | 原始字段 | 展示文案 |
|---|---|---|
| 空间模板 | `status=1` | 启用 |
| 空间模板 | `status=0` | 禁用 |
| 房间模板 | `status=1` | 启用 |
| 房间模板 | `status=0` | 禁用 |
| 房间实例 | `DRAFT` | 草稿 |
| 房间实例 | `ONLINE` | 上架 |
| 房间实例 | `PAUSED` | 暂停 |
| 房间实例 | `CLOSED` | 关闭 |

### 4.2 App 房态映射

| 字段 | 值 | 动作 |
|---|---|---|
| `roomStatus` | `ONLINE` | 允许进入 |
| `roomStatus` | `DRAFT/PAUSED/CLOSED` | 拒绝进入并提示 |
| `leftReason` | `LEAVE` | 静默回大厅 |
| `leftReason` | `DISCONNECT_TIMEOUT` | 提示断线恢复失败 |
| `leftReason` | `ROOM_CLOSED` | 提示房间关闭 |
| `leftReason` | `KICK_OUT` | 提示被请离房间 |
| `leftReason` | `BANNED` | 提示无权限继续停留 |
