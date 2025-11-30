plugins {
    kotlin("jvm") version "2.2.20"
}

group = "dev.vanadium.kanvas"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation(project(":display"))
}
