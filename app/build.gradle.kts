import java.text.SimpleDateFormat
import java.util.Date
import java.util.TimeZone

plugins {
    kotlin("kapt")
    id("dagger.hilt.android.plugin")
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.kotlinAndroid)
}

android {
    namespace = "com.example.androidprojectstructure"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.androidprojectstructure"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }

        setProperty("archivesBaseName", "app_" + formatDateWithOrdinal(Date()))
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            isDebuggable = false
            buildConfigField("boolean", "EnableAnim", "true")
//            buildConfigField("String", "BASE_URL", "\"https://demo.iroidsolutions.com/gap-app/public/api/v1/\"") //please put your respective base url
            buildConfigField("String", "BASE_URL", "\"https://demo.iroidsolutions.com/game-on-app/public/api/v1/\"") //please put your respective base url
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }

        debug {
            isDebuggable = true
            buildConfigField("boolean", "EnableAnim", "true")
            buildConfigField("String", "BASE_URL", "\"https://demo.iroidsolutions.com/game-on-app/public/api/v1/\"") //please put your respective base url
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = libs.versions.androidxComposeCompiler.get().toString()
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

fun formatDateWithOrdinal(date: Date): String {
    val daySuffix = getDaySuffix(date)
    val formattedDate = SimpleDateFormat("d'$daySuffix'MMMMyyyy").apply {
        timeZone = TimeZone.getDefault()
    }.format(date)
    return formattedDate
}

fun getDaySuffix(date: Date): String {
    val day = SimpleDateFormat("d").apply {
        timeZone = TimeZone.getDefault()
    }.format(date)

    val dayInt = day.toInt()
    var suffix = "th"

    if (dayInt in 11..13) return suffix

    val suffixMap = arrayOfNulls<String>(100) + arrayOf("nd", "st", "rd") + (4..20).map { "th" } + arrayOf("st", "nd", "rd") + (24..30).map { "th" } + arrayOf("st")

    suffix = suffixMap[dayInt % 100] ?: "th"

    return suffix
}

dependencies {

    implementation(libs.core.ktx)
    implementation(libs.lifecycle.runtime.ktx)
    implementation(libs.activity.compose)
    implementation(platform(libs.compose.bom))
    implementation(libs.ui)
    implementation(libs.ui.graphics)
    implementation(libs.ui.tooling.preview)
    implementation(libs.material3)
    implementation(libs.material)
    implementation(libs.androidx.exifinterface)
    implementation(libs.androidx.paging.common.android)
    implementation(libs.firebase.messaging.ktx)
    implementation(libs.androidx.paging.compose.android)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.test.ext.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(platform(libs.compose.bom))
    androidTestImplementation(libs.ui.test.junit4)
    debugImplementation(libs.ui.tooling)
    debugImplementation(libs.ui.test.manifest)

    //Android
    implementation(libs.androidx.splashscreen)
    implementation(libs.androidx.datastorePrefs)

    // Inject - Dagger hilt
    kapt(libs.google.hilt.compiler)
    kapt(libs.androidx.hilt.compiler)
    implementation(libs.google.hilt.library)
    //implementation(libs.androidx.hilt.work)

    //compose
    implementation(libs.compose.material3)
    implementation(libs.compose.material3.windowsize)

    // Navigation
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.hilt.navigation.compose)

    // Networking
    implementation(libs.retrofit)
    implementation(libs.converter.gson)
    implementation(libs.logging.interceptor)
    implementation(libs.google.gson)

    // Android Architecture Components
    implementation(libs.androidx.lifecycle.compose)
    implementation(libs.androidx.lifecycle.process)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.savedstate)
    implementation(libs.androidx.lifecycle.runtime)

    //Timber
    implementation(libs.timber)

    //coroutine
    implementation(libs.kotlin.coroutines.android)

    // custom toast
    implementation (libs.cookiebar2)

}