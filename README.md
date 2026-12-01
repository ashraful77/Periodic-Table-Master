# Periodic Table Master

An Android learning app for school students and competitive-exam aspirants.

## Features (initial foundation)
- English and Bengali language-ready architecture
- Light and dark theme support
- Searchable periodic-table starter dataset
- Android 8.0 (API 26) and above
- Automated debug APK builds with GitHub Actions

## Tech stack
- Kotlin
- Jetpack Compose / Material 3
- Minimum SDK 26
- Compile SDK 36
- Java 17

## Build
Open this repository in GitHub Codespaces, or build with Gradle:
```bash
gradle assembleDebug
```
APK output: `app/build/outputs/apk/debug/app-debug.apk`

Every push to `main` triggers the Android build workflow. The generated APK is uploaded as a workflow artifact.
