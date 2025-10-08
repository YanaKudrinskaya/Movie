plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("kotlin-kapt")
}

android {
    namespace = "com.yanakudrinskaya.movie"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.yanakudrinskaya.movie"
        minSdk = 29
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    // Room
    implementation(libs.android.room)
    implementation(libs.android.room.ktx)
    kapt(libs.android.room.compiler)

    // AndroidX
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.navigation.ui)
    implementation(libs.androidx.navigation)
    implementation(libs.androidx.viewpager2)
    implementation(libs.androidx.fragment)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    // Material
    implementation(libs.material)

    // Network
    implementation(libs.retrofit)
    implementation(libs.converter)
    implementation(libs.gson)

    // Image Loading
    implementation(libs.glide)

    // Moxy - ИСПРАВЛЕННЫЕ ЗАВИСИМОСТИ
    implementation(libs.moxy.community)
    implementation(libs.moxy.android)
    kapt(libs.moxy.community.compiler)

    // ViewBinding делегат - исправлено
    implementation(libs.hannesdorfmann.viewbinding)

    // Koin DI
    implementation(libs.koin)

    // Тестирование
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}