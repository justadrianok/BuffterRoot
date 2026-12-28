plugins {
    id("com.android.application")
}

android {
    namespace = "com.questmodding.root"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.questmodding.root"
        minSdk = 29
        targetSdk = 35
        versionCode = 2
        versionName = "1.0.2"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
