# 04 Backend Boundary

## Main rule

Keep business ownership on Unity and service ownership on `yudao-boot-mini`.

Android native should not own business flows.

## Backend-owned capabilities

- account system
- token issuance and refresh strategy
- upload credential issuance
- payment order creation
- payment callback validation
- IM token issuance
- RTC temporary credentials
- real-name verification flow ticketing
- business domain APIs

## Unity-owned capabilities

- login state cache
- scene flow
- UI state
- interaction state
- client-side business orchestration
- bridge callback interpretation

## Android-owned capabilities

- SDK invocation
- permission handling
- activity lifecycle adaptation
- result callback to Unity
- WebView container
- media/file bridge

## API contract rule

Prefer this sequence:

1. Unity requests backend business intent
2. Backend returns signed parameters or temporary credential
3. Unity calls Android bridge with backend-returned parameters
4. Android invokes SDK
5. Android returns raw result to Unity
6. Unity reports final state back to backend if required

This keeps the backend authoritative and the native layer thin.

## First APIs to define

- login exchange API
- upload credential API
- payment pre-create API
- IM connect token API
- RTC join token API
- identity verify create/query API
