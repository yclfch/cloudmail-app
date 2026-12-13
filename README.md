# Cloud Mail Android Client

This repository contains only the Android client and its GitHub Actions APK build workflows.

## Contents
- `android/`: native Android application (Kotlin + Jetpack Compose)
- `.github/workflows/android-apk.yml`: debug APK build
- `.github/workflows/android-release.yml`: signed release APK workflow

## Explicitly excluded
Cloudflare Worker source, web administration frontend, KV/D1 bindings, database migrations, deployment scripts, and all other server-side application code are not included.

## Build
Open GitHub Actions and run **Build Cloud Mail Android APK** (`android-apk.yml`).
