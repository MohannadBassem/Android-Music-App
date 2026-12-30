<div align="center">
  <h1>🎵 Android Music App</h1>
  <p>A native Android Java local music player featuring Songs and Albums tabs, album tracklists, embedded artwork loading, and a now-playing screen.</p>

  <p>
    <img src="https://img.shields.io/badge/Android-Java-3DDC84?style=for-the-badge&logo=android&logoColor=black" alt="Android" />
    <img src="https://img.shields.io/badge/Media-RecyclerView_%26_Glide-10B981?style=for-the-badge" alt="Glide" />
    <img src="https://img.shields.io/badge/Gradle-Maven_Central-02303A?style=for-the-badge&logo=gradle&logoColor=white" alt="Gradle" />
  </p>
</div>

---

## ✨ Features

- **Songs & Albums Library** — Scans local device audio via `MediaStore` with deduplicated album lists
- **Android 13+ Ready Permissions** — Uses `READ_MEDIA_AUDIO` on Android 13+ and `READ_EXTERNAL_STORAGE` (`maxSdkVersion="32"`) on older versions, without infinite re-prompt loops
- **Album Tracklists** — Tap any album to browse its songs and launch straight into `NowPlayingActivity`
- **Safe Artwork Loading** — `MediaMetadataRetriever` wrapped in `try/catch/finally release()` with Glide fallback artwork
- **Leak & Crash Fixes** — Closed `MediaStore` cursors via try-with-resources, bounds-checked `grantResults`, and used `getAdapterPosition()` inside `RecyclerView` click listeners

---

## 🗂️ Key Files

```text
app/src/main/
├── AndroidManifest.xml                   # Android 13+ permissions & exported flags
├── java/.../
│   ├── MainActivity.java                 # Permission flow, MediaStore scan & tabs
│   ├── FragmentSong.java                 # Songs RecyclerView tab
│   ├── FragmentAlbum.java                # Albums RecyclerView tab
│   ├── albummusiclist.java               # Album detail tracklist activity
│   ├── NowPlayingActivity.java           # Playback controls, shuffle & repeat
│   ├── TheAdapterOfMusic.java            # Songs list adapter
│   ├── TheAdapterOfAlbum.java            # Albums grid adapter
│   └── TheAdapterOfAlbumTab.java         # Clickable album tracklist adapter
└── res/layout/
```

---

## 🚀 Setup

1. Clone this repository and open it in **Android Studio**.
2. Sync Gradle (migrated from deprecated `jcenter()` to `mavenCentral()`).
3. Run on a device or emulator with audio files stored locally.
