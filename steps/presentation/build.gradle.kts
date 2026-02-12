plugins {
    alias(libs.plugins.smart.steps.android.feature.ui)
}

android {
    namespace = "com.ugo.player.presentation"
}

dependencies {
    implementation(libs.coil.compose)
    implementation(libs.google.maps.android.compose)
    implementation(libs.androidx.activity.compose)
    implementation(libs.timber)

    implementation(projects.steps.domain)
    implementation(projects.core.domain)
}