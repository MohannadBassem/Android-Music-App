# Android Music App

An Android Java local music player featuring Songs and Albums tabs, album tracklists, and a now-playing screen.

## Key Improvements

- Replaced deprecated `jcenter()` with `mavenCentral()` and added explicit `android:exported` flags for Android 12+
- Migrated storage permissions to `READ_EXTERNAL_STORAGE` (`maxSdkVersion="32"`) + `READ_MEDIA_AUDIO` (Android 13+)
- Fixed permission result bounds crash and infinite re-prompt loop
- Fixed duplicate album list bug (`MusicDuplicateFilter.clear()`) and closed `MediaStore` cursors safely
- Wrapped `MediaMetadataRetriever` calls with try/catch/finally `release()` to prevent crashes and leaks
- Used `getAdapterPosition()` inside RecyclerView click listeners and wired album song clicks to `NowPlayingActivity`
