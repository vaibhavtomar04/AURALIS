# AURALIS — Stage 7 Implementation Summary (Desktop)

**Stage:** Stage 7 — Desktop Branding & UI Transformation
**Scope:** Windows/macOS/Linux application identity, dual protocol handler registration (`auralis://` + `levyra://`), canonical `AppInfo` constants, and Desktop unit test coverage. Zero changes to `libVLC`, Android playback, providers, or database.
**Git State:** Local working tree only — **no commits or pushes made**.

---

## 1. Files Changed in Stage 7

- `desktop/app/src/main/kotlin/com/luc4n3x/levyra/desktop/app/DesktopLinks.kt`
  - Registers **both** `auralis://` (`URL:AURALIS Protocol`) and `levyra://` (`URL:AURALIS Legacy Protocol`) Windows registry handlers.
  - Resolves `AURALIS.exe` first, with fallback to legacy `Levyra.exe`.
  - Dual deep-link routing (`auralis://` and `levyra://`) verified in `DesktopLinkRouter`.
- `desktop/app/src/main/kotlin/com/luc4n3x/levyra/desktop/app/AppInfo.kt`
  - Added `APP_NAME = "AURALIS"`, `TAGLINE = "Your Music. Your Atmosphere."`, `LICENSE_LABEL = "GNU GPL v3.0"`, and `ATTRIBUTION = "Based on Levyra by LUC4N3X"`.
- `desktop/app/src/test/kotlin/com/luc4n3x/levyra/desktop/app/AuralisDesktopStage7Test.kt`
  - Verifies `AppInfo` identity/attribution constants and dual `auralis://` / `levyra://` launch routing.

### Prior Desktop Branding & Theme Changes (Preserved from Stages 1–3)
- `desktop/app/build.gradle.kts` — `packageName = "AURALIS"`, `description = "AURALIS Desktop — Your Music. Your Atmosphere."`, Linux `packageName = "auralis"`, macOS `bundleID = "com.auralis.desktop"`, macOS `CFBundleURLSchemes` (`auralis`, `levyra`), Windows `menuGroup = "AURALIS"`.
- `desktop/app/src/main/kotlin/com/luc4n3x/levyra/desktop/app/ui/theme/LevyraTheme.kt` — `DarkColors`, `cyan`/`violet`/`pink`/`deepBlue` getters, `inversePrimary`, and `LocalAccentColor` aligned to AURALIS Obsidian / Deep Emerald / Muted Copper.
- `desktop/app/src/main/resources/icons/levyra.png`, `desktop/packaging/windows/levyra.ico`, `desktop/packaging/macos/levyra.icns` — replaced with AURALIS binary icon assets.
- `l10n/desktop/values/strings.xml` — English desktop strings rebranded to `AURALIS`.

---

## 2. Existing Desktop Architecture & Integrations Preserved

- **Layout:** `LevyraRoot.kt` retains the desktop-native sidebar (`LevyraSidebar`), flexible main content area (Home, Explore, Search, Library, Local Music, Radio, Podcasts, Moods, Curated Playlists, Settings), persistent bottom `PlayerBar`, and collapsible `QueuePanel`.
- **Playback:** `libVLC` wrapper (`desktop:player`) and `PlaybackController` untouched.
- **OS integrations:** `WindowsMediaKeys`, `LinuxMprisService`, `MacNowPlaying`, `MacDesktopIntegration`, `MacWindowChrome`, and `DesktopInstanceManager` untouched.
- **Attribution & License:** GPL v3.0, original `LUC4N3X` copyright notices, and third-party notices preserved.
