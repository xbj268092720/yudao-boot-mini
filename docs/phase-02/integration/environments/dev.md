# dev（二期）

开发联调环境重点：

1. 优先打通真实 RTC 开关切换。
2. 优先验证礼物目录、送礼、聊天审核、房间干预四条链路。
3. 保留 Mock RTC 作为调试后备，但默认走真实路径。

默认约定（可直接用于本地联调）：

1. App API：`http://127.0.0.1:48080`
2. WebSocket：`ws://127.0.0.1:48080/infra/ws`
3. Admin Web：`http://127.0.0.1:3000`
4. 开关默认全部关闭：`social.rtc.real-enabled=false`、`social.gift.enabled=false`、`social.chat.audit-enabled=false`、`social.room.operation-enabled=false`

待回填：

1. dev 网关真实域名与端口
2. 测试账号与权限分配方式
3. RTC AppId 与密钥注入位置
4. 常见报错与排障手册链接
