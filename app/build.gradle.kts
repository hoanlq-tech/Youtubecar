plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.luxcar.auto"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.luxcar.auto"
        minSdk = 26
        targetSdk = 35
        versionCode = 108
        versionName = "0.1.107-dev"
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    buildTypes {
        debug {
            // Developer Edition: intentionally does not configure or call the CMS.
            buildConfigField("boolean", "DEVELOPER_MODE", "true")
            applicationIdSuffix = ".dev"
            versionNameSuffix = "-developer"
        }
        release {
            // Production authentication/license integration is intentionally not
            // reconstructed from a compiled APK. Wire it only from owned source.
            buildConfigField("boolean", "DEVELOPER_MODE", "false")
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
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.activity:activity-compose:1.10.0")
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    debugImplementation("androidx.compose.ui:ui-tooling")
}
