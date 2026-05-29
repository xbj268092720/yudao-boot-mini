---
owner: ""
status: "Draft"
phase: "phase-01"
version: "v1.0"
last_updated: "2026-05-15"
links:
  - "来源: ../specs/SPEC-backend-client-contract.md"
---

# MADR-0101：一期 `/app-api/social/**` 不启用 API 加密

## Context

一期目标是尽快打通 App（Godot）与后端的 HTTP/WebSocket/RTC 主链路；当前项目的 API 加密主要面向通用 Web 接入，Godot 侧实现会显著拖慢一期效率。

## Decision

一期对 `/app-api/social/**` 配置 API 加密豁免，Godot 客户端不实现接口加解密。

## Consequences

- 正面影响：联调成本显著降低，一期能更快闭环。
- 负面影响/代价：需要在正式上线前复核移动端传输安全策略（签名、防重放、风控等）。

## Alternatives Considered

- Godot 侧实现加解密：成本高、风险高、拖慢一期。

