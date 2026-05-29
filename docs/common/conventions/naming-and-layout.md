# 命名与目录规范

## 目录主干

- `common/`：跨期通用规范、模板与基线
- `phase-XX/`：按期沉淀差异化内容（避免复制粘贴导致分叉）

## 每期目录（推荐）

- `backend-java/`：Java 后端
- `admin-web/`：运营后台 Web
- `app-godot/`：Godot App
- `integration/`：跨端契约、联调流程、环境说明
- `release/`：上线、回滚、已知问题

## 文件命名（建议）

`[Type]-[Topic].md`，其中：

- `MADR-xxxx-*.md`：架构决策（短文档，必须说明“为什么”）
- `SPEC-*.md`：OpenSpec-lite 规格（验收口径与跨端协作的最小事实源）
- `C4-*.md`：C4 相关说明（图可用 mermaid）

