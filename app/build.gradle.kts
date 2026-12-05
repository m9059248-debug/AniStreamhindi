
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.anistream.hindi"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.anistream.hindi"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
