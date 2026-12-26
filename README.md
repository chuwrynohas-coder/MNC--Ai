# MNC AI

MNC AI is an Android WebView app for the MNC AI chatbot.

## Download for Android

Download [`MNC-AI.apk`](MNC-AI.apk) to your phone and open it. If prompted, allow your file manager to install apps. The APK is debug-signed for personal testing.

The app needs an internet connection and your own Gemini API key, which you can enter in the app's Settings. The key is stored in WebView local storage on that phone; do not share a build containing your key.

## Build from source

1. Open `android-project` in Android Studio with JDK 17 and Android SDK 35.
2. Build via **Build > Build Bundle(s) / APK(s) > Build APK(s)**. The APK is generated under `android-project/app/build/outputs/apk/`.
3. For a public release, create a release-signed APK in Android Studio and protect the signing key.
