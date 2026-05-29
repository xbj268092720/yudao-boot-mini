# CP手环赠送与关系建立流程图

## 流程图说明
本流程图展示用户互赠丘比特手环建立CP关系的完整交互过程，严格按照Java开发规范中的Mermaid流程图生成规则设计。

## 核心流程图

```mermaid
sequenceDiagram
    participant 用户A as 用户A
    participant 用户B as 用户B
    
    Note over 用户A, 用户B: ========== 前端角色区域 ==========
    
    participant 用户服务 as 用户服务@SpringBootApplication
    participant CP服务 as CP服务@SpringBootApplication
    participant 消息服务 as 消息服务@SpringBootApplication
    
    Note over 用户服务, 消息服务: ========== 后台服务实例区域 ==========

    Note over 用户A, 消息服务: CP手环赠送与关系建立完整流程

    %% 用户A进入房间查看CP状态
    用户A->>用户A: 进入房间，查看CP状态
    用户A->>CP服务: GET /api/cp/info
    Note right of CP服务: 核心处理逻辑：<br/>1. 查询用户CP关系状态<br/>2. 返回CP信息
    
    CP服务->>CP服务: 查询用户CP关系状态
    CP服务-->>用户A: 返回CP状态数据
    用户A->>用户A: 显示CP状态

    %% 用户A选择赠送丘比特手环
    用户A->>用户A: 点击送礼面板
    用户A->>用户服务: GET /api/gift/list
    Note right of 用户服务: 核心处理逻辑：<br/>1. 查询用户今日手环状态<br/>2. 返回礼物列表
    
    用户服务->>用户服务: 查询用户今日手环状态
    用户服务-->>用户A: 返回礼物列表(含手环状态)
    用户A->>用户A: 显示礼物列表(手环状态)

    %% 用户A赠送手环给用户B
    用户A->>用户A: 选择丘比特手环赠送给用户B
    用户A->>CP服务: POST /api/cp/bracelet/send
    Note right of 用户A: 请求参数：{receiverId: 用户B的ID, roomId: 房间ID}
    
    Note right of CP服务: 核心处理逻辑：<br/>1. 验证用户A今日手环状态<br/>2. 检查用户B是否已有CP关系<br/>3. 记录手环赠送记录<br/>4. 推送消息给用户B
    
    CP服务->>CP服务: 检查用户A今日手环状态
    CP服务->>CP服务: 检查用户B是否已有CP关系
    CP服务->>CP服务: 记录手环赠送记录
    
    CP服务->>消息服务: 推送手环赠送消息给用户B
    Note right of 消息服务: 消息内容：{type: "bracelet_send", content: "xxx向你赠送丘比特之环，是否回赠？"}
    
    CP服务-->>用户A: 返回赠送成功
    用户A->>用户A: 显示赠送成功

    %% 用户B收到手环赠送消息
    消息服务->>用户B: 推送手环赠送消息
    用户B->>用户B: 显示弹窗"xxx向你赠送丘比特之环，是否回赠？"

    %% 用户B选择回赠
    用户B->>用户B: 点击"免费回赠"
    用户B->>CP服务: POST /api/cp/bracelet/return
    Note right of 用户B: 请求参数：{senderId: 用户A的ID}
    
    Note right of CP服务: 核心处理逻辑：<br/>1. 验证用户B今日手环状态<br/>2. 建立CP关系<br/>3. 初始化亲密度为0<br/>4. 发送CP建立消息
    
    CP服务->>CP服务: 检查用户B今日手环状态
    CP服务->>CP服务: 建立CP关系
    Note right of CP服务: 数据库操作：<br/>1. 插入CP关系记录<br/>2. 设置亲密度为0<br/>3. 记录CP建立时间
    
    CP服务->>消息服务: 推送CP建立消息给双方
    Note right of 消息服务: 消息内容：{type: "cp_established", content: "您与xxx已结成情侣CP！"}
    
    CP服务-->>用户B: 返回回赠成功
    用户B->>用户B: 显示回赠成功

    %% 双方收到CP建立消息
    消息服务->>用户A: 推送CP建立消息
    用户A->>用户A: 显示"您与xxx已结成情侣CP！"
    
    消息服务->>用户B: 推送CP建立消息
    用户B->>用户B: 显示"您与xxx已结成情侣CP！"

    %% 用户B选择取消回赠的流程
    Note over 用户B, CP服务: 备选流程：用户B选择取消
    用户B->>用户B: 点击"取消"
    用户B->>CP服务: POST /api/cp/bracelet/cancel
    
    Note right of CP服务: 核心处理逻辑：<br/>1. 标记手环作废<br/>2. 返回取消成功
    
    CP服务->>CP服务: 标记手环作废
    CP服务-->>用户B: 返回取消成功
    用户B->>用户B: 关闭弹窗
```

## 关键处理逻辑说明

### 后台服务实例核心处理逻辑

#### 实例2 (CP服务实例1) 核心处理逻辑：
1. **手环赠送验证**：
   - 检查用户今日手环状态（是否已送出）
   - 验证接收方是否已有CP关系
   - 记录手环赠送记录

2. **CP关系建立**：
   - 验证双方手环状态
   - 建立CP关系记录
   - 初始化亲密度为0
   - 记录CP建立时间

3. **消息推送**：
   - 推送手环赠送消息
   - 推送CP建立消息
   - 处理消息队列异常

### 数据库操作说明

1. **手环状态检查**：查询用户当日手环赠送记录
2. **CP关系查询**：检查用户是否已有CP关系
3. **手环记录插入**：记录手环赠送信息
4. **CP关系建立**：插入CP关系记录，初始化亲密度

### 异常处理

1. **用户今日已送出手环**：返回错误信息，前端置灰按钮
2. **接收方已有CP关系**：提示用户，不允许建立新关系
3. **网络异常**：重试机制，记录失败日志
4. **数据库异常**：事务回滚，返回错误信息

## 接口设计

### 手环赠送接口
```
POST /api/cp/bracelet/send
Request: {
    "receiverId": 123,
    "roomId": 456
}
Response: {
    "code": 200,
    "message": "赠送成功",
    "data": null
}
```

### 手环回赠接口
```
POST /api/cp/bracelet/return
Request: {
    "senderId": 123
}
Response: {
    "code": 200,
    "message": "回赠成功",
    "data": null
}
```

### 手环取消接口
```
POST /api/cp/bracelet/cancel
Request: {
    "senderId": 123
}
Response: {
    "code": 200,
    "message": "取消成功",
    "data": null
}
```

## 消息推送类型

### 手环赠送消息
```json
{
    "type": "bracelet_send",
    "content": "xxx向你赠送丘比特之环，是否回赠？",
    "senderId": 123,
    "senderNickName": "用户昵称",
    "timestamp": 1640995200000
}
```

### CP建立消息
```json
{
    "type": "cp_established",
    "content": "您与xxx已结成情侣CP！",
    "cpId": 123,
    "cpNickName": "CP昵称",
    "timestamp": 1640995200000
}
```
