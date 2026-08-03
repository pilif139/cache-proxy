plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(ktorLibs.plugins.ktor)
}

group = "com.pilif139"
version = "1.0.0-SNAPSHOT"

application {
    mainClass = "com.pilif139.ApplicationKt"
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation(platform(libs.koin.bom))
    implementation(platform(libs.netty.bom))
    implementation(libs.koin.ktor)
    implementation(libs.koin.logger.slf4j)
    implementation(ktorLibs.server.config.yaml)
    implementation(ktorLibs.server.core)
    implementation(ktorLibs.server.netty)
    implementation(ktorLibs.server.statusPages)
    implementation(ktorLibs.server.callLogging)
    implementation(libs.logback.classic)
    implementation(libs.redisson)
    implementation(libs.dotenv.kotlin)
    implementation(ktorLibs.client.core)
    implementation(ktorLibs.client.cio)
    implementation(ktorLibs.serialization.kotlinx.json)
    implementation("io.netty:netty-resolver-dns-native-macos:osx-aarch64")

    testImplementation(kotlin("test"))
    testImplementation(ktorLibs.server.testHost)
}