pluginManagement {
    includeBuild("build-logic")
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "smart-steps"
// This setting enables user to write type-safe module import
// statements in gradle like implementation(projects.auth.data)
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
include(":app")
include(":core:data")
include(":core:domain")
include(":steps:data")
include(":steps:domain")
include(":steps:presentation")
include(":core:presentation:designsystem")
include(":core:presentation:ui")
include(":core:database")
include(":steps:network")
include(":profile:data")
include(":profile:domain")
include(":profile:presentation")
