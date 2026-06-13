plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.asisyah.whooshticketapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.asisyah.whooshticketapp"
        minSdk = 28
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
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
// Material Icons Extended (untuk icon Visibility, VisibilityOff, dll)
    implementation("androidx.compose.material:material-icons-extended:1.5.4")
    // 1. TAMBAHKAN LINE INI UNTUK NAVIGASI (Wajib agar NavHost & rememberNavController terbaca)
    implementation("androidx.navigation:navigation-compose:2.7.7")

    // 2. Tambahkan Retrofit untuk koneksi ke backend Laravel nanti
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    // Retrofit untuk koneksi HTTP API
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    // Converter GSON untuk mengubah JSON menjadi Object Kotlin otomatis
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    // OkHttp Logging Interceptor untuk memantau request API di Logcat
    implementation("com.squareup.okhttp3:logging-interceptor:4.11.0")
    // Coroutines untuk menjalankan proses di background thread (biar aplikasi tidak lag)
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")


}