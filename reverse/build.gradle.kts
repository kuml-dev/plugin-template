plugins {
    kotlin("jvm") version "2.4.0"
    id("org.jlleitschuh.gradle.ktlint") version "14.2.0"
}

group = "com.example"
version = "1.0.0"

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(21)
    explicitApi()
}

dependencies {
    implementation("dev.kuml:kuml-plugin-api-reverse:0.16.0")
    implementation("dev.kuml:kuml-plugin-api-core:0.16.0")
    implementation("dev.kuml:kuml-codegen-reverse-api:0.16.0")
    implementation("dev.kuml:kuml-core-model:0.16.0")
    implementation("dev.kuml:kuml-metamodel-uml:0.16.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
    testImplementation("io.kotest:kotest-runner-junit5:6.1.11")
    testImplementation("io.kotest:kotest-assertions-core:6.1.11")
}

tasks.withType<Test>().configureEach { useJUnitPlatform() }
