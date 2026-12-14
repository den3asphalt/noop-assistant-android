plugins {
    id("com.android.application")
}

android {
    namespace = "io.github.den3asphalt.noopassistant"
    compileSdk = 34

    defaultConfig {
        applicationId = "io.github.den3asphalt.noopassistant"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
    }

    buildFeatures {
        buildConfig = false
        resValues = false
        shaders = false
        aidl = false
        renderScript = false
    }

    signingConfigs {
        if (System.getenv("CI_DEBUG_KEYSTORE_PATH") != null) {
            create("ciDebug") {
                storeFile = file(System.getenv("CI_DEBUG_KEYSTORE_PATH")!!)
                storePassword = "android"
                keyAlias = "androiddebugkey"
                keyPassword = "android"
            }
        }
    }

    buildTypes {
        debug {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            if (System.getenv("CI_DEBUG_KEYSTORE_PATH") != null) {
                signingConfig = signingConfigs.getByName("ciDebug")
            }
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }
}

dependencies {
    // Intentionally empty: pure Android framework APIs only for minimal APK size and fastest cold start.
}
