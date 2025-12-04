import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.composeHotReload)
    alias(libs.plugins.kotlinSerialization)
    id("com.vanniktech.maven.publish") version "0.34.0"
    signing
}

kotlin {
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    // iOS target disabled for now
//    listOf(
//        iosArm64(),
//        iosSimulatorArm64()
//    ).forEach { iosTarget ->
//        iosTarget.binaries.framework {
//            baseName = "ComposeApp"
//            isStatic = true
//        }
//    }

    jvm()
    // Not supporting JS target for now

//    js {
//        browser()
//        binaries.executable()
//    }
//
    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        binaries.executable()
    }

    sourceSets {
        androidMain.dependencies {
            implementation(compose.preview)
            implementation(libs.androidx.activity.compose)
        }
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.unstyled)
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.composables.icons.lucide)
            implementation(libs.kotlinx.serialization.core)

        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
        jvmMain.dependencies {
            implementation(compose.desktop.currentOs)
            implementation(libs.kotlinx.coroutinesSwing)
        }
    }
}

android {
    namespace = "net.tactware.jsoncomposeviewer"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    debugImplementation(compose.uiTooling)
}

mavenPublishing {
    // Configure publishing to Maven Central
    publishToMavenCentral()

    signAllPublications()

    // Configure project coordinates
    coordinates("net.tactware.jsoncomposeviewer", "core", rootProject.version as String)

    // Configure POM metadata
    pom {
        name.set("JsonComposeViewer")
        description.set("Composable JSON viewer for Kotlin Multiplatform using Compose Multiplatform.")
        inceptionYear.set("2025")
        url.set("https://github.com/TactWareInc/JsonComposeViewer")

        licenses {
            license {
                name.set("Apache-2.0")
                url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
                distribution.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
            }
        }

        developers {
            developer {
                id.set("kmbisset89")
                name.set("Kerry Bisset")
                url.set("https://github.com/kmbisset89")
            }
        }

        scm {
            url.set("https://github.com/TactWareInc/JsonComposeViewer")
            connection.set("scm:git:git://github.com/TactWareInc/JsonComposeViewer.git")
            developerConnection.set("scm:git:ssh://git@github.com/TactWareInc/JsonComposeViewer.git")
        }
    }
}

signing {
    sign(publishing.publications)
    useInMemoryPgpKeys(
        findProperty("signingKey") as String?,
        findProperty("signing.password") as String?
    )
}


tasks.named<Test>("jvmTest") {
    useJUnitPlatform()
}