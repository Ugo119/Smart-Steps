plugins {
    alias(libs.plugins.smart.steps.android.library)
    alias(libs.plugins.smart.steps.android.room)
}

android {
    namespace = "com.ugo.core.database"
}

dependencies {
    implementation(libs.org.mongodb.bson)
    implementation(projects.core.domain)
}