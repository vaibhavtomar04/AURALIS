# AURALIS — Stage 7 Test & Verification Report (Desktop)

**Host Environment:** Windows, OpenJDK Temurin `25.0.5.1` (JDK 21 required for Desktop is not installed locally).

---

## 1. Checks Executed

| Check | Status | Details |
| --- | --- | --- |
| `git diff --check` | `PASS` | Clean — no whitespace or conflict marker errors |
| Forbidden paths untouched | `PASS` | Zero edits to `PlaybackService.kt`, `*AudioProcessor*`, `providers/*`, `config/playback_policy.json`, `LevyraDatabase.kt`, or `app/schemas/` |
| Windows/macOS/Linux metadata (`desktop/app/build.gradle.kts`) | `PASS` | `AURALIS` / `auralis` / `com.auralis.desktop` / dual URL schemes (`auralis`, `levyra`) verified |
| Desktop icon binaries (`levyra.png`, `levyra.ico`, `levyra.icns`) | `PASS` | Valid PNG/ICO/ICNS headers verified in Stage 1 |
| `./gradlew -p desktop :app:compileKotlin` | `BLOCKED` | JDK 21 not installed locally (configured in `.github/workflows/auralis-desktop-ci.yml`) |
| `./gradlew -p desktop test` (incl. `AuralisDesktopStage7Test`) | `BLOCKED` | Same host environment limitation |
| Desktop UI screenshots | `BLOCKED` | Requires JDK 21 + `libVLC` runtime build |

---

## 2. Remaining Limitations

1. JDK 21 compilation, unit tests, and platform installer builds (`.exe`/`.msi`/`.deb`/`.rpm`/`.dmg`) require running `.github/workflows/auralis-desktop-ci.yml` or a JDK 21 machine.
2. Non-English `l10n/desktop/` locale files still retain upstream translated `Levyra` strings where embedded in sentences.
