# exttracker

JVM/Android contract library for the [External Tracker Search Specification (v1.0.0)](https://gist.github.com/Akariusedyeet/ac09da82a24313df47fbf7b405fce689).

Provides `io.github.exttracker.Trackers`, `TrackerSearchSource`, `AnimeTrackerSearchSource`, and consumer R8/ProGuard rules (`META-INF/proguard/exttracker.pro`) with zero transitive runtime dependencies.

## Usage (JitPack)

Add JitPack to your repositories:

```kotlin
maven("https://jitpack.io")
```

Add the dependency with `implementation` (never `compileOnly` in extensions):

```kotlin
implementation("com.github.Akariusedyeet:exttracker:231ccea")
```

For hosts/bridges using a child-first classloader (`ChildFirstPathClassLoader` / `ChildFirstURLClassLoader`), delegate `io.github.exttracker.*` to the parent classloader:

```kotlin
if (name != null && name.startsWith("io.github.exttracker.")) {
    return super.loadClass(name, resolve)
}
```
