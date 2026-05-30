# 03 Bootstrap Demo Plan

## Objective

Before connecting real SDKs, build a minimum chain that proves the architecture is workable.

## Demo path

1. Unity starts and initializes the base framework
2. Unity calls Android bridge with a fake login request
3. Android returns a mock auth result to Unity
4. Unity calls a `yudao-boot-mini` test endpoint
5. Backend returns a mock business response
6. Unity updates UI with the final result

## Phase-1 acceptance standard

The bootstrap demo is complete when:

- Unity can call Android bridge successfully
- Android can callback to Unity successfully
- Unity can call backend test API successfully
- the same `requestId` can be traced in Unity log and Android log
- the app flow completes on a real Android device

## Required placeholders

### Unity

- startup scene
- simple panel with buttons:
  - `Mock Native Login`
  - `Ping Backend`
  - `Run Full Demo`

### Android

- fake bridge implementation for:
  - one-key login
  - image picker
  - upload callback

### Backend

- `/app-api/client/bootstrap/ping`
- `/app-api/client/bootstrap/profile`

## Output artifacts

- Unity logs
- Android logs
- one short integration note
- one screen recording if available
