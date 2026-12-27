# AURALIS — Stage 1 Test & Verification Report

**Host Environment:** Windows, OpenJDK Temurin `25.0.5.1` (JDK 17, JDK 21, and Android SDK `ANDROID_HOME` not installed — local JDK 25 left untouched as requested).

---

## 1. Acceptance Criteria Results

| Check | Status | Evidence |
| --- | --- | --- |
| **Android `applicationId` & `namespace`** | `PASS` | `app/build.gradle.kts`: `applicationId = "com.auralis.music"`, `namespace = "com.luc4n3x.levyra"` |
| **Manifest provider authorities** | `PASS` | All 5 `<provider>` authorities in `AndroidManifest.xml` use `${applicationId}.*` |
| **Dual deep-link schemes (`auralis://` & `levyra://`)** | `PASS` | Verified in `AndroidManifest.xml`, `LevyraLaunchActions.kt`, `DesktopLinks.kt`, and `desktop/app/build.gradle.kts` |
| **Application display name** | `PASS` | `donottranslate.xml` sets `app_name = AURALIS`, widgets & Android Auto titles rebranded |
| **Splash & launcher assets** | `PASS` | `ic_auralis_foreground.xml` + adaptive icon XMLs + `levyra_logo.png` (13,593 bytes, PNG magic `89-50-4E-47-0D-0A-1A-0A`) |
| **Desktop branding assets** | `PASS` | `levyra.png` (16,400 bytes, PNG), `levyra.ico` (16,167 bytes, 6-frame ICO), `levyra.icns` (27,800 bytes, `icns` magic `69-63-6E-73`) — visually inspected |
| **About/Legal screen extraction** | `PASS` | Extracted to `ui/settings/AboutAuralisScreen.kt`; `LevyraApp.kt` delegates via 1-line call; GPL v3.0 & LUC4N3X attribution retained |
| **Upstream update URL disabled** | `PASS` | `app/build.gradle.kts`: `UPSTREAM_UPDATES_ENABLED = false`, `UPDATE_REPOSITORY = ""`, `UPDATE_LATEST_URL = ""` |
| **Crash-report transmission isolated** | `PASS` | `CrashReport.kt`: `issuesBaseUrl` defaults to `""`, returns empty URL |
| **HTTP User-Agent rebranded** | `PASS` | `DiscoveryFeedController.kt`: `AURALIS/${BuildConfig.VERSION_NAME}` |
| **Forbidden files untouched** | `PASS` | Verified via `git status --porcelain`: zero edits to `PlaybackService.kt`, `*AudioProcessor*`, `providers/*`, `config/playback_policy.json`, `LevyraDatabase.kt`, or `app/schemas/` |
| **XML well-formedness (10 files)** | `PASS` | Strict PowerShell `[xml]` parse succeeded for `AndroidManifest.xml`, `donottranslate.xml`, `strings.xml`, `colors.xml`, `ic_launcher_colors.xml`, `ic_auralis_foreground.xml`, 3 adaptive icon XMLs, and `l10n/desktop/values/strings.xml` |
| **Whitespace / conflict check (`git diff --check`)** | `PASS` | Exited `0` with no errors |

---

## 2. Build & Automated Test Results

| Suite / Build | Status | Exact Reason |
| --- | --- | --- |
| `./gradlew :app:assembleDebug` | `BLOCKED` | JDK 17 and Android SDK (`ANDROID_HOME`) not installed locally. Configured in `.github/workflows/auralis-android-ci.yml`. |
| `./gradlew :app:testDebugUnitTest` | `BLOCKED` | Same as above (765 test files ready to run on GitHub Actions). |
| `./gradlew :app:connectedDebugAndroidTest` | `BLOCKED` | Requires Android SDK + API 34 emulator. Configured in `.github/workflows/auralis-android-ci.yml`. |
| `./gradlew -p desktop :app:compileKotlin` | `BLOCKED` | JDK 21 not installed locally. Configured in `.github/workflows/auralis-desktop-ci.yml`. |
| `./gradlew -p desktop test` | `BLOCKED` | Same as above (105 test files ready to run on GitHub Actions). |

---

## 3. Remaining Blockers

1. **GitHub repository not yet created/pushed:** `.github/workflows/auralis-android-ci.yml` and `.github/workflows/auralis-desktop-ci.yml` are ready to execute once pushed to an AURALIS GitHub repository.
2. **Non-English locales (`l10n/app/` & `l10n/desktop/`):** English desktop strings and Android `donottranslate.xml`/`strings.xml` are updated; the other 46 locales still retain upstream copy where `Levyra` appears inside translated sentences.
3. **Optional alternate launcher icons:** The 11 optional alternate adaptive icon XMLs (`ic_launcher_midnight.xml`, etc.) retain upstream artwork; default, round, and splash icons use the new AURALIS mark.
