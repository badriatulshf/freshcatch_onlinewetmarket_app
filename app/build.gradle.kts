plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.devtools.ksp") version "2.1.0-1.0.29"  // This should match the top-level KSP version
    id("org.jetbrains.kotlin.plugin.compose")
    id("kotlin-parcelize")
    id("com.ncorti.ktfmt.gradle") version "0.10.0"
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.freshcatch_ikanduit"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.freshcatch_ikanduit"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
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

    buildFeatures {
        compose = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    // Import the Compose BOM
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    implementation("androidx.navigation:navigation-compose:2.8.5")
    implementation("androidx.preference:preference-ktx:1.2.1")
    implementation ("androidx.core:core:1.7.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.6.4")
    implementation("com.google.accompanist:accompanist-permissions:0.30.1")

    // Import the Firebase BoM
    implementation(platform("com.google.firebase:firebase-bom:33.8.0"))

    // TODO: Add the dependencies for Firebase products you want to use
    // When using the BoM, don't specify versions in Firebase dependencies
    implementation("com.google.firebase:firebase-analytics")

    // Add the dependencies for the In-App Messaging and Analytics libraries
    // When using the BoM, you don't specify versions in Firebase library dependencies
    implementation("com.google.firebase:firebase-inappmessaging-display")
    implementation ("com.google.firebase:firebase-installations")

    // Add the dependencies for any other desired Firebase products
    // https://firebase.google.com/docs/android/setup#available-libraries

    // Firestore
    implementation("com.google.firebase:firebase-firestore-ktx")
    //Authentication
    implementation("com.google.firebase:firebase-auth-ktx")

    // LiveData and ViewModel dependencies
    implementation ("androidx.lifecycle:lifecycle-livedata-ktx:2.8.7")
    implementation ("androidx.compose.runtime:runtime-livedata:1.4.0")  // Or latest version
    implementation ("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.7")
    implementation(libs.espresso.core)
    implementation ("androidx.compose.material:material-icons-extended:1.5.0")

    // Retrofit for network calls
    implementation ("com.squareup.retrofit2:retrofit:2.9.0")
    implementation ("com.squareup.retrofit2:converter-gson:2.9.0")

    // OkHttp for logging (optional, but useful)
    implementation ("com.squareup.okhttp3:logging-interceptor:4.9.1")

    implementation("com.mapbox.maps:android:11.9.1")
    // If you're using compose also add the compose extension
    implementation("com.mapbox.extension:maps-compose:11.9.1")
    
    // Testing dependencies
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")

}
