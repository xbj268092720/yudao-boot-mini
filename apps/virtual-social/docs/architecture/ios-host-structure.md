# iOS Host Structure

```text
ios-host
├─ app
├─ native-bridge
│  └─ Sources
│     └─ VirtualSocialBridge
└─ README.md
```

Responsibilities:

- `app` is reserved for the future Xcode host project.
- `native-bridge` owns iOS system capability wrapping and callback normalization for the Godot app.
