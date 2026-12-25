import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    // AGP 9 不再接受 kotlin-android 插件，但 Compose 仍需显式应用编译插件
    alias(libs.plugins.kotlin.compose)
}

// 签名：优先读项目根目录 signing.properties，其次读环境变量（CI 注入）；两者都没有时不创建 release 配置，
// buildTypes 里会回退到 debug 签名。PR 构建拿不到 secrets，自然就是 debug 签名，不会泄露密钥。
val signingPropsFile = rootProject.file("signing.properties")
val signingProps: Map<String, String> = if (signingPropsFile.exists()) {
    val props = Properties().apply { signingPropsFile.inputStream().use { load(it) } }
    props.stringPropertyNames().associateWith { props.getProperty(it) }
} else {
    emptyMap()
}
val envSigning: Map<String, String> = listOf(
    "SIGNING_STORE_FILE" to "storeFile",
    "SIGNING_STORE_PASSWORD" to "storePassword",
    "SIGNING_KEY_ALIAS" to "keyAlias",
    "SIGNING_KEY_PASSWORD" to "keyPassword",
).associate { (env, _) -> env to (System.getenv(env) ?: "") }

android {
    namespace = "com.byd.lite"
    // Miuix 0.9.4 / COUI 2.3.0 的 AAR 元数据要求 compileSdk >= 37
    compileSdk = 37

    defaultConfig {
        applicationId = "com.byd.lite"
        minSdk = 31
        targetSdk = 37
        versionCode = 28
        versionName = "2.3.4"
    }

    buildFeatures {
        buildConfig = true
        compose = true
    }

    signingConfigs {
        if (signingProps.isNotEmpty()) {
            create("release") {
                storeFile = signingProps["storeFile"]?.takeIf { it.isNotBlank() }?.let { rootProject.file(it) }
                storePassword = signingProps["storePassword"]
                keyAlias = signingProps["keyAlias"]
                keyPassword = signingProps["keyPassword"]
                enableV1Signing = true
                enableV2Signing = true
                enableV3Signing = true
                enableV4Signing = true
            }
        } else {
            val envFile = envSigning["SIGNING_STORE_FILE"]?.takeIf { it.isNotBlank() }
            if (envFile != null && envSigning["SIGNING_STORE_PASSWORD"]?.isNotBlank() == true) {
                create("release") {
                    storeFile = rootProject.file(envFile)
                    storePassword = envSigning["SIGNING_STORE_PASSWORD"]
                    keyAlias = envSigning["SIGNING_KEY_ALIAS"]
                    keyPassword = envSigning["SIGNING_KEY_PASSWORD"]
                    enableV1Signing = true
                    enableV2Signing = true
                    enableV3Signing = true
                    enableV4Signing = true
                }
            }
        }
    }

    buildTypes {
        release {
            // 2.0 首发不启用代码压缩，保证与 v1.x 行为一致；后续版本再评估
            isMinifyEnabled = false
            isShrinkResources = false
            signingConfig = signingConfigs.findByName("release") ?: signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    packaging {
        resources {
            excludes += setOf(
                "META-INF/LICENSE*",
                "META-INF/*.version",
                "kotlin-tooling-metadata.json",
                "META-INF/AL2.0",
                "META-INF/LGPL2.1",
            )
        }
    }
}

dependencies {
    // 双 UI 风格：Miuix（HyperOS 设计语言）+ COUI（ColorOS 17 设计语言）
    implementation(libs.miuix.ui)
    implementation(libs.miuix.preference)
    implementation(libs.coui.ui)
    implementation(libs.coui.preference)

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")
    implementation("androidx.compose.material:material-icons-extended:1.7.8")
}
