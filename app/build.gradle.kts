plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.a30prac"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.a30prac"
        minSdk = 34 // Изменили с 30 на 34 (требование Android 14)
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
        sourceCompatibility = JavaVersion.VERSION_17 // Изменили с 11 на 17
        targetCompatibility = JavaVersion.VERSION_17 // Изменили с 11 на 17
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // Подключаем наши модули
    implementation(project(":domain"))
    implementation(project(":data"))

    // Библиотеки для экранов и Splash Screen
    implementation("androidx.core:core-splashscreen:1.0.1")
    implementation("androidx.viewpager2:viewpager2:1.1.0")
}