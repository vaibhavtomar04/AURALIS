# AURALIS — Branding Audit

| Category | Examples | Classification | Action |
| --- | --- | --- | --- |
| **Original copyright & attribution** | `LICENSE`, `REUSE.toml`, `AboutAuralisScreen.kt` (`Based on Levyra by LUC4N3X`), `AppInfo.kt` | Legitimate copyright / attribution | **PRESERVE** |
| **Internal namespace & compatibility IDs** | `namespace = "com.luc4n3x.levyra"`, Room schema paths, DataStore keys, `levyra://` legacy deep link, `levyra_aura` theme alias | Internal compatibility identifier | **PRESERVE** |
| **Public identity & assets** | `applicationId = "com.auralis.music"`, `app_name = AURALIS`, Desktop `packageName = "AURALIS"`, `com.auralis.desktop`, `ic_auralis_foreground.xml`, PNG/ICO/ICNS | Rebranded AURALIS identity | **VERIFIED** |
| **Upstream service dependency** | `publicYoutubeInnertubeApiKey` in `app/build.gradle.kts:70`, `config/playback_policy.json`, `providers/*`, legal doc link in `AboutAuralisScreen.kt` | Required upstream dependency / legal reference | **PRESERVE** (review legal URL once AURALIS hosts its own copy) |
| **User-facing branding defects remaining** | `PureDirectSection.kt:62,65` issue URLs; `1,852` hits in `l10n/app/**` and `275` hits in `l10n/desktop/**`; 11 optional alternate launcher icons | Open branding defects (logged as D-001, D-002, D-003) | Fix prior to beta/production release |
