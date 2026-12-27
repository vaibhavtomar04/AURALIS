# AURALIS — Branding Change Map

This document catalogs every branding surface, the exact strategy (change vs. preserve), and the compatibility implications.

---

## 1. Internal Namespace vs. Public `applicationId` Strategy

| Identifier | Upstream Value | AURALIS Strategy | Rationale |
| --- | --- | --- | --- |
| Android `applicationId` | `com.luc4n3x.levyra` | **`com.auralis.music`** | Gives AURALIS a distinct Play/device package identity and allows side-by-side installation with Levyra. Debug uses `.debug`, diagnostics uses `.prdiagnostics`. |
| Android `namespace` & Kotlin package | `com.luc4n3x.levyra` | **PRESERVE** | Referenced across 1,383+ Kotlin files, Room schema exports (`app/schemas/com.luc4n3x.levyra.data.local.LevyraDatabase/`), ProGuard/R8 rules, Android Auto, widgets, and Desktop `sharedAndroidSources`. Renaming creates high regression risk with zero user-visible benefit. |
| Room table/column names & migrations | `playlists`, `listen_events`, etc. | **PRESERVE** | Preserves all 36 migrations (`MIGRATION_1_2` → `MIGRATION_36_37`) and Levyra Vault backup compatibility. |
| DataStore keys & `@SerialName` fields | Existing keys | **PRESERVE** | Prevents resetting user preferences or breaking Vault restore. |
| Deep link scheme | `levyra://playlist`, `levyra://jam` | **ADD `auralis://`, KEEP `levyra://` (optional)** | `AndroidManifest.xml:170-171` and Desktop `MacDesktopIntegration` / `DesktopLinks`. Adding `auralis://` gives branded links while optionally preserving Vault/share compatibility. |

### Implications of Changing `applicationId`
1. **Fresh Install Identity:** Android treats `com.auralis.music` as a **different app** from `com.luc4n3x.levyra`. It **will not** perform an in-place upgrade over an existing Levyra install.
2. **App Data & Database:** Existing Levyra users must export a **Levyra Vault** backup from Levyra and import it into AURALIS; Room/DataStore files do not migrate automatically across different `applicationId`s.
3. **Signing Identity:** AURALIS **must** be signed with its own release keystore (not `app/levyra-release.jks`). Keep keystore credentials outside Git (`local.properties` or CI secrets).
4. **Authorities & Providers:** `AndroidManifest.xml` already uses `${applicationId}.*` placeholders for all `ContentProvider` authorities (`spotify-chart-bootstrap`, `live-radio-artwork`, `update-files`, `share-files`, `automatic-backups`), so changing `applicationId` automatically isolates all providers with no authority collisions!

---

## 2. Complete Branding Change Inventory

| Surface | Files | Change Required | Status in Working Tree |
| --- | --- | --- | --- |
| **App Display Name** | `app/src/main/res/values/donottranslate.xml` (`app_name`) | `Levyra` → `AURALIS` | Applied |
| **Application ID** | `app/build.gradle.kts` (`applicationId`) | `com.luc4n3x.levyra` → `com.auralis.music` | Applied |
| **Adaptive Launcher Icons** | `app/src/main/res/drawable/ic_auralis_foreground.xml`, `app/src/main/res/mipmap-anydpi-v26/ic_launcher*.xml` | Geometric Emerald/Copper AURALIS mark + `<monochrome>` layer | Applied (default, round, splash); 11 optional alternate icon variants remain legacy unless updated |
| **Splash Screen** | `app/src/main/res/values/colors.xml`, `app/src/main/res/values/ic_launcher_colors.xml`, `app/src/main/res/drawable/levyra_logo.png`, `ui/splash/FluidPulseSplash.kt` | Background `#090B0A`, accent `#19C37D`. Replace raster `levyra_logo.png` with rendered AURALIS mark | **Applied** (colors + 512×512 PNG) |
| **Android Notifications** | `donottranslate.xml`, `PlaybackService.kt`, notification channel names | Uses `@string/app_name` and `DefaultMediaNotificationProvider` | Uses `app_name`; verify retired channel cleanup string |
| **Android Auto Branding** | `donottranslate.xml` (`car_root_title`, `car_home_flow_title`), `strings.xml` (`car_queue_subtitle`, `car_flow_subtitle`) | Replace `Levyra` with `AURALIS` | Applied |
| **Widgets** | `donottranslate.xml` (`widget_idle_title`, `widget_studio_*_name`), `AndroidManifest.xml:420-516` | Replace `Levyra` with `AURALIS` in all display labels; keep class names | Labels applied |
| **Desktop Metadata** | `desktop/app/build.gradle.kts` | `packageName = "AURALIS"`, Linux `auralis`, macOS `bundleID = "com.auralis.desktop"`, Windows `menuGroup = "AURALIS"` | Applied |
| **Desktop Icons** | `desktop/app/src/main/resources/icons/levyra.png`, `desktop/packaging/macos/levyra.icns`, `desktop/packaging/windows/levyra.ico` | Replace binary icon assets with AURALIS artwork | **Applied** (PNG + 6-frame ICO + ICNS) |
| **Window Titles & Tray** | `desktop/.../Main.kt:268,440` (`activeStrings.appName`), `l10n/desktop/values/strings.xml` | Update `desktop_*` strings and verify `appName` source in `LevyraStrings` | `l10n/desktop/values/strings.xml` applied; **verify `Strings.kt` `appName` value** |
| **About & Legal Screen** | `app/src/main/java/com/luc4n3x/levyra/ui/settings/AboutAuralisScreen.kt` (called from `LevyraApp.kt`) | Extracted dedicated footer; **keeps GPL v3.0 license & original LUC4N3X attribution** | **Applied** |
| **Settings** | `ui/settings/PureDirectSection.kt:268` (`levyra-puredirect.json`), `l10n/app/values/strings.xml` | Rebrand user-visible `Levyra` strings to `AURALIS` (keep filename compat if needed) | **Pending** |
| **Update Repository Config** | `app/build.gradle.kts` (`UPDATE_REPOSITORY`, `UPDATE_LATEST_URL`, `UPSTREAM_UPDATES_ENABLED`) | Disable upstream updates until AURALIS release repo exists | Applied (disabled) |
| **Crash Reports & HTTP UA** | `CrashReport.kt:236-243`, `DiscoveryFeedController.kt:112` | `CrashReport.kt` returns empty URL by default (no upstream transmission); HTTP `User-Agent` updated to `AURALIS/${VERSION_NAME}` | **Applied** |
| **Website & Repo References** | `README.md`, `docs/`, `l10n/` (46 non-English locales) | Create AURALIS README, retain `LICENSE` & attribution section, update Crowdin/l10n strings | **Pending** |
