# Tools

## Preflight check

Run before opening Unity Editor if you want a quick static sanity pass:

```powershell
cd C:\idea\workspace\xbj268092720\yudao-boot-mini\apps\virtual-social-unity\tools
.\preflight-check.ps1
```

It checks:

- key Unity, prototype, docs, and backend files exist
- current `asmdef` references match the expected dependency map
- Unity UXML and browser HTML still contain the required binding ids and names
- prototype merged mock data contains the required phase-1 fields
- Android mock handler and backend API detail still use the expected phase-1 field names
- contract sample JSON files still carry the required phase-1 fields
- old bridge/auth result model location does not regress
