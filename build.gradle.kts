// Root build file: plugin versions only. Module configuration lives in each
// module's own build.gradle.kts.
plugins {
    id("com.android.application") version "9.4.1" apply false
    id("com.android.library") version "9.4.1" apply false
    kotlin("jvm") version "2.2.10" apply false
}

// Group used for composite-build substitution by piper-app-android:
// dev.ihorshevchuk.piper:piper-engine (etc.) resolves to these modules.
subprojects {
    group = "dev.ihorshevchuk.piper"
}
