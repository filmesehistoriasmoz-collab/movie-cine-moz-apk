plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "mz.moviecinemoz.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "mz.moviecinemoz.app"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
