import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "ru.autoproof.app"
    compileSdk = 35
    defaultConfig {
        applicationId = "ru.autoproof.app"
        minSdk = 26
        targetSdk = 35
        versionCode = 12
        versionName = "1.0.2"
        // Cloud backend default. Override with -PAUTOPROOF_API_BASE_URL=https://your-host
        buildConfigField("String", "AUTO_PROOF_API_BASE", "\"${providers.gradleProperty("AUTOPROOF_API_BASE_URL").orElse("https://autoproof-proofv4-api.onrender.com").get()}\"")
        manifestPlaceholders["allowCleartextTraffic"] = "true"
    }
    buildTypes {
        getByName("debug") {
            manifestPlaceholders["allowCleartextTraffic"] = "true"
        }
        getByName("release") {
            isMinifyEnabled = false
            manifestPlaceholders["allowCleartextTraffic"] = "false"
            buildConfigField("String", "AUTO_PROOF_API_BASE", "\"${providers.gradleProperty("AUTOPROOF_API_BASE_URL").orElse("https://autoproof-proofv4-api.onrender.com").get()}\"")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures { compose = true; buildConfig = true }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.12.01")
    implementation(composeBom)
    androidTestImplementation(composeBom)
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.activity:activity-compose:1.10.0")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3:1.3.1")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    debugImplementation("androidx.compose.ui:ui-tooling")
}

// Enforce matching bytecode targets for every Java/Kotlin compile task.
tasks.withType<JavaCompile>().configureEach {
    sourceCompatibility = JavaVersion.VERSION_17.toString()
    targetCompatibility = JavaVersion.VERSION_17.toString()
}

tasks.withType<KotlinCompile>().configureEach {
    kotlinOptions {
        jvmTarget = "17"
    }
}
