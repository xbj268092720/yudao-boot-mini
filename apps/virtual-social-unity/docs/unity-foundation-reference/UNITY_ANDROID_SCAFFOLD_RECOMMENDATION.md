# Unity + Android Bridge Skeleton Recommendation

## Context

Target architecture:

- Unity is the main business frontend and carries core UI, 3D interaction, login state, hot update, network wrapper, and UI framework.
- Android native layer is only a bridge and exposes system capabilities such as login, payment, album, permission, WebView, push, and file upload.
- IM, RTC, payment, and real-name verification all use mature third-party SDKs.
- Unity and Android communicate through native plugins with bidirectional callbacks.
- Backend uses `yudao-boot-mini` as the base.

## Recommendation

### Recommended mainline

Use this combination as the primary skeleton:

- `UnityGameFramework` as the application framework
- `YooAsset` for resource management and hot update
- `HybridCLR` for hotfix code
- `UniTask` for async flow
- custom Android `AAR` plugin layer for bridge capability exposure

This is the best fit for your split because:

- `UnityGameFramework` gives a mature module-oriented base for procedure flow, UI, config, eventing, object pool, networking, and runtime management.
- `YooAsset` is strong at package versioning, remote update, rollback, multi-package delivery, and large-asset deployment.
- `HybridCLR` is a practical hotfix path when Unity remains the business主体 and Android stays thin.
- A custom `AAR` bridge keeps Android native responsibilities narrow and prevents business logic from leaking into the native side.

### Lightweight alternative

If you want a smaller and easier-to-own Unity base, use:

- `QFramework`
- `YooAsset`
- `HybridCLR`
- `UniTask`

This is more suitable when:

- your app interaction is heavier than gameplay complexity
- the team wants lower framework ceremony
- you prefer to define your own module boundaries instead of adopting a heavier lifecycle framework

The tradeoff is that you will need to build more conventions yourself around startup flow, hotfix loading order, UI layering, and feature modularization.

### Not recommended as the main skeleton

Do not use `ET` as the main foundation for this project unless you also want to adopt its server-side worldview.

Reason:

- `ET` is strong, but it is opinionated around its own client-server architecture.
- Your server base is already `yudao-boot-mini`, so pulling in `ET` usually creates architectural overlap instead of leverage.
- For your scenario, it adds more migration and alignment cost than value.

## Android bridge recommendation

Do not look for a single "full-stack Android bridge skeleton" to own all native capabilities. For your case, the better pattern is:

- one internal bridge SDK module, published as an Android `AAR`
- capability-oriented bridge APIs such as `AuthBridge`, `PayBridge`, `MediaBridge`, `WebViewBridge`, `PushBridge`, `UploadBridge`
- one Unity-side C# facade per capability
- all calls serialized as JSON request/response DTOs
- all callbacks routed through a single Unity entry object, for example `NativeBridgeDispatcher`

Suggested call pattern:

1. Unity C# calls Android with `AndroidJavaObject` / `AndroidJavaClass`
2. Android executes native SDK logic
3. Android returns result to Unity with `UnityPlayer.UnitySendMessage`
4. Unity dispatcher converts JSON into typed domain events

This keeps the native layer stable while Unity business keeps evolving.

## Suggested project assembly

### Unity side

- `Framework`
  - lifecycle, DI/service locator, event bus, startup procedures
- `HotUpdate`
  - YooAsset bootstrap, package versioning, patch download, rollback
- `Hotfix`
  - HybridCLR entry, metadata load, hotfix assembly bootstrap
- `Network`
  - HTTP client, token refresh, protobuf/json codecs, websocket wrapper
- `UI`
  - panel stack, modal management, common widgets
- `Domain`
  - user, room, IM, RTC, payment, identity verification
- `Bridge`
  - Android bridge facades and callback dispatcher

### Android side

- `unity-bridge-core`
  - bridge protocol, JSON codec, callback dispatcher, permission helpers
- `unity-bridge-auth`
  - one-click login / third-party login SDK wrappers
- `unity-bridge-pay`
  - WeChat / Alipay / Google Play wrapper
- `unity-bridge-media`
  - camera, gallery, crop, file choose, upload
- `unity-bridge-webview`
  - in-app H5 container and JS bridge if needed
- `unity-bridge-push`
  - vendor push wrapper

## How it fits `yudao-boot-mini`

This backend base is a good fit, but keep the boundary clean:

- `yudao-boot-mini` should provide account, tenant, permission, payment order, upload STS/token, IM token issuance, callback/webhook handling, and business APIs.
- Unity should own frontend session state, scene flow, interaction state, and business presentation.
- Android should never talk to business APIs directly unless the capability absolutely requires it. Even then, prefer returning raw SDK result to Unity, and let Unity call your backend.

That boundary helps avoid "two frontends" growing inside the same app.

## Practical open-source picks

- `yudaocode/yudao-boot-mini`
  - backend base
- `EllanJiang/UnityGameFramework`
  - main Unity framework candidate
- `tuyoogame/YooAsset`
  - resource and hot update
- `focus-creative-games/hybridclr_unity`
  - hotfix package
- `Cysharp/UniTask`
  - async flow
- `liangxiegame/QFramework`
  - lightweight alternative framework
- `yasirkula/UnityNativeGallery`
  - reusable gallery plugin reference
- `yasirkula/UnityNativeCamera`
  - reusable camera plugin reference
- `endel/NativeWebSocket`
  - websocket client option

## Final choice

If I were building this with `yudao-boot-mini` today, I would choose:

- Unity base: `UnityGameFramework`
- Hot update: `YooAsset`
- Hotfix: `HybridCLR`
- Async: `UniTask`
- Network protocol: HTTP JSON first, protobuf only for high-frequency message domains
- Native bridge: custom Android `AAR` plugin with JSON contracts
- Reusable native references: `UnityNativeGallery` and `UnityNativeCamera`

That combination is the most balanced in maturity, ownership cost, and compatibility with your backend-first plan.

## Sources

- `yudao-boot-mini`: https://github.com/yudaocode/yudao-boot-mini
- `UnityGameFramework`: https://github.com/EllanJiang/UnityGameFramework
- `YooAsset`: https://github.com/tuyoogame/YooAsset
- `HybridCLR`: https://github.com/focus-creative-games/hybridclr_unity
- `UniTask`: https://github.com/Cysharp/UniTask
- `QFramework`: https://github.com/liangxiegame/QFramework
- `ET`: https://github.com/egametang/ET
- `UnityNativeGallery`: https://github.com/yasirkula/UnityNativeGallery
- `UnityNativeCamera`: https://github.com/yasirkula/UnityNativeCamera
- `NativeWebSocket`: https://github.com/endel/NativeWebSocket
- Unity Android plugin docs: https://docs.unity3d.com/cn/2023.2/Manual/AndroidJavaSourcePlugins.html
- Unity `AndroidJavaObject` docs: https://docs.unity3d.com/cn/2020.3/ScriptReference/AndroidJavaObject.html
