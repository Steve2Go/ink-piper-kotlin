plugins {
    id("com.android.library")
}

android {
    namespace = "dev.ihorshevchuk.piper.player"
    compileSdk = 36

    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}

dependencies {
    implementation(project(":piper-engine"))
    implementation(project(":piper-utils"))
    testImplementation("junit:junit:4.13.2")
}
