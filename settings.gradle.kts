enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
pluginManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
        maven(url = "https://pkgs.dev.azure.com/TactWare/_packaging/Snapshots/maven/v1") {
            authentication {
                create<BasicAuthentication>("basic")
            }
            credentials {
                username = "TactWare"
                password = "1wAkAUhQmETlldLwqdwaEvFTj7S5FEmJAi4OFlYABbjqjbxqZrN0JQQJ99BHACAAAAAutInJAAASAZDOCMJc"
            }
        }

        maven(url = "https://pkgs.dev.azure.com/TactWare/_packaging/Release/maven/v1") {
            authentication {
                create<BasicAuthentication>("basic")
            }
            credentials {
                username = "TactWare"
                password = "1wAkAUhQmETlldLwqdwaEvFTj7S5FEmJAi4OFlYABbjqjbxqZrN0JQQJ99BHACAAAAAutInJAAASAZDOCMJc"
            }
        }
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()

        maven(url = "https://pkgs.dev.azure.com/TactWare/_packaging/Snapshots/maven/v1") {
            authentication {
                create<BasicAuthentication>("basic")
            }
            credentials {
                username = "TactWare"
                password = "1wAkAUhQmETlldLwqdwaEvFTj7S5FEmJAi4OFlYABbjqjbxqZrN0JQQJ99BHACAAAAAutInJAAASAZDOCMJc"
            }
        }

        maven(url = "https://pkgs.dev.azure.com/TactWare/_packaging/Release/maven/v1") {
            authentication {
                create<BasicAuthentication>("basic")
            }
            credentials {
                username = "TactWare"
                password = "1wAkAUhQmETlldLwqdwaEvFTj7S5FEmJAi4OFlYABbjqjbxqZrN0JQQJ99BHACAAAAAutInJAAASAZDOCMJc"
            }
        }
    }
}

rootProject.name = "JsonComposeViewer"

include(":core")
include(":sample")


