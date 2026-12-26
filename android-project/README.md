# MNC AI Android project

This project wraps the supplied MNC AI web app in an Android WebView. A debug-signed APK for personal testing is available at the repository root as [`MNC-AI.apk`](../MNC-AI.apk).

## Build an APK
1. Install Android Studio (current stable) on a computer.
2. Open this folder in Android Studio.
3. Allow Gradle sync and install the Android SDK platform requested by the project (API 35).
4. Choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. Android Studio will show the generated APK location (usually `app/build/outputs/apk/debug/app-debug.apk`).

## Important
- The app requires internet access to call the Gemini API.
- On first launch, open Settings in MNC AI and enter your own Gemini API key.
- The current HTML stores that key in the app's WebView local storage on this device. Do not share an APK containing your personal key.
- The repository APK is debug-signed for personal testing. Create a release-signed APK in Android Studio for public distribution and protect the signing key.
