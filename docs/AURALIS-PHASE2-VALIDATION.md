# AURALIS — Phase 2 Validation of Phase 1 Findings

**Status:** Planning & Verification Only (no new code changes made during Phase 2)
**Working Tree Note:** Prior to this Phase 2 planning request, initial branding/theme edits were already applied to the local working tree (`applicationId = "com.auralis.music"`, `donottranslate.xml`, `strings.xml`, `colors.xml`, `ic_launcher_colors.xml`, `ic_auralis_foreground.xml`, `mipmap-anydpi-v26/ic_launcher*.xml`, `AuralisTheme.kt`, `AuralisComponents.kt`, `LevyraTheme.kt`, `LevyraColorScheme.kt`, `OnboardingSetup.kt`, `LevyraApp.kt`, `desktop/app/build.gradle.kts`, `desktop/.../LevyraTheme.kt`, `l10n/desktop/values/strings.xml`). Those are noted transparently below and must be reviewed alongside this blueprint before further implementation.

---

## Validation Matrix

| Area | Phase 1 Claim | Status | Direct Source Evidence |
| --- | --- | --- | --- |
| **Android app architecture** | Single-activity Compose app (`:app`), `minSdk = 26`, `targetSdk = 37`, `compileSdk = 37.1`, Media3/ExoPlayer, Room, DataStore, WorkManager, Coil | **Verified** | `app/build.gradle.kts` (`namespace = "com.luc4n3x.levyra"`, `compileSdk 37.1`, `minSdk = 26`, `targetSdk = 37`), `AndroidManifest.xml` (`MainActivity`, `PlaybackService`, `LevyraApplication`) |
| **Desktop app architecture** | JDK 21 Compose Multiplatform app under `desktop/` (`app/`, `core/`, `player/`) using `libVLC` and sharing Android sources via `sharedAndroidSources` | **Verified** | `desktop/app/build.gradle.kts` includes `../app/src/main/java` and `../providers/*/android/src/main/java`; `Main.kt` uses `SwingWindow`, `Tray`, `activeStrings.appName` |
| **Navigation & screen ownership** | Bottom dock (`LevyraAdaptiveDock.kt`, `NavigationStyles.kt`) with `LevyraTab` (`Home`, `Search`, etc.), `TabBackStack.kt`, and `LevyraNowPlaying` sheet | **Verified** | `NavigationStyles.kt:784-1081`, `TabBackStack.kt:5-31`, `ui/player/LevyraNowPlaying.kt`. Note: `LevyraApp.kt` is **>20,500 lines** (monolithic host) |
| **Playback lifecycle** | `PlaybackService.kt` owns audible `ExoPlayer`, `MediaLibrarySession`, `DefaultMediaNotificationProvider`, secondary `transitionPlayer`, and custom `AudioProcessor` chain | **Verified** | `PlaybackService.kt` lines 46-273 (`enhancedAudioProcessor`, `normalizationProcessor`, `autoMixProcessor`, `transitionPlayer`, `transitionNormalization`, `transitionHeadphoneProcessor`) |
| **Provider integrations** | 7 provider source roots (`apple`, `jiosaavn`, `lastfm`, `qobuz`, `spotify`, `tidal`, `youtube`), QuickJS-NG (`vendor/quickjs-ng/`), and remote `config/playback_policy.json` | **Verified** | `app/build.gradle.kts` lines 202-205, `config/playback_policy.json` (rev `2026091901` disables `ANDROID_VR`, prioritizes `REEL_AUDIO` → `REEL_MUXED`), `providers/youtube/android/*` |
| **Doc vs. policy drift** | `docs/ARCHITECTURE.md` says `ANDROID_VR` is priority `0`, while `config/playback_policy.json` disables it | **Verified** | `config/playback_policy.json` (`"ANDROID_VR": { "enabled": false }`, `"ANDROID": { "capabilities": { "player": false } }`) |
| **Database & migrations** | Room v37 (`LEVYRA_DATABASE_VERSION = 37`), 33 entities, 25 DAOs, `exportSchema = true`, explicit migrations | **Verified** | `LevyraDatabase.kt` contains 32 lines matching `::class,` plus trailing `AiTrackLabelEntity::class` (**33 entities**), **25** `abstract fun` DAOs, and **36 explicit migrations** (`MIGRATION_1_2` through `MIGRATION_36_37`) |
| **Theme & skin architecture** | `LevyraPalette` / `LevyraThemes` + HCT tonal `LevyraColorScheme.kt` + 11 pluggable skins under `skins/` | **Verified** | `LevyraTheme.kt`, `LevyraColorScheme.kt`, `app/build.gradle.kts` lines 206-211 |
| **Localization** | 47 languages under `l10n/app/` and `l10n/desktop/` compiled via `gradle/levyra-l10n.gradle.kts` | **Verified** | `(Get-ChildItem l10n/app -Directory).Count == 47`, `(Get-ChildItem l10n/desktop -Directory).Count == 47` |
| **Branding & update mechanisms** | `UPDATE_REPOSITORY` / `UPDATE_LATEST_URL` point to `LUC4N3X/Levyra-deepsound`; additional hardcoded GitHub URLs exist | **Verified (expanded)** | Additional refs found in `CrashReport.kt:241`, `LevyraApp.kt:20500`, `LevyraApp.kt:20533`, `DiscoveryFeedController.kt:112` |
| **Existing tests & build config** | Extensive automated test suite exists | **Verified** | **765** Android unit test files (`app/src/test`), **53** instrumentation tests (`app/src/androidTest`), **105** Desktop test files (`desktop/**/*Test*.kt`). **Build execution:** **Not verified** on this host due to missing JDK 17/21 and Android SDK (only OpenJDK 25 installed) |
| **Runtime behavior / playback quality / UI rendering** | Streaming, FLAC validation, lyrics sync, crossfade, Android Auto, widgets, Desktop `libVLC` | **Partially verified** | Source files and structure verified statically; runtime behavior cannot be verified without JDK 17/21, Android SDK, and device/emulator |

---

## Key Corrections & Refinements to Phase 1

1. **`LevyraApp.kt` Monolith:** Phase 1 described clean separation of screens; in reality, while dedicated screen files exist, `LevyraApp.kt` is over **20,500 lines** long and still contains settings/about/legal UI (e.g., lines 20500–20533). UI changes should be placed in dedicated files rather than expanding `LevyraApp.kt`.
2. **Additional Hardcoded Upstream References:** Phase 1 missed four runtime upstream references:
   - `CrashReport.kt:241` — bug report URL (`https://github.com/LUC4N3X/Levyra-deepsound/issues/new?...`)
   - `LevyraApp.kt:20500` — avatar URL (`https://github.com/LUC4N3X.png`)
   - `LevyraApp.kt:20533` — legal URL (`.../blob/main/docs/legal/LEGAL.md`)
   - `DiscoveryFeedController.kt:112` — HTTP `User-Agent: Levyra/${VERSION_NAME} ( https://github.com/LUC4N3X/Levyra-deepsound )`
3. **Desktop `appName` Source:** Desktop window title and tray tooltip read `activeStrings.appName` (`Main.kt:268`, `Main.kt:440`), defined in `LevyraStrings` (`desktop/.../ui/i18n/Strings.kt`). The underlying compiled l10n catalog still needs `app_name` checked across locales before release.
4. **Build Verification Status:** Only **OpenJDK 25** is installed on this Windows host. Android (`JDK 17` + `Android SDK 37.1`) and Desktop (`JDK 21`) compilation remain **Not verified / BLOCKED** until SDKs are installed or CI runs.
