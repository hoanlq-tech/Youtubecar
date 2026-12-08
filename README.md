# Youtubecar Developer — GitHub Build Scaffold

This repository is a **starter Android Studio project** prepared from the uploaded APK's package/build metadata. It is not a complete source-code restoration of the original application.

## Build an APK using GitHub Actions

1. Create a new **private** repository on GitHub.
2. Extract this ZIP and upload/push the contents to the repository's `main` branch.
3. Open the repository's **Actions** tab.
4. Select **Build Android APK** and choose **Run workflow**, or push a commit to `main`.
5. Open the completed workflow run.
6. Under **Artifacts**, download `Youtubecar-Developer-debug`.
7. Extract the artifact to get the debug APK.

The workflow builds with JDK 17 and Gradle 8.9 and uploads the debug APK as a GitHub Actions artifact.

## Build locally

Install Android Studio with Android SDK Platform 35 and JDK 17, open this directory, then run:

```bash
gradle assembleDebug
```

The debug application ID is `com.luxcar.auto.dev`.

## Current implementation status

Included:
- Kotlin + Jetpack Compose starter app.
- Gradle Android project configuration.
- GitHub Actions workflow for building and publishing a debug APK artifact.
- Developer-mode build flag.

Not yet restored from the original APK:
- Original screens and navigation.
- Original Android Auto services.
- Original media and background services.
- Original vehicle-state detection and the original video safety restrictions.
- Original assets, layouts and business logic.
- Full decompiled Kotlin/Java sources.

The current app is only a buildable starter shell. **Do not treat its APK as a functional replacement for the original Youtubecar app.** The original APK and raw decompilation output are intentionally excluded from this GitHub package; keep proprietary binaries and signing keys out of public repositories.

## Developer / production separation

The debug build is configured as a local developer shell and does not configure the CMS. Production authentication and entitlement logic should be integrated only from source code you own/control. Keep the original vehicle-motion video safety behavior when restoring the in-car player. Do not weaken or bypass the safety restriction.
