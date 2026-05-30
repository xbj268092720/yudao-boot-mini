# 21 Phase-1 Status Checklist

## Purpose

Keep one short status page that answers two questions quickly:

1. what is already in place
2. what still needs real verification

## Current status

### Ready now

- browser prototype login and home shell
- browser prototype login-chain visualization
- mobile-style layout reference
- Unity UI Toolkit shell files
- Unity mock login and mock native login entry
- Unity bridge callback bus scaffold
- Android `auth.login.oneKey` mock registration and handler
- backend phase-1 API detail
- backend yudao-style naming and Java sample files
- contract sample JSON files for the first login chain
- local static preflight script

### Not yet verified in runtime

- Unity Editor project compile
- Unity generated bootstrap scene
- Unity PlayMode login -> home flow
- Unity PlayMode mock native login flow
- Android host real callback into Unity runtime
- backend real `bootstrap ping`
- backend real `login exchange`

## Fast evidence map

### Visible now

- browser preview: `http://127.0.0.1:51731/`
- browser source: `prototype/`

### Static checks

- script: `../../apps/virtual-social-unity/tools/preflight-check.ps1`
- assembly map: `../../apps/virtual-social-unity/unity-client/docs/19-unity-assembly-dependency-map.md`

### Contract alignment

- `20-phase1-field-alignment-matrix.md`
- `contracts/`

## Next verification sequence

1. run `../../apps/virtual-social-unity/tools/preflight-check.ps1`
2. open `unity-client/` in Unity `2022.3.62f2c1`
3. run `Virtual Social/Generate Bootstrap Scene`
4. enter PlayMode
5. verify `Enter Lobby`
6. verify `Mock Native Login`
7. verify `Home`, `Messages`, `Rooms`, `Profile`

## Completion boundary for phase-1

This phase should be considered truly verified only after:

- Unity runtime flow is seen inside the Editor
- one backend endpoint replaces one mock
- one Android bridge callback path is exercised through the real Unity runtime
