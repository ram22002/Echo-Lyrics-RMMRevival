package dev.brahmkshatriya.echo.extension

import dev.brahmkshatriya.echo.Extension
import dev.brahmkshatriya.echo.dsl.extension
import dev.brahmkshatriya.echo.models.toFeedPage

/**
 * Echo Wasm entry point for RMM Revival.
 */
@Extension("echo_lyrics_rmmrevival")
val echo_lyrics_rmmrevival = extension {
    val endpoint by settings.text(
        key = RmmRevivalSource.KEY_ENDPOINT,
        title = "API endpoint",
        default = "",
        summary = "Leave blank for https://lyrics.rmmreviv.al/lyrics",
    )
    val lyricsSettings = LyricsSettings(
        strings = mapOf(RmmRevivalSource.KEY_ENDPOINT to { endpoint.value }),
        booleans = mapOf(),
        ints = mapOf(),
    )
    val source: LyricsSource = RmmSource()

    lyrics {
        forTrack { track, _ ->
            source.search(http, track, lyricsSettings).toFeedPage()
        }
        load { lyrics ->
            val loaded = source.load(http, lyrics, lyricsSettings)
            if (loaded.content == null) throw LyricsException("No lyrics available for this candidate")
            loaded
        }
    }
}
