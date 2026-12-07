plugins {
    id("gg.ginco.hygradle")
    kotlin("jvm") version "2.3.21"
}

version = "1.0.0"

hytale {
    group = "HytaleThankmas"
    name = "TriggerServerTransfer"
    description = "TriggerVolume effect that sends players to another server when triggered"
    mainClass = "com.hytalethankmas.triggerservertransfer.TriggerServerTransferPlugin"
    author("Hytale Thankmas Team")

    bundleDependencies = true
    includesAssetPack = true

    depends("Hytale:TriggerVolumes", "*")
}

tasks.named<Jar>("jar") {
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

repositories {
    mavenCentral()
}
