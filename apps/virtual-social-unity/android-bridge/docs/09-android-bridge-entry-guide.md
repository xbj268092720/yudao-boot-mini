# 09 Android Bridge Entry Guide

## Purpose

Keep the Android bridge on one dispatch path instead of scattering plugin calls across feature modules.

## Core pieces

- `BridgeRegistry`
- `BridgeEntry`
- feature registrations:
  - `AuthBridgeRegistration`
  - `MediaBridgeRegistration`
  - `PayBridgeRegistration`

## Suggested startup flow

1. create a shared `BridgeRegistry`
2. register feature modules during bridge startup
3. build a single `BridgeEntry`
4. dispatch Unity requests through that single entry

## Initial reserved methods

- `auth.login.oneKey`
- `media.pickImage`
- `pay.weixin.start`

## Why this matters

- new bridge modules can be added without changing Unity call shape
- request tracing stays consistent
- feature teams do not each invent their own callback path
