plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.mncai.app"
    compileSdk = 23
    buildToolsVersion = "29.0.3"
    defaultConfig {
        applicationId = "com.mncai.app"
        minSdk = 23
        targetSdk = 23
        versionCode = 1
        versionName = "1.0"
    }
}
