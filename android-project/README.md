# MNC AI Android project

This project wraps the supplied MNC AI web app in an Android WebView.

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
- This is an Android Studio project, not a precompiled/signed APK. A computer with Android Studio/Android SDK is required to compile it.
