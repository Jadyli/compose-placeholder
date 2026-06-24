plugins {
  alias(libs.plugins.android.library)
  alias(libs.plugins.compose)
  alias(libs.plugins.compose.compiler)
  alias(libs.plugins.kotlin.multiplatform)
  alias(libs.plugins.maven.publish)
}

kotlin {
  explicitApi()

  androidTarget {
    publishLibraryVariants("release")
    compilations.configureEach {
      compileTaskProvider.configure {
        compilerOptions {
          jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11)
        }
      }
    }
  }
  iosArm64()
  iosSimulatorArm64()
  ohosArm64()
  js { browser() }

  sourceSets {
    commonMain.dependencies {
      api(projects.placeholder)
      implementation(libs.compose.material3)
    }
  }
}

android {
  namespace = "com.eygraber.compose.placeholder.material3"
  compileSdk = libs.versions.android.sdk.compile.get().toInt()

  defaultConfig {
    minSdk = libs.versions.android.sdk.min.get().toInt()
  }

  publishing {
    singleVariant("release")
  }

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
}
