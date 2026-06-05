# 场景设计文档

本目录存放虚拟社交 App 的场景级产品文档。

设计原则：

- 每个场景独立成文，便于单独评审、美术出图、玩法拆分与后端配置对齐。
- 文档描述与效果图要求对应，但不把玩法逻辑绑定到单一镜头或单张图。
- 所有场景均以手机端为第一优先级：单手操作、短路径进入、低理解成本、强焦点、强反馈。
- 场景中的广场、房间、装饰、家具、家电、灯具、软装、柜体、互动装置等，统一参考现实豪华配置，再做轻科技化和 3D 社交化改造。

场景列表：

- [登录入口广场](./login-entry-plaza/product-brief.md)
- [主世界广场](./main-world-plaza/product-brief.md)
- [缘分广场](./fate-square/product-brief.md)
- [20 人社交语音房](./social-room-20/product-brief.md)
- [CP 双人房](./cp-room/product-brief.md)
- [酒吧房](./bar-room/product-brief.md)
- [个人小屋](./personal-house/product-brief.md)

每个场景文件夹统一包含：

- `product-brief.md`
  作用：给人和产品方案评审看，描述定位、手机端原则、豪华配置参考和玩法。
- `ai-scene-spec.md`
  作用：给 AI 和 Godot MCP Pro 看，用于直接指导 Godot 场景编码与场景搭建。
