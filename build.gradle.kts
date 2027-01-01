plugins {
    id("dev.brahmkshatriya.echo.wasm") version "1.1.1"
}

echoExtensionRepo {
    packageId = "dev.brahmkshatriya.echo.extension.echo_lyrics_rmmrevival"
    version = "1.1.2"
    versionCode = 3
    minEchoVersion = "0.1.0"
    author("ram22002", "https://github.com/ram22002")
    repoUrl = "https://github.com/ram22002/Echo-Lyrics-RMMRevival"
    license = "GPL-3.0"

    extension("echo_lyrics_rmmrevival") {
        name = "RMM Revival"
        description = "RMM Revival lyrics resolved through the public iTunes identifier."
        icon = "icon.png"
        tags("lyrics")

        permissions {
            http("itunes.apple.com", "lyrics.rmmreviv.al")
        }
    }
}
