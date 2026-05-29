# MINO APK Reverse Engineering Reference

This directory contains the decompiled output and extracted reference files from:

`F:\xwechat_files\wxid_29cvirsgad6922_ba0e\msg\file\2026-05\base.apk`

## Structure

- `sources/`
  Decompiled Java sources produced by `jadx`.
- `resources/`
  Decompiled Android resources, manifest, assets, and Unity resource files.
- `extract/`
  Selected extracted files for quick inspection, including Unity metadata and package catalog files.

## Basic facts

- Package: `com.gyxc.mino`
- App name: `MINO`
- Version: `1.0.5` (`versionCode=57`)
- Unity: `2022.3.62f2c1`
- Build mode: `IL2CPP`

## Notes

- This is not the original source project.
- Android Java layer is mostly recoverable and suitable for reference.
- Core game logic is mainly inside Unity IL2CPP output and asset bundles, so it cannot be fully restored as original C# source.
- `jadx` completed with some decompilation errors, which is normal for mixed and obfuscated APKs.

## Size

- Source files: about `1603`
- Resource files: about `8282`
- Total copied files: about `9896`

Use this directory as a development reference, especially for:

- Android entry flow
- Native SDK integrations
- Unity-to-Android bridge methods
- Resource naming and package structure
