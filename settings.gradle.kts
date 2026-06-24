import com.eygraber.conventions.Env
import com.eygraber.conventions.repositories.addCommonRepositories

pluginManagement {
  repositories {
    maven("https://mirrors.tencent.com/nexus/repository/maven-tencent/")
    google {
      content {
        includeGroupByRegex("com\\.google.*")
        includeGroupByRegex("com\\.android.*")
        includeGroupByRegex("androidx.*")
      }
    }

    mavenCentral()
    maven("https://maven.aliyun.com/repository/public")
    maven("https://maven.aliyun.com/repository/central")
    maven("https://maven.aliyun.com/repository/google")
    maven("https://mirrors.tencent.com/nexus/repository/maven-tencent/")
    maven("https://mirrors.tencent.com/nexus/repository/gradle-plugins/")

    maven("https://oss.sonatype.org/content/repositories/snapshots") {
      mavenContent {
        snapshotsOnly()
      }
    }

    maven("https://s01.oss.sonatype.org/content/repositories/snapshots") {
      mavenContent {
        snapshotsOnly()
      }
    }

    gradlePluginPortal()
  }
  resolutionStrategy {
    eachPlugin {
      when(requested.id.id) {
        "org.jetbrains.kotlin.multiplatform" -> {
          useModule("org.jetbrains.kotlin:kotlin-gradle-plugin:${requested.version}")
        }
        "org.jetbrains.kotlin.plugin.compose" -> {
          useModule("org.jetbrains.kotlin:compose-compiler-gradle-plugin:${requested.version}")
        }
        "com.android.library" -> {
          useModule("com.android.tools.build:gradle:${requested.version}")
        }
      }
    }
  }
}

@Suppress("UnstableApiUsage")
dependencyResolutionManagement {
  // comment this out for now because it doesn't work with KMP js
  // https://youtrack.jetbrains.com/issue/KT-55620/KJS-Gradle-plugin-doesnt-support-repositoriesMode
  // repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)

  repositories {
    maven("https://maven.aliyun.com/repository/public")
    maven("https://maven.aliyun.com/repository/central")
    maven("https://maven.aliyun.com/repository/google")
    maven("https://mirrors.tencent.com/nexus/repository/maven-tencent/")
    maven("https://mirrors.tencent.com/nexus/repository/gradle-plugins/")
    addCommonRepositories(
      includeMavenCentral = true,
      includeMavenCentralSnapshots = true,
      includeGoogle = true,
      includeJetbrainsComposeDev = false
    )
  }
}

plugins {
  id("com.eygraber.conventions.settings") version "0.0.100"
  id("com.gradle.develocity") version "4.4.2"
}

rootProject.name = "compose-placeholder"

include(":placeholder")
include(":placeholder-material3")
// Sample is intentionally excluded in the vendored build.

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

develocity {
  buildScan {
    termsOfUseUrl = "https://gradle.com/terms-of-service"
    publishing.onlyIf { Env.isCI }
    if(Env.isCI) {
      termsOfUseAgree = "yes"
    }
  }
}
