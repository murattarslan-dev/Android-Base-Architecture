plugins {
    id("com.murattarslan.library")
    id("com.murattarslan.quality")
}

android {
    namespace = "com.murattarslan.core.network"
    buildFeatures{
        buildConfig = true
    }
    buildTypes {
        getByName("debug"){
            //buildConfigField("String", "BASE_URL", "\"http://10.0.2.2:8080/api/v1/\"")
            buildConfigField("String", "BASE_URL", "\"http://192.168.254.171:8080/api/v1/\"")
            buildConfigField("String", "VERSION_NAME", "\"${project.properties["versionName"]}\"")
            buildConfigField("String", "VERSION_CODE", "\"${project.properties["versionCode"]}\"")
        }
    }
}

dependencies {
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.ktor.serialization.kotlinx.json)
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.cio)
    implementation(libs.ktor.client.logging)
    implementation(libs.ktor.client.content.negotiation)
}