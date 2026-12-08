/*
 * Copyright 2024 GoatBytes.IO
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.abi.ExperimentalAbiValidation

plugins {
  alias(libs.plugins.kotlin.multiplatform)
  alias(libs.plugins.android.kmp.library)
  alias(libs.plugins.dokka)
  alias(libs.plugins.kover)
  id("publication.gh-packages")
}

kotlin {
  jvmToolchain(BuildConfig.JDK_VERSION)

  @OptIn(ExperimentalAbiValidation::class)
  abiValidation()

  jvm {
    compilerOptions.jvmTarget.set(JvmTarget.fromTarget(BuildConfig.JVM_TARGET))
  }

  android {
    namespace = BuildConfig.Android.NAMESPACE
    compileSdk = BuildConfig.Android.COMPILE_SDK
    minSdk = BuildConfig.Android.MIN_SDK
    compilerOptions.jvmTarget.set(JvmTarget.fromTarget(BuildConfig.JVM_TARGET))
    withHostTest {}
  }

  js {
    browser()
    nodejs()
    binaries.library()
  }

  @OptIn(ExperimentalWasmDsl::class)
  wasmJs {
    browser()
    nodejs()
    binaries.library()
  }

  appleTargetsWithFramework(BuildConfig.Apple.FRAMEWORK_NAME)

  linuxX64()
  linuxArm64()
  mingwX64()

  sourceSets {
    commonMain.dependencies {
      implementation(libs.kotlinx.coroutines.core)
    }
    commonTest.dependencies {
      implementation(libs.kotlin.test)
      implementation(libs.kotlinx.coroutines.test)
    }
  }
}

dokka {
  moduleName.set(BuildConfig.NAME)
  dokkaPublications.html {
    outputDirectory.set(BuildConfig.Dokka.outputDirectory)
  }
  dokkaSourceSets.configureEach {
    externalDocumentationLinks.register("kotlinx.coroutines") {
      url(BuildConfig.Dokka.DOC_LINK)
      packageListUrl(BuildConfig.Dokka.PKG_LIST)
    }
  }
}
