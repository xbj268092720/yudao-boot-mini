# 24 Unity / Android / iOS / Backend Responsibility Matrix and Phase-1 Plan

Document version: `v0.1`
Confirmed at: `2026-05-29 16:30`
Requirement source: user request in Codex planning session
Owner: Codex draft
Target platforms: `Unity shared client + Android native bridge + iOS native bridge + yudao-boot-mini backend`
Output path: `C:\idea\workspace\xbj268092720\yudao-boot-mini\docs\virtual-social-unity\24-unity-ios-android-responsibility-matrix-and-phase1-plan.md`

---

## 0. Project precondition summary

### Confirmed facts

- The product direction is `heavy interaction / room / RTC / strong animation`.
- The current repo direction is `Unity-first`, not `H5-first` or `native-page-first`.
- Android bridge scaffolding already exists.
- iOS bridge is not scaffolded yet, but should follow the same protocol and ownership rules as Android.
- Backend authority stays in `yudao-boot-mini`.

### Risk, ambiguity, and conflict check

- No blocking conflict was found between the current docs and the user request.
- Vendor selection remains open for login, IM, RTC, payment, and real-name verification.
- This document is a planning draft, not a vendor lock decision.

### One-sentence essence

This project should keep `Unity` as the shared business runtime, add `iOS` as a peer thin native bridge to `Android`, and let the backend remain the authority for all trusted business conclusions.

---

## 1. Goal and scope

### Goal

Produce a project-specific draft that answers four things:

1. what code belongs to `Unity`, `Android`, `iOS`, and `Backend`
2. which bridge methods should exist first
3. which hot-update strategy is the most practical and mainstream for this project
4. how phase-1 should be refined into an executable implementation sequence

### In scope

- client responsibility split
- bridge method inventory
- iOS bridge addition strategy
- phase-1 backend API landing order
- hot-update recommendation
- verification plan and delivery boundary

### Out of scope

- vendor final selection
- store review checklist by vendor
- full phase-2 room and RTC implementation detail
- exact Objective-C / Swift / Kotlin bridge code

---

## 2. Architecture principles

### P1. Unity owns business and state

`Unity` should own:

- login flow orchestration
- session state
- startup flow
- UI state
- navigation
- room entry flow
- chat state and room UI state
- interpretation of native callback results

### P2. Android and iOS own capability invocation only

`Android` and `iOS` should own:

- SDK initialization
- permission request
- system capability invocation
- activity/view controller lifecycle adaptation
- callback normalization
- bridge callback delivery back to Unity

They should not own:

- login success conclusion
- payment success conclusion
- room business state
- business-level retry strategy
- user-facing flow branching

### P3. Backend owns trusted business conclusion

`Backend` should own:

- token issuance and refresh
- payment pre-create and callback verification
- upload credential issuance
- IM token issuance
- RTC temporary credential issuance
- real-name verification ticket creation and query
- risk control and audit decisions

### P4. One protocol, two native implementations

`Android` and `iOS` must use:

- the same `method` name
- the same `requestId` semantics
- the same request and callback JSON shape
- the same error code family
- the same trace field names

### P5. One capability, one facade, one callback entry

Keep:

- one Unity-side facade per capability
- one native service per capability
- one native callback entry into Unity

This prevents bridge sprawl and keeps shared code truly shared.

---

## 3. Responsibility matrix

| Capability / area | Unity shared layer | Android bridge | iOS bridge | Backend | Notes |
| --- | --- | --- | --- | --- | --- |
| App bootstrap | Build runtime graph, load config, decide startup route | Expose device info if needed | Expose device info if needed | Return bootstrap ping data | Unity owns startup state |
| Login shell | Input state, loading state, error state, jump to home | Invoke one-key / third-party SDK | Invoke one-key / third-party SDK | Exchange SDK credential into app session | Native returns raw credential only |
| Session | Cache token and profile snapshot, logout route | None except secure storage helper if needed | None except secure storage helper if needed | Issue and refresh token | Session authority stays server-side |
| Home shell | Aggregate visible data, tab state, presentation snapshot | None | None | Provide home APIs later | No native business here |
| Room entry | Room route, loading state, fallback UX | Permission and device readiness checks | Permission and device readiness checks | Issue room / RTC token | Room business stays in Unity |
| RTC | Engine orchestration in Unity, mute/camera/speaker state | Wrap vendor SDK if native plugin is required | Wrap vendor SDK if native plugin is required | Issue temp credentials, room rules | Pick one integration path early |
| IM | Message view state and conversation state | Native SDK init or push handoff if required | Native SDK init or push handoff if required | Issue IM token and sync data | Avoid splitting message logic across layers |
| Payment | Trigger pay request, show result state | Invoke Alipay / WeChat SDK | Invoke Alipay / WeChat SDK | Create order and verify callback | Native callback is not final business success |
| Upload | Select file intent, upload progress state | Album / camera / file picker, optional upload SDK | Album / camera / file picker, optional upload SDK | Issue upload credential or callback | Prefer direct-to-OSS via temp credential |
| WebView | Decide open scene and route | Open WebView container | Open WebView container | Provide URL or signed page params | Web page business still belongs to backend |
| Push | Consume registration result state | Register vendor push | Register APNs / vendor push | Bind registration id to user | Native owns registration only |
| Real-name verification | Flow orchestration and result display | Invoke SDK if native required | Invoke SDK if native required | Create ticket, query result, audit | Backend is the compliance authority |
| Hot update | Version compare, patch orchestration, fallback UX | None except native package version exposure | None except native package version exposure | Return package metadata | Keep native binary changes in full package releases |
| Runtime diagnostics | Aggregate app, bridge, resource, session view | Return device / sdk status | Return device / sdk status | Return environment flags | Helps cross-team debugging |

### Ownership rule to enforce in code review

When a new feature lands, ask one question first:

`Is this code deciding business truth, or merely invoking phone capability?`

- If it decides business truth, it belongs to `Unity` or `Backend`.
- If it invokes phone capability, it belongs to `Android` or `iOS`.

---

## 4. Bridge method inventory

### 4.1 Naming rules

- Method format: `<domain>.<action>.<name>`
- Example: `auth.login.oneKey`
- All requests carry `requestId`
- All callbacks return the same `requestId`
- All native callbacks go through one Unity object and one method

### 4.2 Phase-1 bridge methods

| Method | Trigger stage | Unity request payload | Android / iOS duty | Backend dependency | Native callback payload | Phase |
| --- | --- | --- | --- | --- | --- | --- |
| `app.getDeviceInfo` | bootstrap | `scene`, `traceSource` | collect platform/device/app version data | optional for logging | `platform`, `appVersion`, `osVersion`, `brand`, `model`, `deviceId` | P1 |
| `auth.login.oneKey` | login | `scene`, `traceSource`, optional mock fields | invoke one-key login SDK and normalize result | required for `login exchange` | `channel`, `sdkCode`, `deviceId` | P1 |
| `permission.request` | before media / rtc / push | `permissionType`, `scene` | request permission and return result | none | `permissionType`, `granted`, `deniedPermanently` | P1 |
| `webview.open` | activity / agreement / campaign page | `url`, `title`, `scene` | open WebView container | URL often comes from backend | `opened`, optional `pageId` | P1 optional |

### 4.3 Phase-1.5 bridge methods

| Method | Trigger stage | Unity request payload | Android / iOS duty | Backend dependency | Native callback payload | Phase |
| --- | --- | --- | --- | --- | --- | --- |
| `media.pickImage` | profile / post / feedback | `maxCount`, `scene` | open album and normalize selected file info | upload credential API later | `files[]` with local path or uri metadata | P1.5 |
| `media.takePhoto` | profile / verification / room cover | `scene` | open camera and normalize result | upload credential API later | `file` metadata | P1.5 |
| `upload.file` | after selection | `uploadPolicy`, `fileRef`, `scene` | optional native uploader if direct native upload is used | upload credential required | `fileKey`, `url`, `status` | P1.5 |
| `push.register` | startup after login or consent | `scene` | register push token | backend bind API later | `vendor`, `registrationId` | P1.5 |

### 4.4 Phase-2 bridge methods

| Method | Trigger stage | Unity request payload | Android / iOS duty | Backend dependency | Native callback payload | Phase |
| --- | --- | --- | --- | --- | --- | --- |
| `rtc.engine.prepare` | enter room | `roomId`, `scene`, `rtcConfig` | init native RTC SDK if required | RTC token required | `ready`, `engineVersion` | P2 |
| `rtc.room.join` | enter room | `roomId`, `userId`, `rtcToken` | join room via native SDK if required | RTC token required | `joined`, `channel`, `uid` | P2 |
| `rtc.room.leave` | leave room | `roomId` | leave room and release engine state | none | `left` | P2 |
| `pay.weixin.start` | pay | `orderNo`, `signedParams` | invoke WeChat Pay SDK | order pre-create required | `resultCode`, `rawResult` | P2 |
| `pay.alipay.start` | pay | `orderNo`, `signedOrder` | invoke Alipay SDK | order pre-create required | `resultCode`, `rawResult` | P2 |
| `identity.verify.start` | real-name | `ticketId`, `scene` | invoke identity verification SDK | verification ticket required | `status`, `rawResult` | P2 |

### 4.5 Recommended callback envelope

```json
{
  "requestId": "uuid",
  "method": "auth.login.oneKey",
  "success": true,
  "code": "0",
  "message": "ok",
  "payload": {}
}
```

### 4.6 Error code recommendation

- `0`: success
- `4xxxx`: native input or bridge protocol error
- `41xxx`: permission-related
- `42xxx`: SDK initialization or invocation error
- `43xxx`: user cancel
- `44xxx`: unsupported on current platform or device
- `45xxx`: timeout
- `5xxxx`: unexpected native exception

---

## 5. Phase-1 backend design

### 5.1 Java model design

Planned Java model changes in phase-1:

- Reuse or add `AppClientBootstrapPingRespVO`
- Reuse or add `AppClientFeatureFlagsRespVO`
- Reuse or add `AppClientAuthExchangeReqVO`
- Reuse or add `AppClientAuthExchangeRespVO`
- Reuse or add `AppClientDeviceInfoReqVO`
- Reuse profile response model such as `AppClientProfileRespVO`

Reference samples already exist in:

- `backend-integration/yudao-template/AppClientBootstrapPingRespVO.java`
- `backend-integration/yudao-template/AppClientFeatureFlagsRespVO.java`
- `backend-integration/yudao-template/AppClientAuthExchangeReqVO.java`
- `backend-integration/yudao-template/AppClientAuthExchangeRespVO.java`
- `backend-integration/yudao-template/AppClientDeviceInfoReqVO.java`
- `backend-integration/yudao-template/AppClientProfileRespVO.java`

Reasoning:

- phase-1 needs Java models for bootstrap and login exchange
- those models should remain app-client-facing DTO/VO only
- room, IM, RTC, wallet, and identity models should not enter phase-1

### 5.2 Interface design

Planned phase-1 interfaces:

1. `GET /app-api/client/bootstrap/ping`
2. `POST /app-api/client/auth/exchange`

Recommended ownership:

- Controller:
  - `AppClientBootstrapController`
  - `AppClientAuthController`
- Application service:
  - `ClientBootstrapAppService`
  - `ClientAuthAppService`

Request and response rules:

- `bootstrap ping` returns version gate, resource package version, review flag, and feature flags
- `login exchange` accepts `channel`, `sdkCode`, `deviceId`, and device info, then returns app session and profile snapshot

Exceptional response principles:

- invalid sdk credential
- risk blocked
- unsupported channel
- backend service unavailable

### 5.3 SQL section

No SQL change is recommended for the first phase by default.

Reason:

- `bootstrap ping` can be served from config or existing application settings
- `login exchange` should first reuse existing user, auth, and token infrastructure in `yudao-boot-mini`
- phase-1 should avoid introducing new tables unless the existing auth foundation is proven insufficient

Reopen SQL planning only if one of these becomes mandatory:

- a dedicated client device ledger table
- a new app-client account mapping table
- RTC/IM session persistence in the backend
- push registration persistence not covered by existing infrastructure

---

## 6. Recommended hot-update strategy

### 6.1 Recommended mainline

Keep the current direction:

- resource hot update: `YooAsset`
- managed business hotfix: `HybridCLR`
- native SDK and binary change: full package release

This is the most practical mainstream combination for Unity mobile projects in China that need:

- continuous asset updates
- frequent business shell fixes
- heavy interaction and scene content
- controlled separation between resource update and binary release

### 6.2 Why this fits this project

This project is not a pure static UI app. It has future room, RTC, and strong animation plans, which means:

- asset volume will grow
- scene content will change frequently
- some non-engine orchestration bugs will need fast patching
- native SDK changes will still require full package upgrade

`YooAsset + HybridCLR` fits that shape better than a resource-only strategy.

### 6.3 What each release lane should own

`YooAsset` should own:

- UI resource updates
- art, prefab, audio, and scene asset updates
- room scene content package updates
- home shell resource package updates

`HybridCLR` should own:

- non-security-sensitive C# business flow fixes
- presentation assembly fixes
- shell state orchestration fixes
- non-engine logic bugfixes

`Full package release` should own:

- Unity engine upgrade
- Android / iOS SDK binary changes
- bridge protocol breaking change
- permission model change
- payment SDK change
- any iOS-native or Android-native library replacement

### 6.4 Compliance and engineering constraints

- Never plan hot update for native binary replacement.
- Never treat payment result logic as a casual hotfix target without regression controls.
- Keep bridge protocol versioned once the first public build is released.
- Validate `HybridCLR` compatibility against your chosen Unity LTS, iOS build chain, and AOT restrictions before public rollout.

### 6.5 Versioning recommendation

- app version: `major.minor.patch`
- resource package version: `yyyy-MM-dd-build`
- bridge protocol version: `v1`, `v2`
- hotfix assembly version: internal incremental build number

### 6.6 Fallback if hotfix complexity is too high initially

If phase-1 schedule is tight, use this staged path:

1. phase-1: full package release + `YooAsset` only
2. phase-1.5: integrate `HybridCLR` after login and home shell are stable

This is a safe ramp if the team has no prior `HybridCLR` experience.

---

## 7. Refined phase-1 implementation plan

### 7.1 Phase-1 objective

Phase-1 is complete when:

1. Unity Editor can show login -> home flow
2. Android and iOS both have the same bridge protocol skeleton
3. one real backend API path replaces mock data
4. login exchange runs through `Unity -> native callback -> backend -> Unity state update`

### 7.2 Impacted modules

Unity:

- `Assets/Scripts/App/`
- `Assets/Scripts/Foundation/`
- `Assets/Scripts/Network/`
- `Assets/Scripts/Bridge/`
- `Assets/Scripts/Prototype/`
- `Assets/Scripts/UI/`

Android:

- `android-bridge/bridge-core`
- `android-bridge/bridge-auth`

iOS:

- new `ios-bridge/bridge-core`
- new `ios-bridge/bridge-auth`

Backend:

- future app-client controller and app service modules in `yudao-boot-mini`
- reuse existing auth and token foundation where possible

Docs and contracts:

- `C:\idea\workspace\xbj268092720\yudao-boot-mini\docs\virtual-social-unity\`
- `C:\idea\workspace\xbj268092720\yudao-boot-mini\apps\virtual-social-unity\contracts\`
- `C:\idea\workspace\xbj268092720\yudao-boot-mini\apps\virtual-social-unity\backend-integration\`

### 7.3 Task breakdown

#### Track A. Protocol freeze

- Freeze phase-1 request and callback envelope
- Freeze `auth.login.oneKey` request fields
- Freeze login exchange request and response fields
- Add iOS protocol mirror rules to docs

#### Track B. Unity runtime closure

- Replace more mock-only paths with protocol-driven callbacks
- Keep one visible startup shell only
- Make login success depend on backend exchange result, not mock state alone
- Preserve UI snapshot boundary

#### Track C. Android bridge

- Keep `bridge-core` as single entry
- Replace auth mock path with real SDK adapter when vendor is ready
- Keep callback shape stable during implementation

#### Track D. iOS bridge

- Create `bridge-core` with the same registry / entry / callback structure as Android
- Create `bridge-auth` first
- Keep method names and payload keys identical to Android

#### Track E. Backend phase-1 landing

- Land `bootstrap ping`
- Land `login exchange`
- Reuse existing user and token mechanisms
- Add logs that correlate by client trace id where available

#### Track F. Verification and tooling

- Extend preflight checklist to cover protocol and mock contract consistency
- Capture one sample trace for login
- Verify Unity Editor flow
- Verify Android mock callback in real Unity runtime
- Verify iOS mock callback path after skeleton lands

### 7.4 Recommended implementation order

1. Freeze phase-1 field and method names
2. Land backend `bootstrap ping`
3. Land backend `login exchange`
4. Make Unity login state consume real backend exchange
5. Keep Android bridge on mock callback but through the final protocol shape
6. Scaffold iOS bridge with the same protocol
7. Replace Android auth mock with a real SDK
8. Replace iOS auth mock with a real SDK

Why this order:

- backend truth lands before SDK complexity explodes
- Unity keeps a visible shell throughout
- iOS is added early enough to prevent Android-only drift

### 7.5 Code, config, test, and document changes

Code changes planned:

- Unity bridge and auth flow wiring
- Android auth adapter
- new iOS bridge skeleton
- backend bootstrap and login exchange endpoints

Config changes planned:

- client bootstrap config
- Android and iOS application identifiers
- SDK credentials and callback settings

Test and verification changes planned:

- protocol sample snapshots
- login chain verification checklist
- Unity Editor runtime verification

Document changes planned:

- responsibility matrix
- bridge method list
- iOS bridge bootstrap guide
- hot-update operation note

### 7.6 Risk and dependency list

Main dependencies:

- vendor SDK accounts
- Android package name and iOS bundle id
- login provider callback readiness
- backend auth reuse boundary

Main risks:

- Android and iOS protocol drift
- Unity mock flow bypassing backend truth
- late iOS start causing shared layer contamination
- hotfix stack added too early without team familiarity

Risk control:

- freeze bridge contract before real SDK coding
- keep room / RTC outside phase-1
- make iOS bridge skeleton a phase-1 item, not phase-2
- stage `HybridCLR` rollout if needed

### 7.7 Verification plan

Protocol verification:

- request and callback samples match docs and contract files
- Android and iOS method names are identical

Unity verification:

- login page visible in Editor
- backend exchange success moves to home
- failed exchange stays in login with visible error

Android verification:

- one-key login mock or real adapter returns callback into Unity runtime
- callback carries the original `requestId`

iOS verification:

- mock auth adapter returns callback into Unity runtime with the same payload shape as Android

Backend verification:

- `bootstrap ping` returns stable version and feature flag data
- `login exchange` can transform native credential into app token or a clear failure response

### 7.8 Delivery boundary

Phase-1 includes:

- Unity login and home shell with real backend exchange
- Android auth bridge path
- iOS auth bridge skeleton path
- hot-update strategy decision
- stable bridge contract for phase-2 expansion

Phase-1 excludes:

- full RTC room implementation
- payment production integration
- full IM feature implementation
- identity verification production integration

---

## 8. Immediate next-action list

1. Add `ios-bridge` folder skeleton with `bridge-core` and `bridge-auth`
2. Freeze the phase-1 bridge contract as a versioned document and sample JSON set
3. Implement `bootstrap ping` in `yudao-boot-mini`
4. Implement `login exchange` using existing auth and token infrastructure
5. Change Unity login success condition from mock jump to backend exchange result
6. Decide whether `HybridCLR` lands in phase-1 or phase-1.5

---

## 9. Final planning verdict

For this project, the correct strategy is:

- keep `Unity` as the main shared client
- keep `Android` and `iOS` as thin capability bridges
- keep `Backend` as the trusted authority
- use `YooAsset + HybridCLR + full package release` as the mainstream hot-update strategy, with `HybridCLR` allowed to slip to phase-1.5 if schedule or team experience is limited

This gives the project the highest chance of preserving interaction quality without turning Android and iOS into separate business clients.
