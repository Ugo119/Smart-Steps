plugins {
    alias(libs.plugins.smart.steps.android.library.compose)
}

android {
    namespace = "com.ugo.core.presentation.designsystem"
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    debugImplementation(libs.androidx.compose.ui.tooling)
    api(libs.androidx.compose.material3)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.material)
}