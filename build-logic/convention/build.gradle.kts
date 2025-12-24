plugins {
    `kotlin-dsl`
}

group = "com.murattarslan.convention"

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.ksp.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidLibrary") {
            id = "com.murattarslan.library"
            implementationClass = "AndroidLibraryConventionPlugin"
        }
        register("androidQuality") {
            id = "com.murattarslan.quality"
            implementationClass = "AndroidQualityConventionPlugin"
        }
    }
}