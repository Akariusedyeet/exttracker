package io.github.exttracker

import eu.kanade.tachiyomi.animesource.model.AnimesPage
import eu.kanade.tachiyomi.source.model.MangasPage

/**
 * Canonical lowercase ASCII tracker identifiers.
 * Strings are used instead of an enum to preserve binary compatibility across versions.
 */
object Trackers {
    // Shared (manga and anime)
    const val ANILIST = "anilist"
    const val MYANIMELIST = "mal"
    const val KITSU = "kitsu"
    const val SHIKIMORI = "shikimori"
    const val BANGUMI = "bangumi"
    const val ANIME_PLANET = "animeplanet"

    // Manga / novel
    const val MANGAUPDATES = "mangaupdates"
    const val MANGABAKA = "mangabaka"
    const val NOVELUPDATES = "novelupdates"

    // Anime / media
    const val ANIDB = "anidb"
    const val SIMKL = "simkl"
    const val IMDB = "imdb"
    const val TMDB = "tmdb"
}

/**
 * Optional interface for a CatalogueSource that supports lookup by external tracker ID.
 */
interface TrackerSearchSource {
    /**
     * Canonical tracker IDs (from [Trackers]) supported by this source.
     * Must be constant and must not perform network I/O.
     *
     * Use an order-preserving set (e.g. `linkedSetOf(...)`), ordered from the
     * most reliable or native tracker to the least reliable. Hosts use this order
     * to decide which lookups to try first and to avoid unnecessary requests.
     */
    val supportedTrackers: Set<String>

    /**
     * Looks up manga/novel entries on this source that match an external tracker ID.
     *
     * @param tracker Canonical tracker identifier (e.g. [Trackers.ANILIST]).
     * @param externalId Trimmed, non-empty ID in the tracker's canonical format. Never a URL.
     * @param page 1-indexed page number. Pass 1 for the initial lookup; values below 1 must return an empty page.
     * @return A [MangasPage] of matching entries, or `MangasPage(emptyList(), false)` if there is no match or the tracker is unsupported.
     */
    suspend fun getMangaByTrackerId(
        tracker: String,
        externalId: String,
        page: Int,
    ): MangasPage
}

/**
 * Optional interface for an AnimeCatalogueSource that supports lookup by external tracker ID.
 */
interface AnimeTrackerSearchSource {
    /**
     * Canonical tracker IDs (from [Trackers]) supported by this source.
     * Must be constant and must not perform network I/O.
     *
     * Use an order-preserving set (e.g. `linkedSetOf(...)`), ordered from the
     * most reliable or native tracker to the least reliable.
     */
    val supportedTrackers: Set<String>

    /**
     * Looks up anime/media entries on this source that match an external tracker ID.
     *
     * @param tracker Canonical tracker identifier (e.g. [Trackers.ANILIST]).
     * @param externalId Trimmed, non-empty ID in the tracker's canonical format. Never a URL.
     * @param page 1-indexed page number. Pass 1 for the initial lookup; values below 1 must return an empty page.
     * @return An [AnimesPage] of matching entries, or `AnimesPage(emptyList(), false)` if there is no match or the tracker is unsupported.
     */
    suspend fun getAnimeByTrackerId(
        tracker: String,
        externalId: String,
        page: Int,
    ): AnimesPage
}
