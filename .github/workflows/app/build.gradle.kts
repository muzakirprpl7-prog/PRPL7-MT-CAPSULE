plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.prpl7.mtcapsule"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.prpl7.mtcapsule"
        minSdk = 29
        targetSdk = 34
        versionCode = 2
        versionName = "2.0-FREE"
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
}
```[span_0](start_span)[span_0](end_span)[span_1](start_span)[span_1](end_span)

Ready for the 5th file (`app/proguard-rules.pro`) whenever you are.
