# Samiul AI — Android project

## Download MNC AI for Android

Download [`MNC-AI.apk`](MNC-AI.apk), copy it to an Android phone, open it, and allow installation from your file manager when prompted. This is a debug-signed build for personal use.

Native Android Java study assistant for class 9–10. This is source code, not an APK. No API key is included. Internet and a valid Gemini API key are required for AI answers. Each user supplies their own key in Settings. Keys are stored in app-private preferences, not encrypted; do not use a shared production key. Images and questions are sent to Google's Gemini API. The app does not save chat history or send prior turns; new chat clears the screen. Image selection uses the Android document picker. Answers can be selected and copied. Model availability and pricing depend on Google and your account.

## Build
1. Install Android Studio and its Android SDK 35, and use JDK 17.
2. Open this folder (the folder containing settings.gradle). Allow Gradle sync. This project uses Android Gradle Plugin 8.7.3 and requires Gradle 8.9; if prompted, configure a compatible Gradle installation. No Gradle wrapper is bundled.
3. Choose Build > Build Bundle(s) / APK(s) > Build APK(s). The debug APK is normally at app/build/outputs/apk/debug/app-debug.apk. Install on your own Android device and test. Android may ask permission to install from your file manager.
4. Share the APK via a trusted channel. For a stable public release, use Build > Generate Signed Bundle / APK, keep the signing key safe, and sign future updates with the same key. Debug builds are for testing.
5. In the app, open Settings and enter your own Gemini API key. API availability, quotas and charges vary; check Google AI Studio. Do not share your key or embed it in the app. This project is not a hosted service and does not provide a free key to users.

The app is a starting project, not tested on a physical device in this environment. No server, authentication, cloud sync, camera capture, or persistent chat history is included.

## Study edition 1.1 additions
- Dashboard: mark each subject completed; toggle dark/light chat theme from dashboard.
- Offline notes: a small set of sample notes and editable personal notes.
- Exam-answer prompt and recent answer history (up to 20 answers, stored locally).
- History can be cleared from the history dialog. Notes and progress stay on device.
- AI answers require a key and internet; offline notes are not a full textbook. AI may make mistakes; verify against your textbook. No official textbook database is bundled.
- No backend is included; do not embed a shared API key. Each user supplies their own key. The app has not been compiled or tested on a device here.
