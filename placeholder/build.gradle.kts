import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
  alias(libs.plugins.android.kotlin.multiplatform.library)
  alias(libs.plugins.compose)
  alias(libs.plugins.compose.compiler)
  alias(libs.plugins.kotlin.multiplatform)
  alias(libs.plugins.maven.publish)
}

kotlin {
  explicitApi()

  androidLibrary {
    namespace = "com.eygraber.compose.placeholder"
    compileSdk = libs.versions.android.sdk.compile.get().toInt()
    minSdk = libs.versions.android.sdk.min.get().toInt()
  }
  iosArm64()
  iosSimulatorArm64()
  ohosArm64()
  jvm("desktop")
  js { browser() }
  @OptIn(ExperimentalWasmDsl::class)
  wasmJs { browser() }

  sourceSets {
    commonMain.dependencies {
      implementation(libs.compose.foundation)
      implementation(libs.compose.uiUtil)
      implementation(libs.kotlinx.coroutines.core)
    }
  }
}
