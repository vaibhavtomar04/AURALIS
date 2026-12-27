# AURALIS — Codebase Analysis & Transformation Blueprint

**Base Repository:** `LUC4N3X/levyra-deepsound` (`v3.2.13`, `levyraVersionCode=3021300`)
**Target Product:** **AURALIS** — *Your Music. Your Atmosphere.*
**License:** GNU GPL v3.0 (original copyright, license, and third-party attributions retained)

---

## 1. Existing Architecture

Levyra is a multi-module, local-first Kotlin & Compose application targeting **Android 8.0+ (`minSdk = 26`, `targetSdk = 37`, `compileSdk = 37.1`)**, **Android TV**, **Windows**, **Linux**, and **macOS**.

```text
levyra-deepsound/
├── app/                   Android client (:app) — Jetpack Compose, Media3/ExoPlayer, Room, DataStore, WorkManager
├── desktop/               Desktop client (JDK 21, Compose Multiplatform, libVLC)
│   ├── app/               UI, mini player, Windows media keys, Linux MPRIS, macOS Control Center
│   ├── core/              StreamResolver, HQ/FLAC matching, tag readers, stores, account sync
│   └── player/            libVLC wrapper
├── providers/             Per-service source roots included directly into :app (and selectively desktop:core)
│   ├── youtube/           android/, extractor/ (included build), player-analysis/ (:levyra-extraction), js-runtime/ (:levyra-js)
│   ├── jiosaavn/          android/ (up to 320 kbps lane & lyrics), sync/ (CI protocol monitor)
│   ├── apple/android/     Apple Music public catalog, editorial, metadata matching & artwork
│   ├── spotify/android/   Spotify search, charts, clips & YouTube matching
│   ├── qobuz/android/     Qobuz catalog, editorial & magazine
│   ├── tidal/android/     Tidal lossless lane, DASH FLAC & video covers
│   └── lastfm/android/    Last.fm genre charts, similar albums, library & site playlists
├── modules/               Shared JVM & native library modules
│   ├── audio-dsp/         :levyra-audio-dsp — pure Kotlin/JVM SADIE II frontal HRIR headphone DSP
│   ├── native-audio/      :levyra-native-audio — optional FFmpeg 7.1.5 + Oboe 1.11.0 decoder
│   ├── recognition/       :levyra-recognition — Shazam-first + AudD fallback fingerprinting
│   ├── nexus/             Included build — shared contracts, route health, playlist matchers, update core
│   ├── automix/           Included build — beat-matched AutoMix planner (Beat This! / ONNX Runtime)
│   └── baselineprofile/   Android Baseline Profile generator
├── skins/                 11 pluggable UI skins included as :app source roots
├── vendor/quickjs-ng/     Vendored QuickJS-NG amalgamation for JS cipher execution
├── config/                playback_policy.json (remote-updatable strategy & client policy)
└── l10n/                  47-language localization catalogs (app/ and desktop/)
```

### Build & Environment Notes
- **Android (`:app`)** requires **JDK 17** (or JDK 21 for `-PlevyraFdroidBuild=true`) and **Android SDK 37.1**.
- **Desktop (`desktop/`)** requires **JDK 21** and `libVLC` runtime.
- **No external backend required:** All user library data, queues, playlists, listening history, and statistics are persisted locally on-device (Room / DataStore / local Vault backups).
- **Current Machine Environment:** OpenJDK 25 is installed (`C:\Program Files\Eclipse Adoptium\jdk-25.0.5.10002-hotspot\`); JDK 17/21 and Android SDK are not currently installed on this host, so Gradle compilation tasks are currently `BLOCKED` until those SDKs are installed.

---

## 2. Complete Feature Inventory

| Category | Capabilities Found in Source |
| --- | --- |
| **Playback & Audio** | Media3/ExoPlayer (Android), libVLC (Desktop), gapless playback, dual-player equal-power crossfade, AutoMix beta, pitch/speed control, A-B section loop (`SectionLoop.kt`), 10-band graphic EQ (`LevyraEqualizerAudioProcessor.kt`), parametric EQ (`LevyraParametricEqualizerAudioProcessor.kt`), AutoEQ presets, ReplayGain/loudness normalization (`NormalizationAudioProcessor.kt`), SADIE II headphone DSP (`HeadphoneAudioProcessor.kt`), stereo widening (`StereoSpatialAudioProcessor.kt`), true-peak limiter, sleep timer, Gentle Wake alarms, beat-synced FFT visualizer, PureDirect USB/native PCM output |
| **Streaming & HQ Audio** | Multi-client InnerTube extraction + QuickJS-NG decipher + BotGuard PO Tokens, remote compatibility policy (`config/playback_policy.json`), 320 kbps JioSaavn track matching, optional lossless FLAC lanes (`Monochrome`, `Arcod`, `Tidal`, `Kuwo`) with header/bitrate validation |
| **Library & Offline** | Unified local + streamed library, playlists with tags and two-way YT Music sync, favorites, listening history, Queue Spaces, WorkManager offline downloads with muxed MP4 extraction and M4A tagging, personal M3U/JSON collections (`pc:` namespace), Levyra Vault local backup/restore |
| **Lyrics & Discovery** | BetterLyrics TTML word-by-word lyrics, LRCLIB/Kugou/NetEase/JioSaavn line-synced lyrics, YT Music `/browse` & transcript fallback, custom LRC import, latency offset profiles, romanization, translation, personalized Home, Mix Lab, Swipe Samples, genres, Top 100 & city charts, live radio, podcasts, music news, Shazam/AudD recognition |
| **Design & Customization** | Pluggable `LevyraPalette` / `LevyraThemes` system with HCT tonal role generation (`LevyraColorScheme.kt`), 11 skins (`skins/*`), dynamic cover/mood themes, glassmorphism (`Glassmorphism.kt`), 9 Player Deck styles, Theme/Mini-Player/Nav/Widget Studios, Android TV mode |
| **System & Sharing** | Android Auto (`AndroidAutoLibrary.kt`, `LevyraCarAppService`), home screen widgets, Quick Settings tile, Unison local Wi-Fi group listening, Relay P-256 ECDH/AES-256-GCM device handoff & remote control (`feature/relay/`), Last.fm & ListenBrainz scrobbling, on-device stats & Rewind recaps, crash diagnostics (`:diagnostics` process) |

---

## 3. Important Classes & Responsibilities

- **Application & Entry:** `LevyraApplication`, `MainActivity`, `LevyraViewModel` (root state owner), screen-projected ViewModels.
- **Theme & Design System (`app/src/main/java/com/luc4n3x/levyra/ui/theme/`):**
  - `LevyraTheme.kt` — `LevyraPalette` data model, `LevyraThemes` catalog, `MaterialExpressiveTheme` wrapper.
  - `LevyraColorScheme.kt` — HCT tonal role generator converting any `LevyraPalette` into a Material 3 `ColorScheme` with contrast enforcement.
  - `Glassmorphism.kt`, `LevyraType.kt`, `LevyraTypeRhythm.kt`, `LevyraMotion.kt`, `LevyraCardDesign.kt`, `HomeDesign.kt`, `PlayerDesign.kt`.
- **UI Components (`app/src/main/java/com/luc4n3x/levyra/ui/components/`):**
  - `LevyraBrandLogo.kt`, `LevyraAdaptiveDock.kt`, `LevyraSectionHeader.kt`, `LevyraMediaSurfaces.kt`, `LevyraWavySeekbar.kt`, `LevyraSlider.kt`, `LevyraPlayPauseGlyph.kt`, `PlayerControls.kt`, `LevyraShimmer.kt`, `LevyraFilterPill.kt`, `LevyraTrackActionSheet.kt`.
- **Playback (`app/src/main/java/com/luc4n3x/levyra/player/`):**
  - `PlaybackService.kt` — sole owner of audible `ExoPlayer`, `MediaSession`, audio focus, notifications, and custom `AudioProcessor` pipeline.
  - `LevyraPlayer.kt`, `AutoMixPlanner.kt`, `CrossfadeRamp.kt`, `SectionLoop.kt`, `PlaybackRecoveryGuard.kt`, `PlaybackMemoryGuard.kt`.
- **Data & HQ Audio (`app/src/main/java/com/luc4n3x/levyra/data/`):**
  - `LevyraDatabase.kt` — Room database (schema v37, 33 entities, explicit migrations `MIGRATION_1_2` through v37).
  - `hqaudio/HighQualityAudioResolver.kt`, `AlternativeTrackMatcher.kt`, `ProviderCircuitBreaker.kt`, `ProviderStreamValidator.kt`, `FlacStreamInfo.kt`.
- **Providers (`providers/youtube/android/`):**
  - `YoutubePlaybackSecurity.kt`, `LevyraYoutubeSessionPoTokenProvider.kt`, `YoutubeLocalDecoder.kt`, `YoutubePlayerCipher.kt`, `YoutubeMusicWatchRepository.kt`, `YoutubeMusicAccountClient.kt`.
- **Relay (`app/src/main/java/com/luc4n3x/levyra/feature/relay/`):**
  - `RelayEngine.kt`, `RelayCrypto.kt` (P-256 ECDH + HKDF-SHA256 + AES-256-GCM), `RelayProtocol.kt`, `RelayHost.kt`, `AndroidRelayDiscovery.kt`.
- **Desktop (`desktop/`):**
  - `Main.kt`, `DesktopInstanceManager`, `DesktopYoutubeMusicAccounts`, `LocalStreamDecoder`, `DesktopDownloader`, `WindowsMediaKeys`, `LinuxMprisService`, `MacNowPlaying`.

---

## 4. Navigation & Application Flows

- **Android:** Single-activity Jetpack Compose architecture hosted by `MainActivity` with bottom dock navigation (`LevyraAdaptiveDock.kt`), screen-scoped ViewModels projecting immutable state snapshots, and a shared `LevyraNowPlaying` full-screen player sheet layered above the active screen and mini-player.
- **Desktop:** Compose Multiplatform single-window app with sidebar navigation, separate always-on-top mini player window, and `levyra://` deep-link handling.
- **State Flow:** `User input → ViewModel intent → repository / store / player call → immutable snapshot → screen projection → Compose UI`. Playback progress ticks are isolated from broad Home recompositions.

---

## 5. Database Schema

`LevyraDatabase` (`app/src/main/java/com/luc4n3x/levyra/data/local/LevyraDatabase.kt`) is at **version 37** with `exportSchema = true` (schemas in `app/schemas/com.luc4n3x.levyra.data.local.LevyraDatabase/`).

**33 Entities across 25 DAOs:**
- **Library & Playlists:** `FavoriteTrackEntity`, `PlaylistEntity`, `PlaylistTrackEntity`, `PlaylistAlbumEntity`, `PlaylistTagEntity`, `PlaylistTagLinkEntity`, `SavedPlaylistEntity`, `PlaylistSyncEntity`, `LocalMediaEntity`, `PersonalCollectionEntity`, `PersonalCollectionTrackEntity`.
- **Playback & Queue:** `PlaybackQueueItemEntity`, `PlaybackQueueStateEntity`, `QueueSpaceEntity`, `PlaybackSourceMatchEntity`.
- **Offline & Caching:** `DownloadEntity`, `OfflineDownloadTaskEntity`, `LyricsCacheEntity`, `LyricsSelectionEntity`, `MotionArtworkEntity`, `ArtistLoreEntity`.
- **Discovery, History & Stats:** `ListenEventEntity`, `ListenLifetimeTrackEntity`, `ListenLifetimeArtistEntity`, `RecognitionHistoryEntity`, `FollowedArtistEntity`, `ExcludedArtistEntity`, `RecommendationFeedbackEntity`, `BlockedTrackEntity`, `AiTrackLabelEntity`, `PodcastSubscriptionEntity`, `PodcastEpisodeProgressEntity`, `PendingScrobbleEntity`.

**Safety Rule:** Do **not** rename Room table names, entity class names referenced by migrations, column names, DataStore keys, or `@SerialName` fields during rebranding. Keeping internal identifiers stable preserves 100% migration and Vault backup compatibility.

---

## 6. Audio Playback Lifecycle

1. User taps a track → bypasses secondary startup and scroll gates.
2. `PlaybackResolver` checks local/offline files → joins any in-flight `Deferred` → reads `playback_policy.json` → orders strategies by local health.
3. Optional HQ lane (`HighQualityAudioResolver`) checks 320 kbps JioSaavn / lossless FLAC candidates and validates headers/bitrate.
4. Resolved stream URL is wrapped in a `MediaItem` with loudness metadata extras and passed to `PlaybackService` (Media3 `ExoPlayer`).
5. PCM passes through `NormalizationAudioProcessor` → EQ (10-band / parametric) → `HeadphoneAudioProcessor` / `StereoSpatialAudioProcessor` → `TruePeakLimiterAudioProcessor` → audio sink / PureDirect.
6. Near track end in audio mode, a secondary `ExoPlayer` prepares the next track for equal-power crossfade / AutoMix handoff.
7. `MediaSession` synchronizes lock screen, notification, widgets, Quick Settings tile, and Android Auto.

---

## 7. Third-Party Integrations

| Integration | Purpose | Notes |
| --- | --- | --- |
| **YouTube / YouTube Music** | Primary stream extraction, catalog, watch context, optional account sync | Uses `LevyraExtractor` (NewPipe/PipePipe fork), QuickJS-NG, WebView PO Token minting. Public InnerTube client key used in F-Droid builds. |
| **JioSaavn** | Optional 320 kbps audio matching & lyrics | Monitored via `providers/jiosaavn/sync/`. |
| **Apple Music** | Public editorial shelves & artwork | Scrapes `music.apple.com` with no API keys; pinned HTTPS. |
| **Spotify / Deezer / Qobuz / Tidal** | Search, charts, playlist import, optional lossless FLAC | Read-only integrations; Tidal/others require header validation. |
| **BetterLyrics / LRCLIB / Kugou / NetEase / Lyrics.ovh** | Word-by-word TTML and line-synced lyrics | Waterfall fallback with Room caching. |
| **Last.fm / ListenBrainz** | Optional scrobbling, genre charts, similar albums | Public Last.fm key in `app/build.gradle.kts` (`lastFmApiKey`). |
| **SponsorBlock / DeArrow** | Segment skipping & clean video titles | Optional playback enhancements. |
| **Shazam / AudD** | Song recognition | Foreground `MusicRecognitionService`. |
| **AutoEq / SADIE II** | Headphone EQ presets & HRIR spatial impulse responses | Bundled under original licenses. |

---

## 8. Existing Technical Limitations & Observations

1. **Doc vs. Active Policy Drift:** `docs/ARCHITECTURE.md` describes `ANDROID_VR` as priority `0`, while `config/playback_policy.json` (revision `2026091901`) currently sets `"ANDROID_VR": { "enabled": false }`, disables `player` on `ANDROID` and `WEB_EMBEDDED_PLAYER`, and prioritizes `REEL_AUDIO` → `REEL_MUXED`.
2. **Large Localization Surface:** 47 languages live under `l10n/app/` and `l10n/desktop/`. Any string key changes must remain synchronized with Crowdin/l10n compilation (`gradle/levyra-l10n.gradle.kts`).
3. **Branding Coupling in Internal Identifiers:** Package `com.luc4n3x.levyra` is referenced across 1,383+ Kotlin files, Room schemas, ProGuard rules, Android Auto, widgets, and `desktop/app/build.gradle.kts` shared source includes. A blind package rename would break migrations, Room schema validation, and R8 rules; instead, **rebrand the `applicationId`, display names, launcher icons, splash screen, theme palette, desktop package metadata, and user-facing strings** while preserving internal package/schema compatibility.
4. **Update Endpoints:** `app/build.gradle.kts` hardcodes `UPDATE_REPOSITORY = "LUC4N3X/Levyra-deepsound"` and `UPDATE_LATEST_URL` to upstream releases. Should be disabled or pointed to an AURALIS repository before distribution.

---

## 9. Potential Improvements for AURALIS

- **Default Dark-First Emerald/Copper Identity:** Add an `AURALIS` default palette (`#090B0A`, `#111613`, `#19211C`, `#19C37D`, `#C58B60`, `#F4F6F3`, `#A0AAA2`) inside `LevyraThemes` and set it as the default theme for new installs without destroying existing user theme choices.
- **Native Adaptive Brand Assets:** Replace default launcher icons, monochrome/adaptive layers, and TV/desktop splash/icon branding with a clean geometric AURALIS mark matching Deep Emerald `#19C37D` on Obsidian `#090B0A`.
- **Distinctive App Label & Metadata:** Update `app_name`, widget labels, Android Auto titles, ambient dream label, desktop `packageName`/`description`/`menuGroup`, and `applicationId` (`com.auralis.music` in `app/build.gradle.kts` — configurable and isolated from `namespace` so internal R/Room/ProGuard references stay intact).
- **Safe Upstream Update Handling:** Disable automatic upstream Levyra update checks by default on AURALIS builds until an AURALIS release repo is configured.

---

## 10. Branding-Related Files Requiring Modification

| Area | Files | Safe Change Strategy |
| --- | --- | --- |
| **Android strings & labels** | `app/src/main/res/values/donottranslate.xml`, `app/src/main/res/values/strings.xml` | Update `app_name`, `widget_idle_title`, `car_root_title`, `car_home_flow_title`, `ambient_dream_label`, widget studio names, Android Auto subtitles (`Levyra` → `AURALIS`). |
| **Android `applicationId` & build config** | `app/build.gradle.kts` | Change `applicationId` to `com.auralis.music` while keeping `namespace = "com.luc4n3x.levyra"` so all internal imports, Room schemas, and R8 rules remain intact. Update `UPDATE_REPOSITORY` / `UPDATE_LATEST_URL` comments/flags. |
| **Android colors & splash background** | `app/src/main/res/values/colors.xml`, `app/src/main/res/values/ic_launcher_colors.xml`, `app/src/main/res/values/themes.xml` | Update base window/splash colors to `#090B0A` and launcher accent to `#19C37D`. |
| **Android launcher icons** | `app/src/main/res/drawable*/ic_launcher*`, `app/src/main/res/mipmap-anydpi-v26/ic_launcher*.xml` | Replace default foreground/background vector artwork with AURALIS geometric soundwave/disc emblem. |
| **Brand theme & palette** | `app/src/main/java/com/luc4n3x/levyra/ui/theme/LevyraTheme.kt` | Add `AURALIS` palette (`#090B0A`, `#111613`, `#19211C`, `#19C37D`, `#C58B60`, `#F4F6F3`, `#A0AAA2`) and export as `AuralisPalette` / default theme. |
| **Desktop branding & packaging** | `desktop/app/build.gradle.kts` | Update `packageName = "AURALIS"`, `description = "AURALIS Desktop — Your Music. Your Atmosphere."`, Linux `packageName = "auralis"`, macOS `bundleID = "com.auralis.desktop"`, Windows `menuGroup = "AURALIS"`. |
| **Product documentation** | `docs/AURALIS-CODEBASE-ANALYSIS.md`, `docs/AURALIS-TRANSFORMATION.md` | Keep original `LICENSE` and third-party notices intact while documenting AURALIS identity and changes. |
