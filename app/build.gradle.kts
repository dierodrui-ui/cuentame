plugins {
    id("com.android.application")
}

// Cada compilación en GitHub sube el número de versión, así Android acepta la actualización.
val runNumber = (System.getenv("GITHUB_RUN_NUMBER") ?: "1").toInt()

android {
    namespace = "es.chipmedia.cuentame"
    compileSdk = 35

    defaultConfig {
        applicationId = "es.chipmedia.cuentame"
        minSdk = 21
        targetSdk = 34
        versionCode = runNumber
        versionName = "1.0.$runNumber"
    }

    // Firma fija: todas las versiones se firman igual para poder actualizar encima.
    signingConfigs {
        create("cuentame") {
            storeFile = file("cuentame.keystore")
            storePassword = "cuentame-tv"
            keyAlias = "cuentame"
            keyPassword = "cuentame-tv"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("cuentame")
        }
        debug {
            signingConfig = signingConfigs.getByName("cuentame")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    // Las fuentes .woff2 ya van comprimidas
    androidResources {
        noCompress += listOf("woff2")
    }
}
