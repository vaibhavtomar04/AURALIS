# AURALIS — Stage 8 Full Regression Report

**Baseline Commit:** `f6e54ac chore: update README badges`
**Working Tree:** 34 modified files (`+193 / -223`, net `-30` lines), 27 untracked files (CI workflows, AURALIS theme/components/About screen, 5 new unit tests, documentation). **Zero commits or pushes made.**

---

## 1. Change Inventory by Category

| Category | Files |
| --- | --- |
| **Branding** | `app/build.gradle.kts`, `AndroidManifest.xml`, `LevyraLaunchActions.kt`, `CrashReport.kt`, `DiscoveryFeedController.kt`, `donottranslate.xml`, `strings.xml`, `colors.xml`, `ic_launcher_colors.xml`, `ic_auralis_foreground.xml`, `levyra_logo.png`, `mipmap-anydpi-v26/ic_launcher*.xml` |
| **Design system** | `AuralisTheme.kt`, `AuralisComponents.kt`, `LevyraTheme.kt`, `LevyraColorScheme.kt`, `OnboardingSetup.kt` |
| **Home** | `HomeExperience.kt`, `HomeQuickChips.kt` |
| **Player** | `PlayerBackdrop.kt`, `MiniPlayer.kt`, `MiniPlayerStyles.kt`, `PlayerDesign.kt` |
| **Library & Explore** | `DefaultLibraryOverview.kt`, `LibraryOverviewComponents.kt` |
| **Settings & About** | `AboutAuralisScreen.kt`, `LevyraApp.kt` (delegates footer), `PureDirectSection.kt` |
| **Desktop** | `desktop/app/build.gradle.kts`, `AppInfo.kt`, `DesktopLinks.kt`, `desktop/.../LevyraTheme.kt`, `levyra.png`, `levyra.ico`, `levyra.icns`, `l10n/desktop/values/strings.xml` |
| **Tests** | `AuralisThemeTest.kt`, `AuralisStage4PlayerTest.kt`, `AuralisStage5LibraryTest.kt`, `AuralisStage6SettingsTest.kt`, `AuralisDesktopStage7Test.kt` |
| **CI** | `.github/workflows/auralis-android-ci.yml`, `.github/workflows/auralis-desktop-ci.yml` |
| **Documentation** | `docs/AURALIS-*.md` |

---

## 2. Integrity & Regression Audit Results

| Area | Status | Evidence |
| --- | --- | --- |
| `git diff --check` | `PASS` | Clean — zero whitespace errors or conflict markers |
| Forbidden paths untouched | `PASS` | Zero edits to `PlaybackService.kt`, `*AudioProcessor*`, `providers/*`, `config/playback_policy.json`, `LevyraDatabase.kt`, `app/schemas/`, `LICENSE`, or `REUSE.toml` |
| Room v37 & 36 migrations | `PASS` | `LEVYRA_DATABASE_VERSION = 37`, 36 `private val MIGRATION_*_*` blocks verified intact |
| XML well-formedness (10 files) | `PASS` | Strict PowerShell `[xml]` parse passed on all 10 modified/new XML files |
| Dual deep links (`auralis://` + `levyra://`) | `PASS` | Verified in `AndroidManifest.xml`, `LevyraLaunchActions.kt`, `DesktopLinks.kt`, and `desktop/app/build.gradle.kts` |
| Upstream update checks disabled | `PASS` | `UPSTREAM_UPDATES_ENABLED = false`, `UPDATE_REPOSITORY = ""`, `UPDATE_LATEST_URL = ""` |
| Crash report isolation | `PASS` | `CrashReport.kt` defaults `issuesBaseUrl` to `""` |
| GPL v3.0 & attribution preserved | `PASS` | `LICENSE`, `REUSE.toml`, and `Based on Levyra by LUC4N3X` intact |
| Runtime playback / UI / Desktop tests | `BLOCKED` | JDK 17, JDK 21, and Android SDK not installed on this host (see `AURALIS-BUILD-VERIFICATION.md`) |
| Visual screenshots | `BLOCKED` | No Android emulator/device or JDK 21 Desktop runtime available |

---

## 3. Security Audit Summary

- **No private secrets introduced:** Only pre-existing `publicYoutubeInnertubeApiKey` in `app/build.gradle.kts:70` (explicitly public for F-Droid rebuilds).
- **No upstream update/crash transmission:** Auto-updates disabled; `CrashReport.kt` returns empty URL by default.
- **Finding logged (D-001):** Two upstream GitHub issue URLs remain in `PureDirectSection.kt:62,65` (documented in `AURALIS-DEFECT-REGISTER.md`).
- **Signing keys:** None committed to repo.
