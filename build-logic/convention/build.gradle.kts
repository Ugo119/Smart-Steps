plugins {
    `kotlin-dsl`
}

group = "com.ugo.vibeplayer.buildlogic"
dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.android.tools.common)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.ksp.gradlePlugin)
    compileOnly(libs.room.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "smart.steps.android.application"
            implementationClass = "AndroidApplicationConventionPlugin"
        }
        register("androidApplicationCompose") {
            id = "smart.steps.android.application.compose"
            implementationClass = "AndroidApplicationComposeConventionPlugin"
        }
        register("androidLibrary") {
            id = "smart.steps.android.library"
            implementationClass = "AndroidLibraryConventionPlugin"
        }
        register("androidLibraryCompose") {
            id = "smart.steps.android.library.compose"
            implementationClass = "AndroidLibraryComposeConventionPlugin"
        }
        register("androidFeatureUi") {
            id = "smart.steps.android.feature.ui"
            implementationClass = "AndroidFeatureUiConventionPlugin"
        }
        register("androidRoom") {
            id = "smart.steps.android.room"
            implementationClass = "AndroidRoomConventionPlugin"
        }
        register("jvmLibrary") {
            id = "smart.steps.jvm.library"
            implementationClass = "JvmLibraryConventionPlugin"
        }
        register("jvmKtor") {
            id = "smart.steps.jvm.ktor"
            implementationClass = "JvmKtorConventionPlugin"
        }
    }
}

//// Force Kotlin version to match the one defined in libs.versions.toml
//// This prevents conflicts between the embedded Kotlin in Gradle and the project's Kotlin version
//configurations.all {
//    resolutionStrategy {
//        eachDependency {
//            if (requested.group == "org.jetbrains.kotlin") {
//                useVersion(libs.versions.kotlin.get())
//            }
//        }
//    }
//}