<div align="center">

<img src="docs/assets/auralis-banner.jpg" alt="AURALIS — Your Music. Your Atmosphere." width="100%" />

<br />

<img src="docs/assets/auralis-icon.png" alt="AURALIS Icon" width="84" />

# AURALIS

**Your Music. Your Atmosphere.**

A modern, dark-first, open-source music player for **Android**, **Android TV**, **Windows**, **Linux**, and **macOS** — combining local music libraries, streaming discovery, synced lyrics, offline downloads, and lossless audio playback without ads or tracking.

<p>
  <a href="https://github.com/vaibhavtomar04/AURALIS/releases/latest"><img src="https://img.shields.io/badge/Download-Latest%20APK-19C37D?style=flat-square&labelColor=111613" alt="Download Latest APK" /></a>
  <a href="https://github.com/vaibhavtomar04/AURALIS"><img src="https://img.shields.io/github/stars/vaibhavtomar04/AURALIS?style=flat-square&label=Star%20AURALIS&color=C58B60&labelColor=111613" alt="Leave a Star on GitHub" /></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-GPL--3.0-19C37D?style=flat-square&labelColor=111613" alt="GPL-3.0 License" /></a>
  <img src="https://img.shields.io/badge/Platform-Android%20%7C%20Windows%20%7C%20Linux%20%7C%20macOS-C58B60?style=flat-square&labelColor=111613" alt="Platforms" />
  <a href="https://github.com/vaibhavtomar04/AURALIS/issues"><img src="https://img.shields.io/badge/Issues-AURALIS-19C37D?style=flat-square&labelColor=111613" alt="GitHub Issues" /></a>
</p>

</div>

---

> [!IMPORTANT]
> **Lawful use.** AURALIS is independent open-source software running locally on your device. It does not host music, has no affiliation with third-party streaming providers, and does not promote piracy. Only stream, download, or share content when you have the rights to do so. See the full [Legal Notice](docs/legal/LEGAL.md).

---

## Interface Preview

<sub>Concept UI previews showcasing the AURALIS dark-first design system (Obsidian `#090B0A`, Deep Emerald `#19C37D`, Muted Copper `#C58B60`).</sub>

<p align="center">
  <img src="docs/assets/auralis-ui-home.jpg" alt="AURALIS Home Screen Preview" width="100%" />
</p>
<p align="center"><sub><b>Home</b> — Personalized recommendations, recently played, favorite artists, floating mini-player, and bottom dock.</sub></p>

<p align="center">
  <img src="docs/assets/auralis-ui-player.jpg" alt="AURALIS Now Playing & Synced Lyrics Preview" width="100%" />
</p>
<p align="center"><sub><b>Now Playing & Synced Lyrics</b> — Immersive artwork, Copper lossless badge, Emerald wavy seekbar, and highlighted synced lyrics.</sub></p>

<details>
<summary><b>More Interface Showcase (Android & Desktop)</b></summary>
<p align="center">
  <img src="docs/assets/showcase/readme/row-01-studio.webp" width="900" alt="Personalized home, gapless playback and word-by-word live lyrics" />
  <img src="docs/assets/showcase/readme/row-02-studio.webp" width="900" alt="Discover more, instant search, artist pages and curated playlists" />
  <img src="docs/assets/showcase/readme/row-03-studio.webp" width="900" alt="Albums with offline downloads, swipe discovery, moods and audio quality" />
  <img src="docs/assets/showcase/readme/row-04-studio.webp" width="900" alt="Unified library, Top 100 and city charts, skins and customization" />
  <img src="docs/assets/showcase/readme/desktop-studio.webp" width="900" alt="AURALIS Desktop app for Windows, Linux and macOS" />
</p>
</details>

---

## Visual Identity

AURALIS is designed around a calm, dark-first listening atmosphere:

| Role | Color | Hex |
| --- | --- | --- |
| Primary Background | Obsidian | `#090B0A` |
| Secondary Background | Pine Black | `#111613` |
| Surface | Deep Moss | `#19211C` |
| Primary Accent | Deep Emerald | `#19C37D` |
| Secondary Accent | Muted Copper | `#C58B60` |
| Primary Text | Ivory Mist | `#F4F6F3` |
| Secondary Text | Sage Ash | `#A0AAA2` |

---

## Features

### Playback & Audio
- Native playback with **Media3 / ExoPlayer** on Android and **libVLC** on Windows, Linux, and macOS
- Optional 320 kbps track matching and **lossless FLAC** streaming with header & bitrate validation
- Gapless playback, dual-player equal-power crossfade, pitch & speed control, and A-B section looping
- **AutoMix** beta with on-device beat/key analysis and experimental **PureDirect** USB/native DAC output on Android
- 10-band graphic & parametric EQ with **AutoEQ** headphone profiles, ReplayGain loudness normalization, SADIE II headphone spatial DSP, and sleep timer / Gentle Wake alarms

### Library & Offline
- Unified library combining local files and streamed tracks across playlists, favorites, history, and **Queue Spaces**
- Optional YouTube Music sign-in with two-way playlist sync; playlist import from Spotify, Apple Music, Deezer, and M3U/JSON files
- Offline downloads saved as standard audio files with embedded metadata, cover art, and lyrics
- **Vault** local backup & restore for playlists, favorites, history, and compatible preferences

### Lyrics & Discovery
- Word-by-word **BetterLyrics TTML** and **LRCLIB** synced lyrics with tap-to-seek, romanization, translation, custom LRC, and latency profiles
- Personalized Home, Explore, Mix Lab, Top 100 & city charts, live radio, podcasts, and song recognition (microphone / device audio)

### System & Cross-Platform
- Android Auto, home screen widgets, Quick Settings tile, Android TV mode, **Unison** local Wi-Fi group listening, and **Relay** device handoff (P-256 ECDH + AES-256-GCM)
- Desktop always-on-top mini player, global media keys, Windows media integration, Linux MPRIS, and macOS Control Center
- Supports **both** `auralis://` and legacy `levyra://` deep-link schemes on Android and Desktop
- **Side-by-side install:** Uses `applicationId = "com.auralis.music"` (Android) and `com.auralis.desktop` (macOS) so it installs safely alongside Levyra

---

## Migrating from Levyra

Because AURALIS uses its own application identity (`com.auralis.music`), it does **not** overwrite an existing Levyra installation or automatically access Levyra's private storage:

1. Open **Levyra** → Settings → **Vault** → Export a local backup file.
2. Install **AURALIS** alongside Levyra.
3. Open **AURALIS** → Settings → **Vault** → Import the exported backup file.

---

## Building & CI

### Prerequisites
- **Android (`:app`):** JDK 17 (or JDK 21 for `-PlevyraFdroidBuild=true`) and Android SDK 37.1
- **Desktop (`desktop/`):** JDK 21 and `libVLC` runtime

### Commands
```bash
# Android debug build & unit tests
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest

# Desktop compile & tests
./gradlew -p desktop :app:compileKotlin
./gradlew -p desktop test
```

GitHub Actions workflows are pre-configured in:
- `.github/workflows/auralis-android-ci.yml` (JDK 17, debug APK, unit tests, API 34 emulator instrumentation tests)
- `.github/workflows/auralis-desktop-ci.yml` (JDK 21, desktop compile & tests)

---

## Documentation

- [Codebase Analysis](docs/AURALIS-CODEBASE-ANALYSIS.md)
- [Phase 2 Validation](docs/AURALIS-PHASE2-VALIDATION.md)
- [Branding Map](docs/AURALIS-BRANDING-MAP.md) & [Branding Audit](docs/AURALIS-BRANDING-AUDIT.md)
- [UI/UX Specification](docs/AURALIS-UI-UX-SPECIFICATION.md)
- [Implementation Roadmap](docs/AURALIS-IMPLEMENTATION-ROADMAP.md)
- [Risk Register](docs/AURALIS-RISK-REGISTER.md) & [Defect Register](docs/AURALIS-DEFECT-REGISTER.md)
- [Stage 8 Full Regression Report](docs/AURALIS-STAGE8-FULL-REGRESSION-REPORT.md) & [Release Readiness](docs/AURALIS-RELEASE-READINESS.md)

---

## Attribution & License

**AURALIS** is based on [Levyra (`LUC4N3X/levyra-deepsound`)](https://github.com/LUC4N3X/levyra-deepsound) by **LUC4N3X**, licensed under the **GNU General Public License v3.0 (GPL-3.0)**. All original copyright notices, `LICENSE`, `REUSE.toml`, and third-party attributions remain intact.

### Key Open-Source Foundations
- [PipePipeExtractor](https://github.com/InfinityLoop1308/PipePipeExtractor) & [NewPipeExtractor](https://github.com/TeamNewPipe/NewPipeExtractor)
- [zemer-cipher](https://github.com/ZemerTeam/zemer-cipher) & [faraday](https://github.com/MetrolistGroup/faraday)
- [LRCLIB](https://lrclib.net/) & [BetterLyrics](https://github.com/boidushya/better-lyrics)
- [QuickJS-NG](https://github.com/quickjs-ng/quickjs), [Beat This!](https://github.com/CPJKU/beat_this), & [ONNX Runtime](https://github.com/microsoft/onnxruntime)
- [SponsorBlock](https://github.com/ajayyy/SponsorBlock), [DeArrow](https://dearrow.ajay.app/), [AutoEq](https://github.com/jaakkopasanen/AutoEq), & [ByeDPI](https://github.com/hufrea/byedpi)

---

<p align="center">
  <sub>AURALIS · Your Music. Your Atmosphere. · GNU GPL v3.0 · Based on Levyra by <a href="https://github.com/LUC4N3X">LUC4N3X</a></sub>
</p>
