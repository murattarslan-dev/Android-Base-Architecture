plugins {
    id("com.murattarslan.library")
    id("com.murattarslan.quality")
}

android {
    namespace = "com.murattarslan.feature.home"
    buildFeatures{
        buildConfig = true
    }
    buildTypes {
        getByName("debug"){
            buildConfigField("String", "BASE_URL", "\"http://10.0.2.2:8080/api/v1/\"")
        }
    }
}

dependencies {
    implementation("androidx.datastore:datastore-preferences:1.2.0")
    implementation(libs.ktor.serialization.kotlinx.json)
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.cio)
    implementation(libs.ktor.client.logging)
    implementation(libs.ktor.client.content.negotiation)
}