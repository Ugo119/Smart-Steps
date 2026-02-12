plugins {
    alias(libs.plugins.smart.steps.android.library)
    alias(libs.plugins.smart.steps.jvm.ktor)
}

android {
    namespace = "com.ugo.player.network"
}

dependencies {
    implementation(projects.core.domain)
    implementation(projects.core.data)
}