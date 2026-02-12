plugins {
    alias(libs.plugins.smart.steps.android.library)
    alias(libs.plugins.smart.steps.jvm.ktor)
}

android {
    namespace = "com.ugo.core.data"
}

dependencies {
    implementation(libs.timber)
    implementation(projects.core.domain)
//    implementation(projects.core.database)

}