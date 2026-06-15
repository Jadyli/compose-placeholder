plugins {
  alias(libs.plugins.android.kotlin.multiplatform.library) apply false
  alias(libs.plugins.compose) apply false
  alias(libs.plugins.compose.compiler) apply false
  alias(libs.plugins.kotlin.multiplatform) apply false
  alias(libs.plugins.maven.publish) apply false
}

subprojects {
  plugins.withId("com.vanniktech.maven.publish") {
    extensions.configure<com.vanniktech.maven.publish.MavenPublishBaseExtension>("mavenPublishing") {
      version = rootProject.version.toString()
    }
  }

  plugins.withId("maven-publish") {
    extensions.configure<org.gradle.api.publish.PublishingExtension>("publishing") {
      repositories {
        maven {
          name = "aliyun"
          url = uri("https://packages.aliyun.com/66b7f208953179b1ec5f5db8/maven/2486646-snapshot-3qr5na")
          credentials {
            username = "66b7e3a18043c5959c0c01e2"
            password = "no2udBiPX]2("
          }
        }
      }
    }
  }
}
