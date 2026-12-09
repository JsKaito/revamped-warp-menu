plugins {
    id("net.fabricmc.fabric-loom") version "1.19.3"
    kotlin("jvm") version "2.4.21"
}

val mcVersion = "26.3"
val javaTarget = 25
val fabricLoaderVersion = "0.20.1"
val fabricApiVersion = "0.167.0+26.3"
val fabricLanguageKotlinVersion = "1.14.2+kotlin.2.4.21"
val gsonVersion = "2.15.0"

version = "1.0.0+$mcVersion"
group = "com.revampedwarp"

base {
    archivesName.set("revamped-warp-menu")
}

repositories {
    mavenCentral()
    maven("https://maven.fabricmc.net/") {
        name = "Fabric"
    }
}

dependencies {
    minecraft("com.mojang:minecraft:$mcVersion")
    implementation("net.fabricmc:fabric-loader:$fabricLoaderVersion")
    implementation("net.fabricmc.fabric-api:fabric-api:$fabricApiVersion")
    implementation("net.fabricmc:fabric-language-kotlin:$fabricLanguageKotlinVersion")

    // Minecraft ships Gson at runtime, so it is only needed at compile time.
    compileOnly("com.google.code.gson:gson:$gsonVersion")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(javaTarget))
    }
    withSourcesJar()
}

kotlin {
    jvmToolchain(javaTarget)
}

loom {
    runs {
        removeIf { it.name == "server" }
    }
}

tasks.processResources {
    val properties = mapOf(
        "version" to project.version.toString(),
        "minecraft_version" to mcVersion,
        "loader_version" to fabricLoaderVersion,
        "fabric_api_version" to fabricApiVersion.substringBefore("+"),
    )
    inputs.properties(properties)
    filesMatching("fabric.mod.json") {
        expand(properties)
    }
}

tasks.jar {
    from(rootProject.file("LICENSE")) { rename { "LICENSE_revamped_warp_menu" } }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(javaTarget)
}
