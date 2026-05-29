# Contracts

These JSON files are phase-1 contract snapshots for the first login chain.

They are intended for fast comparison across Unity, Android, and backend discussions.

## Included samples

- `phase1-auth-login-onekey-unity-request.json`
- `phase1-auth-login-onekey-android-callback.json`
- `phase1-auth-login-exchange-request.json`
- `phase1-auth-login-exchange-success-response.json`

## Usage

Use these files when:

- checking field names during implementation
- comparing mock payloads across layers
- verifying that `channel`, `sdkCode`, and `deviceId` did not drift
- confirming the expected login exchange success payload shape
- rendering the phase-1 login chain visualization in the browser prototype
