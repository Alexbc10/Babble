plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.kapt)
}

android {
    namespace = "com.babble.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.babble.app"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0-milestone1"

        val localProps = rootProject.file("local.properties")
        val openaiKey = if (localProps.exists()) {
            java.util.Properties().apply { load(localProps.inputStream()) }.getProperty("OPENAI_API_KEY", "")
        } else ""
        val anthropicKey = if (localProps.exists()) {
            java.util.Properties().apply { load(localProps.inputStream()) }.getProperty("ANTHROPIC_API_KEY", "")
        } else ""

        buildConfigField("String", "OPENAI_API_KEY", "\"$openaiKey\"")
        buildConfigField("String", "ANTHROPIC_API_KEY", "\"$anthropicKey\"")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        buildConfig = true
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.retrofit)
    implementation(libs.retrofit.gson)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging)
    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    kapt(libs.room.compiler)
    implementation(libs.lottie)
    implementation(libs.coroutines.android)
}
