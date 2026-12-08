import dev.booky.betterview.gradle.BetterViewVersionExt

plugins {
    id("betterview.paper")
}

configure<BetterViewVersionExt> {
    versionName = "26.4"
    languageVersion = JavaLanguageVersion.of(25)
}

// strange thing paper now does, why didn't they just completely separate this?
configurations.configureEach {
    resolutionStrategy.capabilitiesResolution {
        withCapability("org.spongepowered:configurate-core") {
            select("org.spongepowered:configurate-core:${libs.versions.configurate.get()}")
        }
    }
}
