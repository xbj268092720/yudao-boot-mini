# Android Host Structure

```text
android-host
├─ app
│  └─ src/main
│     ├─ AndroidManifest.xml
│     └─ java/com/virtualsocial/host
├─ native-bridge-aar
│  └─ src/main
│     ├─ AndroidManifest.xml
│     └─ java/com/virtualsocial/bridge
├─ build.gradle
├─ settings.gradle
└─ gradle.properties
```

Responsibilities:

- `app` is the Android host shell that embeds the Godot export output.
- `native-bridge-aar` owns system capability dispatch, SDK initialization, JNI bridge entry, and callback standardization.
