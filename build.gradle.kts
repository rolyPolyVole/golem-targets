plugins {
    id("net.fabricmc.fabric-loom") version "1.20-SNAPSHOT"
    id("me.modmuss50.mod-publish-plugin") version "2.2.1"
    id("maven-publish")
}

group = project.property("maven_group") as String

version = ProcessBuilder("git", "describe", "--tags", "--always", "--dirty")
    .directory(project.projectDir)
    .start()
    .inputStream
    .bufferedReader()
    .readText()
    .trim() + "+${project.property("minecraft_version")}"

base {
    archivesName.set(project.property("archives_base_name") as String)
}

val targetJavaVersion = 25
java {
    toolchain.languageVersion = JavaLanguageVersion.of(targetJavaVersion)
    withSourcesJar()
}

loom {
    mods {
        register("golem-targets") {
            sourceSet("main")
        }
    }

    runs {
        named("client") {
            programArgs(listOf("--username", "rolyPolyVole"))
        }
    }
}

repositories {
    maven("https://maven.fabricmc.net/")
    maven("https://oss.sonatype.org/content/repositories/snapshots/")
}

dependencies {
    minecraft("com.mojang:minecraft:${project.property("minecraft_version")}")
    implementation("net.fabricmc:fabric-loader:${project.property("loader_version")}")

    testImplementation("net.fabricmc:fabric-loader-junit:${project.property("loader_version")}")
}

tasks.test {
    useJUnitPlatform()
}

tasks.processResources {
    inputs.property("version", project.version)
    inputs.property("minecraft_version", project.property("minecraft_version"))
    inputs.property("loader_version", project.property("loader_version"))
    filteringCharset = "UTF-8"

    filesMatching("fabric.mod.json") {
        expand(
            "version" to project.version,
            "minecraft_version" to project.property("minecraft_version")!!,
            "loader_version" to project.property("loader_version")!!
        )
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(targetJavaVersion)
}

tasks.jar {
    from("LICENSE") {
        rename { "${it}_${project.base.archivesName.get()}" }
    }
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            artifactId = project.property("archives_base_name") as String
            from(components["java"])
        }
    }

    repositories {
    }
}

val supportedMinecraftVersions = listOf("26.4", "26.4.1")

publishMods {
    file.set(tasks.jar.flatMap { it.archiveFile })
    changelog.set(providers.gradleProperty("changelog"))
    type.set(STABLE)
    modLoaders.add("fabric")
    dryRun.set(!providers.gradleProperty("modrinth_token").isPresent || !providers.gradleProperty("curseforge_token").isPresent)

    modrinth {
        projectId.set("RRrmlD18")
        accessToken.set(providers.gradleProperty("modrinth_token"))
        displayName.set("Golem Targets ${project.version.toString().substringBefore("+")}")
        projectDescription.set(providers.fileContents(layout.projectDirectory.file("README.md")).asText)
        minecraftVersions.addAll(supportedMinecraftVersions)
    }

    curseforge {
        projectId.set("1511133")
        accessToken.set(providers.gradleProperty("curseforge_token"))
        displayName.set(file.map { it.asFile.name })
        minecraftVersions.addAll(supportedMinecraftVersions)
        client.set(true)
        server.set(true)
    }
}
