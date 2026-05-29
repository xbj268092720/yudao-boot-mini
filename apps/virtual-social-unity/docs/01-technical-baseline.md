# 01 Technical Baseline

## Locked baseline

Use the following initial technical baseline unless a later integration issue forces an upgrade:

- Unity: `2022.3.62f2c1`
- Scripting backend: `IL2CPP`
- .NET profile: Unity 2022 default runtime
- Android Gradle Plugin: `7.4.2`
- Gradle: compatible wrapper for AGP `7.4.2`
- JDK: `17`
- Android minSdk: `26`
- Android targetSdk: `36`
- Android compileSdk: `36`
- CPU ABI: `arm64-v8a` first, `armeabi-v7a` optional only if business requires it

## Unity-side package baseline

- Framework: `UnityGameFramework`
- Resource hot update: `YooAsset`
- Code hotfix: `HybridCLR`
- Async: `UniTask`
- Serialization: `JSON` first, `Protobuf` only for high-frequency domains
- WebSocket: keep optional until IM/RTC realtime scene requires it

## Android-side baseline

- Language: `Kotlin` preferred, `Java` acceptable for compatibility wrappers
- Form: modular bridge project outputting one business `AAR`
- Main capabilities: login, payment, album, permission, WebView, push, upload
- Core rule: no business logic in Android native layer

## Backend baseline

- Base repo: `yudao-boot-mini`
- API style: REST JSON first
- Auth: token-based session
- Upload: STS or signed upload credential flow
- Payment: backend-owned order creation and callback validation

## First-week output

These items should be created first:

- Unity empty project with target Unity version
- Android bridge shell project
- backend API mock document
- version lock file or project setup note
