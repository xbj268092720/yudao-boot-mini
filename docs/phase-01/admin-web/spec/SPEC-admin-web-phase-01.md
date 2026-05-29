---
owner: "Codex"
status: "Ready"
phase: "phase-01"
version: "v0.1"
last_updated: "2026-05-16"
links:
  - "../../backend-java/api/openapi.yaml"
  - "../../integration/specs/SPEC-backend-client-contract.md"
  - "../README.md"
---

# SPEC：Admin Web 一期页面方案

## 1. 目标与范围

一期后台只覆盖“可配置测试房间”的最小运营闭环：

1. 空间模板管理
2. 房间模板管理
3. 房间实例管理

不做：

1. 聊天审核后台
2. 礼物流水与支付后台
3. 踢人、封禁、锁麦后台操作
4. 复杂报表与数据看板

## 2. 契约来源

当前页面契约以以下文档为准：

1. [openapi.yaml](C:/idea/workspace/xbj268092720/yudao-boot-mini/docs/phase-01/backend-java/api/openapi.yaml)
2. [SPEC-backend-client-contract.md](C:/idea/workspace/xbj268092720/yudao-boot-mini/docs/phase-01/integration/specs/SPEC-backend-client-contract.md)

说明：

1. 页面字段名可做前端展示友好化。
2. 接口字段结构以 OpenAPI 为准。
3. 一期如果 OpenAPI 与本页规格冲突，以 OpenAPI 为准，再同步回写本文档。

## 3. 菜单与权限

菜单建议：

| 菜单 | 路由 | 权限前缀 |
|---|---|---|
| 房间实例管理 | `/social/room` | `social:room:*` |
| 房间模板管理 | `/social/room-template` | `social:room-template:*` |
| 空间配置管理 | `/social/space-template` | `social:space-template:*` |

按钮权限建议：

| 操作 | 权限标识 |
|---|---|
| 房间查询 | `social:room:query` |
| 房间创建 | `social:room:create` |
| 房间更新 | `social:room:update` |
| 房间上下架 | `social:room:update-status` |
| 设置房主 | `social:room:set-owner` |
| 设置主持 | `social:room:set-host` |
| 房间模板查询 | `social:room-template:query` |
| 房间模板创建 | `social:room-template:create` |
| 房间模板更新 | `social:room-template:update` |
| 房间模板删除 | `social:room-template:delete` |
| 空间模板查询 | `social:space-template:query` |
| 空间模板创建 | `social:space-template:create` |
| 空间模板更新 | `social:space-template:update` |

## 4. 页面一：空间模板管理

### 4.1 页面目标

维护 Godot 场景资源与 3D 挂点配置，供房间模板和房间实例引用。

### 4.2 对应接口

| 操作 | 接口 |
|---|---|
| 分页 | `GET /admin-api/social/space-templates/page` |
| 新增 | `POST /admin-api/social/space-templates/create` |
| 编辑 | `PUT /admin-api/social/space-templates/update` |

### 4.3 列表字段

| 列名 | 字段 | 说明 |
|---|---|---|
| ID | `id` | 主键 |
| 空间名称 | `name` | 后台识别名 |
| 场景资源 ID | `resourceId` | Godot 场景资源标识 |
| 资源版本 | `resourceVersion` | 客户端缓存版本 |
| 状态 | `status` | 启用/禁用 |
| 创建时间 | `createTime` | 审计字段 |
| 更新时间 | `updateTime` | 审计字段 |

### 4.4 筛选项

| 筛选项 | 类型 | 说明 |
|---|---|---|
| 空间名称 | 输入框 | 支持模糊搜索 |
| 状态 | 下拉 | 启用/禁用 |

### 4.5 表单字段

| 字段 | 对应字段 | 必填 | 说明 |
|---|---|---|---|
| 空间名称 | `name` | 是 | 后台识别名称 |
| 场景资源 ID | `resourceId` | 是 | 客户端加载场景用 |
| 资源版本 | `resourceVersion` | 是 | 用于缓存更新 |
| 座位点配置 JSON | `seatLayoutJson` | 是 | 主持位/嘉宾位挂点 |
| 镜头配置 JSON | `cameraConfigJson` | 否 | 初始镜头参数 |
| 状态 | `status` | 是 | 启用/禁用 |

### 4.6 交互要求

1. `seatLayoutJson` 和 `cameraConfigJson` 使用大文本编辑器。
2. 提交前执行 JSON 格式校验。
3. 保存成功后回到列表并刷新。
4. 编辑不允许修改审计字段。

## 5. 页面二：房间模板管理

### 5.1 页面目标

维护语音房结构模板，确定麦位布局和默认空间模板。

### 5.2 对应接口

| 操作 | 接口 |
|---|---|
| 分页 | `GET /admin-api/social/room-templates/page` |
| 新增 | `POST /admin-api/social/room-templates/create` |
| 编辑 | `PUT /admin-api/social/room-templates/update` |
| 删除 | `DELETE /admin-api/social/room-templates/delete?id=` |

### 5.3 列表字段

| 列名 | 字段 | 说明 |
|---|---|---|
| ID | `id` | 主键 |
| 模板名称 | `name` | 后台识别名 |
| 主持位数量 | `hostSeatCount` | 一期固定建议 1 |
| 嘉宾位数量 | `guestSeatCount` | 一期固定建议 8 |
| 嘉宾点击即上 | `guestClickTake` | 是否允许点击即上 |
| 默认空间模板 ID | `defaultSpaceTemplateId` | 关联空间配置 |
| 状态 | `status` | 启用/禁用 |
| 更新时间 | `updateTime` | 审计字段 |

### 5.4 筛选项

| 筛选项 | 类型 | 说明 |
|---|---|---|
| 模板名称 | 输入框 | 支持模糊搜索 |
| 状态 | 下拉 | 启用/禁用 |

### 5.5 表单字段

| 字段 | 对应字段 | 必填 | 说明 |
|---|---|---|---|
| 模板名称 | `name` | 是 | 后台识别 |
| 主持位数量 | `hostSeatCount` | 是 | 一期默认 1 |
| 嘉宾位数量 | `guestSeatCount` | 是 | 一期默认 8 |
| 嘉宾点击即上 | `guestClickTake` | 是 | 布尔开关 |
| 默认空间模板 | `defaultSpaceTemplateId` | 是 | 关联空间模板 |
| 状态 | `status` | 是 | 启用/禁用 |

### 5.6 交互要求

1. `defaultSpaceTemplateId` 应为下拉选择，不建议手填。
2. 删除前需二次确认。
3. 已被房间实例引用的模板，后端若不允许删除，前端按业务错误提示，不做绕过。

## 6. 页面三：房间实例管理

### 6.1 页面目标

维护 App 真实可进入的测试房间，控制上下线、归属与主持信息。

### 6.2 对应接口

| 操作 | 接口 |
|---|---|
| 分页 | `GET /admin-api/social/rooms/page` |
| 新增 | `POST /admin-api/social/rooms/create` |
| 编辑 | `PUT /admin-api/social/rooms/update` |
| 上下线 | `PUT /admin-api/social/rooms/update-status?id=&status=` |
| 设置房主 | `PUT /admin-api/social/rooms/set-owner?id=&ownerUserId=` |
| 设置主持 | `PUT /admin-api/social/rooms/set-host?id=&hostUserId=` |

### 6.3 列表字段

| 列名 | 字段 | 说明 |
|---|---|---|
| ID | `id` | 主键 |
| 房间名称 | `roomName` | App 展示名称 |
| 封面 | `coverUrl` | App 房间封面 |
| 房主用户 ID | `ownerUserId` | 房间归属 |
| 主持用户 ID | `hostUserId` | 可为空 |
| 房间模板 ID | `roomTemplateId` | 关联模板 |
| 空间模板 ID | `spaceTemplateId` | 关联空间 |
| 状态 | `status` | 草稿/上架/暂停/关闭 |
| 推荐权重 | `recommendWeight` | 房间列表排序 |
| 更新时间 | `updateTime` | 审计字段 |

### 6.4 筛选项

| 筛选项 | 类型 | 说明 |
|---|---|---|
| 房间名称 | 输入框 | 支持模糊搜索 |
| 状态 | 下拉 | 草稿/上架/暂停/关闭 |
| 房主用户 ID | 输入框 | 精确匹配 |

### 6.5 表单字段

| 字段 | 对应字段 | 必填 | 说明 |
|---|---|---|---|
| 房间名称 | `roomName` | 是 | App 展示 |
| 房间封面 URL | `coverUrl` | 否 | 可先允许文本地址 |
| 房主用户 ID | `ownerUserId` | 是 | 房间归属 |
| 主持用户 ID | `hostUserId` | 否 | 允许为空 |
| 房间模板 | `roomTemplateId` | 是 | 下拉选择 |
| 空间模板 | `spaceTemplateId` | 是 | 下拉选择 |
| 状态 | `status` | 是 | 草稿/上架/暂停/关闭 |
| 推荐权重 | `recommendWeight` | 是 | 越大越靠前 |

### 6.6 列表操作

| 操作 | 说明 |
|---|---|
| 新增 | 打开新增表单 |
| 编辑 | 修改房间基础字段 |
| 上架/下架 | 调用 `update-status` |
| 设置房主 | 弹窗输入或选择用户 ID |
| 设置主持 | 弹窗输入或选择用户 ID，可清空 |

### 6.7 交互要求

1. 房间模板和空间模板建议以下拉选择展示名称，提交仍传 ID。
2. `recommendWeight` 必须限制为整数。
3. 房主和主持修改成功后刷新当前行。
4. 上下线操作使用显式确认。

## 7. 统一页面规则

### 7.1 状态展示

一期允许前端先用数值状态映射中文标签，但映射表必须统一维护，禁止每页各写一套。

### 7.2 错误处理

1. 业务错误按统一错误码提示。
2. 保存失败保留弹窗和输入内容。
3. 列表查询失败显示错误态和重试按钮。

### 7.3 空态

1. 无数据时显示空表态，不显示异常态。
2. 筛选无结果时保留当前筛选条件。

### 7.4 审计字段

`createTime`、`updateTime`、`creator`、`updater` 只展示，不允许前端编辑。

## 8. 一期验收标准

满足以下条件即可认为 Admin Web 一期规格对应能力可验收：

1. 三个页面都能分页查询。
2. 空间模板、房间模板、房间实例都能新增和编辑。
3. 房间模板支持删除。
4. 房间实例支持上下线。
5. 房间实例支持设置房主和主持。
6. 页面权限点与接口权限点可一一对应。

## 9. 后续扩展方向

二期再考虑：

1. 房管操作后台
2. 聊天审计后台
3. 礼物记录与流水后台
4. 房间在线数据看板
