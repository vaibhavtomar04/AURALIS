# AURALIS — Defect Register

| ID | Severity | Module | File & Location | Description | Root Cause | Recommended Fix | Status |
| --- | --- | --- | --- | --- | --- | --- | --- |
| **D-001** | Medium | Android Settings | `app/src/main/java/com/luc4n3x/levyra/ui/settings/PureDirectSection.kt:62,65` | Hardcoded upstream GitHub issue URLs (`puredirect_usb_dac.yml`, `puredirect_native_dac.yml`) | Pre-existing upstream report links missed in Stage 1 | Pointed to `vaibhavtomar04/AURALIS/issues` | **Fixed** |
| **D-002** | Low | Localization | `l10n/app/**` (`1,852` hits), `l10n/desktop/**` (`275` hits) | Non-English translated sentences still contain `Levyra` | Only English `donottranslate.xml`, `strings.xml`, and `l10n/desktop/values/strings.xml` were updated in Stage 1 | Update via Crowdin or targeted batch script before public release | Open |
| **D-003** | Low | Android Icons | `app/src/main/res/mipmap-anydpi-v26/ic_launcher_*.xml` (11 alternate icons) | Optional alternate launcher icons retain upstream artwork | Stage 1 replaced default, round, and splash icons only | Generate tinted variants or disable unused alternates before release | Open |
| **D-004** | High | Build / CI | Host environment | Android (`JDK 17` + SDK) and Desktop (`JDK 21`) builds/tests cannot run locally | Only OpenJDK 25 is installed locally | Push to AURALIS GitHub repo and run `auralis-android-ci.yml` + `auralis-desktop-ci.yml` | Open (Blocker) |
| **D-005** | Informational | Docs vs. Policy | `docs/ARCHITECTURE.md` vs. `config/playback_policy.json` | Docs describe `ANDROID_VR` priority `0`, while active policy rev `2026091901` disables `ANDROID_VR` | Upstream policy drift | Keep `config/playback_policy.json` untouched; update docs post-release | Open |
