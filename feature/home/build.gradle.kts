plugins {
    id("com.murattarslan.library")
    id("com.murattarslan.quality")
}

android {
    namespace = "com.murattarslan.feature.home"
}

dependencies {
    implementation(project(":core:ui"))
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}