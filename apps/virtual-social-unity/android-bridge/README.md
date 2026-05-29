# Android Bridge Project

This directory now contains the starter multi-module Android bridge skeleton for the Unity-first client.

## Modules

- `bridge-core`
- `bridge-auth`
- `bridge-media`
- `bridge-pay`

## Role

Android remains a bridge-only layer.

- expose system capabilities
- wrap third-party Android SDKs
- return normalized callback payloads to Unity

Do not place business state flow or backend orchestration logic in these modules.
