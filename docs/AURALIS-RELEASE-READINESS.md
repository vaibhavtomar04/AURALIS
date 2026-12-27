# AURALIS — Release Readiness Decision

## Decision: **BLOCKED**

AURALIS is **not yet ready for beta or production release** until build execution and automated tests pass on the required toolchains.

### Blockers Requiring Resolution
1. **Unverified compilation & tests (D-004 — High):** Neither Android (`JDK 17` + `Android SDK 37.1`) nor Desktop (`JDK 21`) builds or test suites have executed yet. Push to an AURALIS GitHub repository and run `.github/workflows/auralis-android-ci.yml` and `.github/workflows/auralis-desktop-ci.yml`.
2. **Visual & runtime QA pending:** Capture and inspect Android (Home, Explore, Library, Now Playing, Mini-Player, Settings, About) and Desktop (Home, Library, Player bar, Expanded player, Settings) screenshots on real devices/emulators.
3. **Dedicated release signing keystore:** Configure an AURALIS keystore externally via CI secrets before assembling signed release APKs/AABs or Desktop installers.

### Non-Blocking Follow-Ups (Before Public Beta)
- **D-001 (Medium):** Replace or disable the two hardcoded PureDirect issue URLs in `PureDirectSection.kt:62,65`.
- **D-002 (Low):** Update remaining `Levyra` strings across non-English `l10n/app/**` and `l10n/desktop/**` locales.
- **D-003 (Low):** Replace or hide the 11 optional alternate launcher icons.
