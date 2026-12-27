# AURALIS — Stage 6 Test & Verification Report

**Host Environment:** Windows, OpenJDK Temurin `25.0.5.1` (JDK 17, JDK 21, and Android SDK `ANDROID_HOME` not installed locally).

---

## 1. Checks Executed

| Check | Status | Details |
| --- | --- | --- |
| `git diff --check` | `PASS` | Clean — no whitespace or conflict marker errors |
| Forbidden paths untouched | `PASS` | Zero edits to `PlaybackService.kt`, `*AudioProcessor*`, `providers/*`, `config/playback_policy.json`, `LevyraDatabase.kt`, or `app/schemas/` |
| Hardcoded color audit (`ui/settings/*.kt`) | `PASS` | Zero hardcoded `Color(0xFF...)` literals found |
| `./gradlew :app:testDebugUnitTest --tests "*AuralisStage6SettingsTest*"` | `BLOCKED` | JDK 17 + Android SDK not installed locally (configured in `.github/workflows/auralis-android-ci.yml`) |
| Screenshots (Settings, About, Your Sound) | `BLOCKED` | Requires Android Studio / emulator / physical device |

---

## 2. Known Limitations

1. Gradle compilation, unit test execution, and visual screenshots require JDK 17 + Android SDK via GitHub Actions CI or a local Android dev machine.
2. `SettingsSearchCatalog.kt` and non-English `l10n/` locale files remain untouched so existing search index keys and Crowdin translations stay valid; review translated `Levyra` occurrences during Stage 8/9 release prep.
