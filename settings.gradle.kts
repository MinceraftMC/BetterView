enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "BetterView"

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

include("api", "common")

include("paper-common", "paper")
sequenceOf("1.21.1", "1.21.3", "1.21.4", "1.21.5", "1.21.9", "1.21.11", "26.1", "26.3", "26.4")
    .map { it.replace(".", "") }
    .forEach { include("paper-$it") }

sequenceOf("1.21.1", "1.21.3", "1.21.4", "1.21.5", "1.21.7", "1.21.9", "1.21.11", "26.1", "26.3", "26.4")
    .map { it.replace(".", "") }
    .forEach { include("fabric-$it") }
include("fabric")
