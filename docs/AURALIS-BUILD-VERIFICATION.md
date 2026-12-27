# AURALIS — Build Verification Report

**Host Toolchain:** Windows, OpenJDK Temurin `25.0.5.1` (JDK 17, JDK 21, and Android SDK `ANDROID_HOME` are **not installed**; local JDK 25 left untouched).

---

| Target | Command | Status | Exact Reason |
| --- | --- | --- | --- |
| Android Debug Build | `./gradlew :app:assembleDebug` | `BLOCKED` | Requires JDK 17 + Android SDK (`ANDROID_HOME`). Ready in `.github/workflows/auralis-android-ci.yml`. |
| Android Unit Tests | `./gradlew :app:testDebugUnitTest` | `BLOCKED` | Same host environment limitation (765 upstream + 4 new AURALIS unit test files). |
| Android Instrumentation Tests | `./gradlew :app:connectedDebugAndroidTest` | `BLOCKED` | Requires Android SDK + API 34 emulator. Ready in `.github/workflows/auralis-android-ci.yml`. |
| Desktop Compile | `./gradlew -p desktop :app:compileKotlin` | `BLOCKED` | Requires JDK 21. Ready in `.github/workflows/auralis-desktop-ci.yml`. |
| Desktop Unit Tests | `./gradlew -p desktop test` | `BLOCKED` | Same host environment limitation (105 upstream + 1 new AURALIS test file). |
| Desktop Packaging (Win/macOS/Linux) | `packageMsi` / `packageDmg` / `packageDeb` | `BLOCKED` | Requires OS-specific CI runners with JDK 21 + `libVLC`. |

**CI Run Links:** Not yet available — no AURALIS GitHub repository has been pushed yet.
