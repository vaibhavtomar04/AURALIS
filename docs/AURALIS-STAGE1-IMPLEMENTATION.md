# AURALIS — Stage 1 Implementation Summary

**Stage:** Stage 1 — Branding and Identity Cleanup
**Scope:** Application identity, dual deep links, upstream URL isolation, About/Legal extraction, AURALIS splash/launcher/desktop icons, and GitHub Actions CI workflows.
**Git State:** Local working tree only — **no commits or pushes made**.

---

## 1. Files Changed in Stage 1 (New & Modified)

### New Stage 1 Files
- `app/src/main/java/com/luc4n3x/levyra/ui/settings/AboutAuralisScreen.kt` — Extracted `AboutAuralisFooter` with AURALIS wordmark, tagline (`Your Music. Your Atmosphere.`), version, GPL v3.0 notice, and `Based on Levyra by LUC4N3X` attribution.
- `.github/workflows/auralis-android-ci.yml` — Android CI workflow (`JDK 17`, `:app:assembleDebug`, `:app:testDebugUnitTest`, and API 34 emulator instrumentation test job).
- `.github/workflows/auralis-desktop-ci.yml` — Desktop CI workflow (`JDK 21`, `:app:compileKotlin`, `test`).
- `docs/AURALIS-STAGE1-IMPLEMENTATION.md`
- `docs/AURALIS-STAGE1-TEST-REPORT.md`

### Modified Stage 1 Files
- `app/src/main/java/com/luc4n3x/levyra/diagnostics/CrashReport.kt` — Added optional `issuesBaseUrl: String = ""` to `crashIssueDraft(...)`; defaults to empty URL so crash reports are **never** routed to upstream `LUC4N3X/Levyra-deepsound`.
- `app/src/main/java/com/luc4n3x/levyra/viewmodel/DiscoveryFeedController.kt` — Changed HTTP `User-Agent` from `Levyra/${VERSION_NAME} ( https://github.com/LUC4N3X/Levyra-deepsound )` to `AURALIS/${VERSION_NAME}`.
- `app/src/main/java/com/luc4n3x/levyra/ui/LevyraApp.kt` — Replaced 96-line `SettingsHubFooter` with a 1-line delegation to `AboutAuralisFooter`.
- `app/src/main/AndroidManifest.xml` — Added `auralis://playlist` and `auralis://jam` intent filters alongside `levyra://playlist` and `levyra://jam`.
- `app/src/main/java/com/luc4n3x/levyra/LevyraLaunchActions.kt` — Accepts both `auralis://jam` and `levyra://jam` (normalizing `auralis://` to `levyra://` before `JamSessionCode.parse`).
- `desktop/app/src/main/kotlin/com/luc4n3x/levyra/desktop/app/DesktopLinks.kt` — Accepts both `auralis://` and `levyra://` links.
- `desktop/app/build.gradle.kts` — Added `<string>auralis</string>` alongside `<string>levyra</string>` in macOS `CFBundleURLSchemes`.
- `app/src/main/res/drawable/levyra_logo.png` — Replaced with 512×512 transparent AURALIS geometric mark (Emerald `#19C37D`, Copper `#C58B60`, ivory dot).
- `desktop/app/src/main/resources/icons/levyra.png` — Replaced with 512×512 Obsidian rounded-square AURALIS icon.
- `desktop/packaging/windows/levyra.ico` — Replaced with multi-size (16/32/48/64/128/256) PNG-in-ICO AURALIS icon.
- `desktop/packaging/macos/levyra.icns` — Replaced with valid Apple ICNS (`ic07`/`ic08`/`ic09`) AURALIS icon.

### Pre-Existing Phase 2/3 Working-Tree Changes Preserved Untouched
All earlier branding/theme files (`app/build.gradle.kts`, `donottranslate.xml`, `strings.xml`, `colors.xml`, `ic_launcher_colors.xml`, `ic_auralis_foreground.xml`, `mipmap-anydpi-v26/ic_launcher*.xml`, `AuralisTheme.kt`, `AuralisComponents.kt`, `LevyraTheme.kt`, `LevyraColorScheme.kt`, `OnboardingSetup.kt`, `desktop/.../LevyraTheme.kt`, `l10n/desktop/values/strings.xml`, and Phase 1/2 docs) were preserved intact.

---

## 2. Files Intentionally Left Untouched

- `app/src/main/java/com/luc4n3x/levyra/player/PlaybackService.kt` and all `*AudioProcessor.kt` files
- `providers/*` (YouTube, JioSaavn, Apple, Spotify, Qobuz, Tidal, Last.fm)
- `config/playback_policy.json`
- `app/src/main/java/com/luc4n3x/levyra/data/local/LevyraDatabase.kt`, all Room entities/DAOs, all 36 migrations, and `app/schemas/`
- `LICENSE`, `REUSE.toml`, `LICENSES/`, `THIRD_PARTY_NOTICES.md`
- Gradle wrapper, AGP, Kotlin, Compose, and dependency versions

---

## 3. Vault Migration Procedure (Side-by-Side Install)

Because AURALIS uses `applicationId = "com.auralis.music"` (separate from Levyra's `com.luc4n3x.levyra`):
1. Open **Levyra** → Settings → **Levyra Vault** → Export local backup file.
2. Install **AURALIS** alongside Levyra (no data is automatically read from Levyra's private storage).
3. Open **AURALIS** → Settings → **Vault** → Import the exported backup file to restore playlists, favorites, history, and compatible preferences.

---

## 4. Before / After Branding References

| Location | Before | After |
| --- | --- | --- |
| `CrashReport.kt:241` | `https://github.com/LUC4N3X/Levyra-deepsound/issues/new?...` | Disabled (`""`) unless `issuesBaseUrl` is explicitly supplied |
| `DiscoveryFeedController.kt:112` | `Levyra/<ver> ( https://github.com/LUC4N3X/Levyra-deepsound )` | `AURALIS/<ver>` |
| `LevyraApp.kt:20460-20555` | Inline `LEVYRA <ver>` footer + `LUC4N3X.png` avatar + donation cards | Delegates to `AboutAuralisFooter` in `AboutAuralisScreen.kt` (GPL v3.0 & LUC4N3X credit preserved) |
| `AndroidManifest.xml:170-173` | `levyra://playlist`, `levyra://jam` | `levyra://` **and** `auralis://` (`playlist` & `jam`) |
| `LevyraLaunchActions.kt:79-91` | `levyra://jam` only | `levyra://jam` **and** `auralis://jam` |
| `DesktopLinks.kt:84,109` | `levyra://` only | `levyra://` **and** `auralis://` |
| `desktop/app/build.gradle.kts` | `CFBundleURLSchemes`: `levyra` | `CFBundleURLSchemes`: `auralis`, `levyra` |
| Splash & Desktop icons | Levyra raster assets | Generated AURALIS Emerald/Copper/Obsidian PNG/ICO/ICNS |
