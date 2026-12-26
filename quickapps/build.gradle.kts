import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.byd.lite.quickapp"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.byd.lite.quickapp"
        minSdk = 31
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    flavorDimensions += "cmd"
    productFlavors {
        create("ac") {
            dimension = "cmd"
            applicationId = "com.byd.lite.ac"
            resValue("string", "quickapp_name", "开空调")
            buildConfigField("String", "CMD", "\"1003\"")
        }
        create("off") {
            dimension = "cmd"
            applicationId = "com.byd.lite.off"
            resValue("string", "quickapp_name", "熄火")
            buildConfigField("String", "CMD", "\"1009\"")
        }
    }

    buildFeatures {
        buildConfig = true
        resValues = true
    }

    buildTypes {
        release {
            val rootProps = rootProject.file("signing.properties")
            if (rootProps.exists()) {
                val props = Properties().apply { rootProps.inputStream().use { load(it) } }
                signingConfig = signingConfigs.create("release") {
                    storeFile = rootProject.file(props.getProperty("storeFile"))
                    storePassword = props.getProperty("storePassword")
                    keyAlias = props.getProperty("keyAlias")
                    keyPassword = props.getProperty("keyPassword")
                }
            } else {
                val envFile = System.getenv("SIGNING_STORE_FILE")
                if (envFile != null && envFile.isNotBlank() && System.getenv("SIGNING_STORE_PASSWORD")?.isNotBlank() == true) {
                    signingConfig = signingConfigs.create("release") {
                        storeFile = rootProject.file(envFile)
                        storePassword = System.getenv("SIGNING_STORE_PASSWORD")
                        keyAlias = System.getenv("SIGNING_KEY_ALIAS")
                        keyPassword = System.getenv("SIGNING_KEY_PASSWORD")
                    }
                }
            }
            isMinifyEnabled = false
        }
    }
}
