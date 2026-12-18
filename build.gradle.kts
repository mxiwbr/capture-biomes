plugins {
    id("java")
    id("com.gradleup.shadow") version "9.3.1"
}

group = "io.github.mxiwbr"
version = "1.0.3"

repositories {
    maven("https://nexus.frengor.com/repository/public/")
    maven {
        name = "papermc"
        url = uri("https://repo.papermc.io/repository/maven-public/")
    }
    mavenCentral()
}

dependencies {

    // compile only if all features are available in 1.21.5 (plugin works 1.21.5 and newer)
    compileOnly("io.papermc.paper:paper-api:1.21.5-R0.1-SNAPSHOT")
    
    // bStats
    implementation("org.bstats:bstats-bukkit:3.2.1")

    // UltimateAdvancementAPI
    implementation("com.frengor:ultimateadvancementapi-shadeable:3.0.0-beta-4:mojang-mapped-legacy")

    // string utilities
    implementation("org.apache.commons:commons-text:1.10.0")

    // Lombok
    compileOnly("org.projectlombok:lombok:1.18.30")
    annotationProcessor("org.projectlombok:lombok:1.18.30")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

tasks.shadowJar {

    // Removes the "-all" from the file name
    archiveClassifier.set("")

    manifest {
        attributes["paperweight-mappings-namespace"] = "mojang"
    }

    configurations = project.configurations.runtimeClasspath.map { setOf(it) }

    // Relocate libraries
    relocate("org.bstats", "${project.group}.libs.bstats")
    relocate("org.apache.commons.text", "${project.group}.libs.commonstext")
    relocate("org.apache.commons.lang3", "${project.group}.libs.commonslang3")
    relocate("com.fren_gor.ultimateAdvancementAPI","${project.group}.libs.com.fren_gor.ultimateAdvancementAPI")

    // Minimize to reduce file size
    minimize {
        exclude(dependency("com.frengor:.*:.*"))
    }
}