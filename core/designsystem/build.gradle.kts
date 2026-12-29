import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

kotlin {
    iosArm64()
    iosSimulatorArm64()

    android {
        namespace = "corp.khin.solutions.booqi.core.designsystem"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()

        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }
        androidResources {
            enable = true
        }
        withHostTest {
            isIncludeAndroidResources = false
        }
    }

    sourceSets {
        commonMain.dependencies {
            api(libs.compose.runtime)
            api(libs.compose.foundation)
            api(libs.compose.material3)
            api(libs.compose.ui)
            // Nunito .ttf files live in composeResources/font; Res stays internal to this module
            // so features consume the font only through the theme tokens (see Font.kt).
            implementation(libs.compose.components.resources)
        }
        androidMain.dependencies {
            // Google Maps SDK + Compose bindings for MapPinPicker (#24 / #53).
            // iOS actual uses system MapKit (no catalog deps). Already in the version catalog.
            implementation(libs.play.services.maps)
            implementation(libs.maps.compose)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
        iosTest.dependencies {
            implementation("org.jetbrains.compose.ui:ui-test:1.11.1")
        }
    }
}

compose.resources {
    packageOfResClass = "corp.khin.solutions.booqi.core.designsystem.resources"
    publicResClass = false
}
