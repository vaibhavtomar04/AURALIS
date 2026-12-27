# AURALIS — Phased Implementation Roadmap

Each stage is independently testable, minimal in scope, and preserves all core playback, provider, database, and multiplatform invariants.

> **Prerequisite for Build Verification:** Install **JDK 17** (Android), **JDK 21** (Desktop / F-Droid), and **Android SDK 37.1** (`ANDROID_HOME`), or execute Gradle verification in GitHub Actions CI. Current host has OpenJDK 25 only.

---

### Stage 1: Branding & Application Identity *(partially applied in working tree)*
- **Files to modify:** `app/build.gradle.kts`, `app/src/main/res/values/donottranslate.xml`, `app/src/main/res/values/strings.xml`, `app/src/main/res/values/colors.xml`, `app/src/main/res/values/ic_launcher_colors.xml`, `app/src/main/res/drawable/ic_auralis_foreground.xml`, `app/src/main/res/mipmap-anydpi-v26/ic_launcher*.xml`, `app/src/main/res/drawable/levyra_logo.png` *(pending)*, `app/src/main/java/com/luc4n3x/levyra/diagnostics/CrashReport.kt:241` *(pending)*, `app/src/main/java/com/luc4n3x/levyra/viewmodel/DiscoveryFeedController.kt:112` *(pending)*.
- **Dependencies:** None.
- **Expected behavior:** Installs as `AURALIS` (`com.auralis.music`), shows AURALIS adaptive icon and `#090B0A` splash background, disables upstream Levyra update checks, keeps `namespace = "com.luc4n3x.levyra"` intact.
- **Acceptance criteria:** Zero user-facing `Levyra` labels in launcher, widgets, Android Auto, splash, or HTTP User-Agent; `applicationId` distinct from upstream.
- **Verification:**
  - XML parse validation of all modified resource files.
  - `./gradlew :app:assembleDebug`
  - Unit tests covering `BuildConfig` / `DiscoveryFeedController` / `CrashReport`.

### Stage 2: Design System & Theme *(partially applied in working tree)*
- **Files to modify:** `app/src/main/java/com/luc4n3x/levyra/ui/theme/AuralisTheme.kt`, `app/src/main/java/com/luc4n3x/levyra/ui/components/AuralisComponents.kt`, `app/src/main/java/com/luc4n3x/levyra/ui/theme/LevyraTheme.kt`, `app/src/main/java/com/luc4n3x/levyra/ui/theme/LevyraColorScheme.kt`, `app/src/main/java/com/luc4n3x/levyra/ui/OnboardingSetup.kt`, `app/src/main/java/com/luc4n3x/levyra/ui/LevyraApp.kt` (theme fallback line only).
- **Dependencies:** Stage 1.
- **Expected behavior:** New installs default to AURALIS dark-first palette (`#090B0A` / `#111613` / `#19211C` / `#19C37D` / `#C58B60` / `#F4F6F3` / `#A0AAA2`); existing saved theme preferences remain valid.
- **Acceptance criteria:** All M3 surface/accent roles satisfy contrast >= 4.5:1; legacy `levyra_aura` ID still resolves cleanly.
- **Verification:** `./gradlew :app:testDebugUnitTest --tests "*Theme*"` and Compose theme preview inspection.

### Stage 3: Navigation & Home
- **Files to modify:** `ui/DefaultHomeHeaderActions.kt`, `ui/HomeQuickChips.kt`, `ui/HomeExperience.kt`, `ui/NavigationStyles.kt` (token polish only).
- **Dependencies:** Stage 2.
- **Expected behavior:** Atmospheric Home header with `AuralisWordmark`, refined chip/card styling, preserved snapshot-first loading and `HomeInteractionGate` scroll pacing.
- **Acceptance criteria:** No shimmer over cached shelves; playback ticks do not recompose Home shelves; back navigation clears Search query before switching tabs.
- **Verification:** `./gradlew :app:testDebugUnitTest --tests "*Home*" --tests "*TabBackStack*"` and manual scroll check on device/emulator.

### Stage 4: Now Playing & Mini-Player Redesign
- **Files to modify:** `ui/player/LevyraNowPlaying.kt`, `ui/player/PlayerBackdrop.kt`, `ui/MiniPlayer.kt`, `ui/MiniPlayerStyles.kt`.
- **Dependencies:** Stage 2.
- **Expected behavior:** Obsidian + subtle artwork-gradient backdrop, rounded hero artwork with gentle scale feedback, Emerald wavy seekbar, Copper lossless/HQ badge, floating rounded mini-player with live progress.
- **Acceptance criteria:** Zero playback interruptions on expand/collapse; `PlaybackService` and `MediaSession` remain untouched; animations pause when track is paused or reduced-motion is on.
- **Verification:** Manual playback/background/headset/lock-screen regression check; `./gradlew :app:testDebugUnitTest --tests "*Player*" --tests "*MiniPlayer*"`.

### Stage 5: Library & Explore
- **Files to modify:** `ui/library/LevyraLibraryScreen.kt`, `ui/library/DefaultLibraryOverview.kt`, `ui/ExploreEditorial.kt`, `ui/SearchBrowse.kt`, `ui/SearchGlassHeader.kt`.
- **Dependencies:** Stage 2.
- **Expected behavior:** Consistent AURALIS surfaces, filter pills, sorting affordances, and Copper/Emerald listening stats cards across Library, Explore, and Search.
- **Acceptance criteria:** All Library categories (Playlists, Albums, Artists, Songs, Downloads, Favorites, History, Local) remain accessible with clear empty/error states.
- **Verification:** `./gradlew :app:testDebugUnitTest --tests "*Library*" --tests "*Search*" --tests "*Explore*"`.

### Stage 6: Settings, About & Personalization
- **Files to modify:** New `ui/settings/AboutAuralisScreen.kt` (extracted cleanly from `LevyraApp.kt:20500-20533`), `ui/settings/PureDirectSection.kt`, `ui/LevyraYourSoundScreen.kt`.
- **Dependencies:** Stages 1 & 2.
- **Expected behavior:** Branded About AURALIS screen displaying tagline, version, GPL v3.0 license, original LUC4N3X credit, and third-party attributions; no broken upstream avatar/issue links.
- **Acceptance criteria:** All original copyright and open-source notices preserved; Settings & Your Sound retain every existing option.
- **Verification:** `./gradlew :app:testDebugUnitTest --tests "*Settings*"`.

### Stage 7: Desktop Branding & UI *(partially applied in working tree)*
- **Files to modify:** `desktop/app/build.gradle.kts`, `desktop/.../ui/theme/LevyraTheme.kt`, `l10n/desktop/values/strings.xml`, `desktop/app/src/main/resources/icons/levyra.png` *(pending)*, `desktop/packaging/windows/levyra.ico` *(pending)*, `desktop/packaging/macos/levyra.icns` *(pending)*, `desktop/.../ui/i18n/Strings.kt` (verify `appName` value).
- **Dependencies:** Stage 2.
- **Expected behavior:** Desktop packages and launches as `AURALIS` with matching Obsidian/Emerald/Copper dark palette and icon across Windows, Linux, and macOS.
- **Acceptance criteria:** Window title, tray tooltip, installer metadata, and theme match Android AURALIS identity; `libVLC` playback unaffected.
- **Verification:** `./gradlew -p desktop test` and `./gradlew -p desktop :app:compileKotlin`.

### Stage 8: Testing & Regression Fixes
- **Scope:** Full Android unit test suite (765 files), Room migration instrumentation tests (53 files), Desktop test suite (105 files), `git diff --check`, F-Droid/AI quality gates (`python3 scripts/ai_quality_gate.py --profile fast`).
- **Verification commands:**
  ```bash
  python3 scripts/ai_quality_gate.py --profile fast
  ./gradlew :app:testDebugUnitTest :app:lintDebug :app:assembleDebug
  ./gradlew -p desktop test
  ```

### Stage 9: Release Preparation
- **Scope:** Dedicated AURALIS release keystore, signed release APK/AAB & Desktop installers (`.exe`/`.msi`/`.deb`/`.rpm`/`.dmg`), updated `README.md`, `LICENSE` intact, SHA-256 checksums, clean release notes.
- **Verification:** `./gradlew :app:assembleRelease` (with signing secrets configured externally), side-by-side install test on device, and Vault backup/restore smoke test.
