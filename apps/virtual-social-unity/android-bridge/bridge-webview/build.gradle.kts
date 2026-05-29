plugins {
    id("com.android.library")
    kotlin("android")
}

android {
    namespace = "com.virtualsocial.bridge.webview"
    compileSdk = 36

    defaultConfig {
        minSdk = 26
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation(project(":bridge-core"))
    implementation("androidx.core:core-ktx:1.13.1")
}
