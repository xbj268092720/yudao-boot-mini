# integration（一期）

这里存放跨端“共同事实来源”的摘要与联调约定：

- 契约（枚举、字段字典、错误码、幂等、时间金额口径）：`phase-01/integration/contracts/`
- 端到端流程（泳道/时序）：`phase-01/integration/flows/`
- 环境与联调步骤：`phase-01/integration/environments/`
- 规格（SPEC）：`phase-01/integration/specs/`
- 决策（MADR）：`phase-01/integration/adr/`
- 运行时输入：`phase-01/runtime-inputs.md`

推荐阅读顺序（联调排障）：

1. `phase-01/integration/flows/flow-websocket.md`
2. `phase-01/integration/flows/flow-room-enter.md`
3. `phase-01/integration/flows/flow-room-leave-and-recover.md`
4. `phase-01/integration/flows/flow-kick-ban.md`
5. `phase-01/integration/flows/flow-seat.md`
6. `phase-01/integration/flows/flow-chat.md`
7. `phase-01/integration/flows/flow-gift.md`
8. `phase-01/integration/flows/flow-rtc.md`
