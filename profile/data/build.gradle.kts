plugins {
    alias(libs.plugins.smart.steps.android.library)
}

android {
    namespace = "com.ugo.profile.data"
}

dependencies {

    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.androidx.work)
    implementation(libs.koin.android.workmanager)
    implementation(libs.kotlinx.serialization.json)

    implementation(projects.core.database)
    implementation(projects.core.domain)
    implementation(projects.steps.domain)
}