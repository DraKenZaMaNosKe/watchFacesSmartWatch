plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.orbix.blackholeglow"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.orbix.blackholeglow"
        // Wear OS 4+ (API 33+) para Watch Face Format
        minSdk = 33
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        debug {
            isMinifyEnabled = false
            applicationIdSuffix = ".debug"
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    // Watch Face Format configuration
    androidResources {
        // Generate locale config for multi-language support
        generateLocaleConfig = true
    }
}

dependencies {
    // Wear OS Core
    implementation("androidx.wear:wear:1.3.0")

    // Watch Face Format (WFF) - Required for new watch faces in 2025+
    implementation("androidx.wear.watchface:watchface:1.2.1")
    implementation("androidx.wear.watchface:watchface-style:1.2.1")

    // Optional: Complications (widgets on watch face)
    implementation("androidx.wear.watchface:watchface-complications-data-source:1.2.1")
    implementation("androidx.wear.watchface:watchface-complications-rendering:1.2.1")

    // Kotlin
    implementation("androidx.core:core-ktx:1.12.0")
}
