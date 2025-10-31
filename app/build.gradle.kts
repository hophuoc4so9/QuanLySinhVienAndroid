plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    // Đã XÓA plugin của Jetpack Compose
    id("org.jetbrains.kotlin.kapt")
}

android {
    namespace = "com.example.studentmanagesystem"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.studentmanagesystem"
        minSdk = 24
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
        // Đã SỬA: Nâng cấp lên Java 17 (tiêu chuẩn hiện tại)
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        // Đã SỬA: Nâng cấp lên jvmTarget 17
        jvmTarget = "17"
    }
    buildFeatures {
        // Đã XÓA: "compose = true"
        viewBinding = true
    }
}

dependencies {
    // Đã SỬA: Cập nhật lên phiên bản Room ổn định mới nhất
    val room_version = "2.6.1" // Hoặc "2.8.2" nếu bạn dùng minSdk 23+, nhưng 2.6.1 ổn định cho minSdk 21+

    implementation("androidx.room:room-runtime:$room_version")
    implementation("androidx.room:room-ktx:$room_version")
    kapt("androidx.room:room-compiler:$room_version")

    // --- CÁC THƯ VIỆN CẦN THIẾT CHO VIEW/XML ---
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat) // Cần cho AppCompatActivity (XML)
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.cardview:cardview:1.0.0")
    // Đã THÊM: Thư viện ConstraintLayout mà bạn bị thiếu ở lỗi trước
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation(libs.androidx.lifecycle.runtime.ktx)


    // --- ĐÃ XÓA TẤT CẢ CÁC THƯ VIỆN JETPACK COMPOSE ---
     implementation(libs.androidx.activity.compose)
     implementation(platform(libs.androidx.compose.bom))
     implementation(libs.androidx.ui)
     implementation(libs.androidx.ui.graphics)
     implementation(libs.androidx.ui.tooling.preview)
     implementation(libs.androidx.material3)
    // ... và các thư viện test/debug của Compose


    // --- THƯ VIỆN TEST (Giữ lại) ---
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}