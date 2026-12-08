import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import net.minecrell.pluginyml.bukkit.BukkitPluginDescription
import xyz.jpenilla.runpaper.RunPaperExtension
import xyz.jpenilla.runpaper.task.RunServer

plugins {
    com.gradleup.shadow
    net.minecrell.`plugin-yml`.bukkit
    xyz.jpenilla.`run-paper`
    id("betterview.publishing")
}

dependencies {
    compileOnly(libs.paper.api.base)

    // include paper common subproject
    implementation(projects.paperCommon)
    // include paper nms subprojects
    rootProject.subprojects
        .filter { it.name.matches("^paper-\\d+$".toRegex()) }
        .forEach { runtimeOnly(it) }

    // download caffeine caching library on runtime
    library(libs.caffeine)
    // ensure this library is loaded at runtime
    library(libs.configurate.yaml)
}

tasks.withType<Jar> {
    manifest.attributes(
        mapOf(
            "paperweight-mappings-namespace" to "mojang"
        )
    )
    // this isn't a fabric mod, exclude this
    exclude("fabric.mod.json")
}

tasks.withType<ShadowJar> {
    mergeServiceFiles()
    filesMatching("META-INF/services/**") {
        duplicatesStrategy = DuplicatesStrategy.INCLUDE
    }

    // relocate shaded dependencies
    mapOf(
        "org.bstats" to "bstats"
    ).forEach { (key, value) ->
        relocate(key, "${project.group}.libs.$value")
    }
}

val finalJar = tasks.register<Copy>("finalJar") {
    from(tasks.named<ShadowJar>("shadowJar")) {
        rename { it.replace("-all", "") }
    }
    destinationDir = rootProject.layout.buildDirectory.dir("libs").get().asFile
}

tasks.named("assemble") {
    dependsOn(finalJar)
}

configure<BukkitPluginDescription> {
    name = rootProject.name
    main = "${project.group}.BetterViewPlugin"
    description = "Extends the normal server view distance without sacrificing server performance"
    authors = listOf("booky10")
    website = "https://minceraft.dev/betterview"
    apiVersion = "1.21.1"
    foliaSupported = true
}

configure<RunPaperExtension> {
    folia.registerTask()
}

val testVersion = "26.4"
val testJavaVersion = 25

tasks.withType<RunServer> {
    minecraftVersion(testVersion)
    runDirectory = runDirectory.get().dir(testVersion)
    javaLauncher = javaToolchains.launcherFor {
        languageVersion = JavaLanguageVersion.of(testJavaVersion)
    }
}
