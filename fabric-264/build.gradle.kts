import dev.booky.betterview.gradle.BetterViewVersionExt

plugins {
    id("betterview.fabric-official")
}

dependencies {
    // required to compile as some of our dependencies use fabric-api, which injects into certain vanilla classes
    compileOnly(platform("net.fabricmc.fabric-api:fabric-api:0.169.2+26.4"))
    compileOnly("net.fabricmc.fabric-api:fabric-networking-api-v1")
    // only needed for the dev run, the final mod bundles these into the jar
    localRuntime(libs.caffeine)
    localRuntime(libs.configurate.yaml)
}

configure<BetterViewVersionExt> {
    versionName = "26.4"
    languageVersion = JavaLanguageVersion.of(25)
}
