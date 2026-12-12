-dontwarn eu.kanade.tachiyomi.source.model.MangasPage
-dontwarn eu.kanade.tachiyomi.animesource.model.AnimesPage

-keep interface kotlin.coroutines.Continuation { *; }
-keep interface kotlin.coroutines.CoroutineContext { *; }

-keep interface io.github.exttracker.TrackerSearchSource { *; }
-if class * implements io.github.exttracker.TrackerSearchSource
-keep,allowobfuscation class <1> implements io.github.exttracker.TrackerSearchSource
-keepclassmembers class * implements io.github.exttracker.TrackerSearchSource {
    public java.util.Set getSupportedTrackers();
    public java.lang.Object getMangaByTrackerId(java.lang.String, java.lang.String, int, kotlin.coroutines.Continuation);
}

-keep interface io.github.exttracker.AnimeTrackerSearchSource { *; }
-if class * implements io.github.exttracker.AnimeTrackerSearchSource
-keep,allowobfuscation class <1> implements io.github.exttracker.AnimeTrackerSearchSource
-keepclassmembers class * implements io.github.exttracker.AnimeTrackerSearchSource {
    public java.util.Set getSupportedTrackers();
    public java.lang.Object getAnimeByTrackerId(java.lang.String, java.lang.String, int, kotlin.coroutines.Continuation);
}
