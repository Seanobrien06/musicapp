plugins {
    kotlin("jvm") version "2.4.21"
    id("org.jetbrains.dokka") version "2.2.0"
    jacoco
    id("org.jlleitschuh.gradle.ktlint") version "14.0.1"
    application
}

group = "setu.ie"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

application {
    mainClass.set("setu.ie.MainKt")
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.jacocoTestReport)
}

ktlint {
    version.set("1.8.0")
}
