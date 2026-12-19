plugins {
    alias(libs.plugins.overlaykit.compose)
    alias(libs.plugins.overlaykit.kmp.desktop)
}

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                implementation(projects.overlay.api)
                implementation(libs.kotlinx.coroutines.core)
            }
        }
    }
}
