plugins {
    id("com.murattarslan.library")
    id("com.murattarslan.quality")
}

android {
    namespace = "com.murattarslan.feature.profile"
}

dependencies {
    implementation(project(":core:ui"))
    implementation(project(":core:common"))
    implementation(project(":core:network"))
}