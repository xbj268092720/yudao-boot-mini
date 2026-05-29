# Prototype Preview

Open `index.html` in a browser to preview the current login and main-screen prototype.

This preview is frontend-only and does not call backend or native SDKs.

## Current visible flow

- login screen
- home dashboard
- messages tab
- rooms tab
- profile tab

All tab switches are pure frontend placeholders for the first Unity bootstrap scene.

## Mock data source

The browser prototype reads from `prototype/data/home-shell.json`.
The login chain visualization reads from `prototype/data/login-chain.json`.

To refresh this file from the current Unity mock assets and backend mock payloads, run:

```powershell
.\sync-mock-data.ps1
```

## Optional local preview server

Run:

```powershell
.\serve-prototype.ps1
```

This starts a small local HTTP server and opens the prototype in your default browser.
