plugins {
    kotlin("jvm") version "2.5.0"
    application
}

group = "io.github.halilozel1903"
version = "1.0.0"

kotlin {
    jvmToolchain(21)
}

application {
    mainClass.set("MainKt")
}

tasks.test {
    useJUnitPlatform()
}

dependencies {
    testImplementation(kotlin("test"))
}
