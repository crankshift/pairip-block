plugins {
    alias(libs.plugins.agp.app)
}

android {
    namespace = "io.github.crankshift.pairipblock"
    compileSdk = 37

    defaultConfig {
        applicationId = "io.github.crankshift.pairipblock"
        minSdk = 30
        targetSdk = 37
        versionCode = 1
        versionName = "1.0.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    compileOnly(libs.libxposed.api)
    testImplementation(libs.junit)
}
