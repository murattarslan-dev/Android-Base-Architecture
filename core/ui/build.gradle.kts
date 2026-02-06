plugins {
    id("com.murattarslan.library")
    id("com.murattarslan.quality")
}

android {
    namespace = "com.murattarslan.core.ui"
}

dependencies {
    implementation(libs.androidx.camera.camera2)
    implementation(libs.androidx.camera.lifecycle)
    implementation(libs.androidx.camera.view)
    implementation(libs.androidx.camera.core)
}