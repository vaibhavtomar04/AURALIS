# AURALIS — UI/UX Specification & Visual Design System

---

## 1. Visual Design System

| Token | Value | Usage |
| --- | --- | --- |
| Primary Background | `#090B0A` | Root screen canvas, splash, AMOLED-feel dark base |
| Secondary Background | `#111613` | Elevated window background, navigation bar/sidebar |
| Surface | `#19211C` | Cards, mini-player base, bottom sheets |
| Surface Elevated | `#222D26` | Active pills, hovered rows, pressed states |
| Surface Highlight | `#2A3830` | Dividers, glass edge highlights |
| Primary Accent | `#19C37D` (Deep Emerald) | Primary CTAs, play button, active nav indicator, seekbar |
| Primary Accent Deep | `#129760` | Gradient stops, pressed primary |
| Secondary Accent | `#C58B60` (Muted Copper) | Secondary highlights, editorial tags, lossless/EQ badges |
| Primary Text | `#F4F6F3` | Track titles, headers, primary labels |
| Secondary Text | `#A0AAA2` | Artist names, durations, metadata |
| Subtle Outline | `rgba(160, 170, 162, 0.15)` | Low-contrast structural edges only (avoid heavy borders) |

### Typography, Spacing, Shapes & Motion
- **Typography:** Preserve existing `LevyraType.kt` / `LevyraTypeRhythm.kt` font presets and dynamic scaling. Reserve wide tracking (`2.4.sp`) exclusively for the `AURALIS` wordmark; keep track/artist lists crisp and legible.
- **Spacing Scale (`AuralisSpacing`):** `4dp (xs)`, `8dp (sm)`, `12dp (md)`, `16dp (lg)`, `24dp (xl)`, `32dp (xxl)`.
- **Corner Radii (`AuralisShapes`):** Small artwork `10dp`, medium artwork `16dp`, hero artwork `24dp`, cards `18dp`, mini-player `20dp`, pills/badges `999dp`.
- **Gradients & Glass:** Subtle vertical artwork-derived atmospheric gradient on Now Playing and Home top header (`alpha ≤ 0.22f` fading into `#090B0A`). Reuse existing `Glassmorphism.kt` / `LevyraLiquidGlass.kt` without heavy real-time blur on low-RAM devices.
- **Motion:** Keep existing `LevyraMotion.kt` / `LevyraMotionScale.kt` honoring system reduced-motion settings. Subtle artwork scale (`1.0f` paused ↔ `1.04f` playing) only when playback is active.
- **Light & Dark Themes:** Default to `AURALIS` dark-first palette (`LevyraThemes.AURALIS`). Preserve all existing light/dark presets (`FROST`, `EDITORIAL`, custom themes, `Auto Cover`, `Mood`) and user-selected skins.
- **Accessibility:** Minimum 4.5:1 text contrast (enforced by `levyraReadableAccent` in `LevyraColorScheme.kt`), 48dp minimum touch targets, TalkBack content descriptions, visible focus rings for Android TV.

---

## 2. Screen-by-Screen Specification

### A. Home
1. **Existing implementation:** `HomeEditorialSections.kt`, `ComposedHomeSections.kt`, `HomeSoundtrackHero.kt`, `HomeSpeedDial.kt`, `HomeFavoriteRadio.kt`, `HomeGenreCharts.kt`, `HomeTrendingVideos.kt`, `DefaultHomeHeaderActions.kt`, `HomeInteractionGate`.
2. **Proposed AURALIS design:** Atmospheric top header with `AuralisWordmark`, greeting, and profile/settings shortcut → Quick Picks / Recently Played horizontal row → Made For You / Mix Lab → Favorite Artists circular rail → Trending Tracks → Featured Albums → Curated Playlists → New Releases.
3. **Reusable components:** `LevyraSectionHeader`, `LevyraMediaSurfaces`, `LevyraShimmer`, `HomeSoundtrackHero`, `HomeSpeedDial`, `AuralisAtmosphereSurface`.
4. **Components requiring modification:** `DefaultHomeHeaderActions.kt` (add `AuralisWordmark`), `HomeQuickChips.kt` (use Emerald/Copper pill tokens).
5. **New components:** None required beyond `AuralisComponents.kt` (`AuralisWordmark`, `AuralisAtmosphereSurface`, `AuralisStatusBadge`).
6. **Relevant files:** `ui/HomeExperience.kt`, `ui/ComposedHomeSections.kt`, `ui/DefaultHomeHeaderActions.kt`, `ui/HomeQuickChips.kt`.
7. **ViewModels / State:** `HomeFeedController`, `DiscoveryFeedController`, `EditorialPicksViewModel`, `AppleMusicEditorialViewModel`, `LevyraScreenViewModels` (`HomePlaybackProgress` isolated from shelf recomposition).
8. **Navigation:** Top-level tab `LevyraTab.Home`.
9. **States:** Snapshot-first rendering (suppress shimmer when cached content exists); empty state directs to Explore/Search; error banner keeps cached shelves visible with retry action.

### B. Explore & Search
1. **Existing implementation:** `ExploreEditorial.kt`, `ExploreLayout.kt`, `ExploreCityCharts.kt`, `ExploreDailyTop100.kt`, `ExploreGenreEditorial.kt`, `ExploreSamplesScreen.kt`, `SearchBrowse.kt`, `SearchHeader.kt`, `SearchArtistSuggestions.kt`, `SearchQuerySuggestions.kt`, `SearchResultParts.kt`.
2. **Proposed AURALIS design:** Unified search bar with rounded obsidian surface and Emerald focus ring, instant suggestions, categorized result chips (Songs, Albums, Artists, Playlists), visual genre cards with subtle Copper/Emerald tinting, Daily Top 100, and City Charts.
3. **Reusable components:** `SearchGlassHeader`, `ExploreMoodArtworkCard`, `LevyraFilterPill`, `GenreChartCover`.
4. **Components requiring modification:** Tint active filter pills and section accents via `AuralisColors` / `MaterialTheme.colorScheme`.
5. **New components:** None required.
6. **Relevant files:** `ui/ExploreEditorial.kt`, `ui/SearchBrowse.kt`, `ui/SearchGlassHeader.kt`, `ui/ExploreGenreEditorial.kt`.
7. **ViewModels / State:** `ExploreController`, `SearchController`, `CuratedBrowseViewModel`, `DailyTop100ViewModel`, `SamplesController`, `MoodGenrePageViewModel`.
8. **Navigation:** `LevyraTab.Search` (with optional `Explore` destination grouping); back clears non-empty query before switching tab (`TabBackStack.kt`).
9. **States:** Skeleton shimmer while searching; clear "No results" empty state with query reset; offline fallback notice when network is unavailable.

### C. Library
1. **Existing implementation:** `ui/library/LevyraLibraryScreen.kt`, `DefaultLibraryOverview.kt`, `LibraryRows.kt`, `LibraryPulseCard.kt`, `LibraryTasteCard.kt`, `OfflineLibrarySections.kt`, `LocalLibraryPane.kt`, `LibraryPlaylistImportUi.kt`.
2. **Proposed AURALIS design:** Filterable top chips (Playlists, Albums, Artists, Songs, Downloads, Favorites, History, Local), compact sorting controls, artwork-forward grid/list cards, and a subtle Copper/Emerald listening stats summary card (`LibraryPulseCard`).
3. **Reusable components:** `LibraryCoverStack`, `LibraryRows`, `LibraryPulseCard`, `LibraryTasteCard`, `LevyraFastScrollbar`.
4. **Components requiring modification:** Surface styling and active pill indicators mapped to `AuralisColors`.
5. **New components:** None required.
6. **Relevant files:** `ui/library/LevyraLibraryScreen.kt`, `ui/library/DefaultLibraryOverview.kt`, `ui/library/LibraryOverviewComponents.kt`.
7. **ViewModels / State:** `PlaylistLibraryController`, `FavoritesController`, `OfflineDownloadsController`, `PersonalCollectionsController`, `ListeningSessionController`.
8. **Navigation:** Library tab inside `LevyraAdaptiveDock` / Desktop sidebar.
9. **States:** Empty states with actionable CTAs (Import Playlist, Add Local Folder, Explore Music); scan progress indicator for local library indexing.

### D. Now Playing & Mini-Player
1. **Existing implementation:** `ui/player/LevyraNowPlaying.kt`, `PlayerDeck*.kt` (9 deck styles), `PlayerArtworkHero.kt`, `PlayerBackdrop.kt`, `ArtworkMeshBackdrop.kt`, `PlayerActionDock.kt`, `LevyraWavySeekbar.kt`, `WaveformVisualizer.kt`, `QueueOverlay.kt`, `LyricsOverlayApple.kt`, `MiniPlayer.kt`.
2. **Proposed AURALIS design:**
   - **Full-screen player:** Subtle artwork-derived gradient over `#090B0A`, large rounded (`24dp`) artwork with gentle scale feedback, crisp title/artist/album metadata, lossless/HQ `AuralisStatusBadge` (Copper), Emerald wavy seekbar, refined transport controls, and quick-access dock (Lyrics, Queue, Output, Speed, EQ, Sleep Timer, Favorite).
   - **Mini-player:** Floating rounded (`20dp`) glass surface above bottom navigation with album thumbnail, marquee title/artist, play/pause, next, and thin Emerald progress indicator.
3. **Reusable components:** All `PlayerDeck*` styles, `LevyraWavySeekbar`, `ArtworkMeshBackdrop`, `LyricsOverlayApple`, `QueueOverlay`, `LevyraSleepTimerSheet`, `AudioRouteCenterSheet`, `WaveformVisualizer`.
4. **Components requiring modification:** `PlayerDeck.kt` / `MiniPlayer.kt` default surface and accent tokens.
5. **New components:** None required.
6. **Relevant files:** `ui/player/LevyraNowPlaying.kt`, `ui/player/PlayerBackdrop.kt`, `ui/MiniPlayer.kt`, `ui/MiniPlayerStyles.kt`.
7. **ViewModels / State:** `LevyraViewModel`, `LyricsController`, `MotionArtworkController`, `VideoModeController`, `ListeningSessionController`.
8. **Navigation:** Persistent `MiniPlayer` above bottom dock whenever a track is active; tap opens `LevyraNowPlaying` modal/sheet; swipe down dismisses.
9. **States:** Loading spinner on play/pause during buffering; graceful fallback artwork on missing cover; clear error pill if stream resolution fails.

### E. Settings & Your Sound
1. **Existing implementation:** `ui/settings/` (incl. `PureDirectSection.kt`), `ui/LevyraYourSoundScreen.kt`, `ui/AudioSettingsPanel.kt`, `ui/ParametricEqualizerPanel.kt`, `ui/AutoMixSettings.kt`, `ui/SmartListeningSettingsScreen.kt`, `ui/theme/ThemeStudioScreen.kt`, `ui/iconstudio/`.
2. **Proposed AURALIS design:** Grouped obsidian surface cards with clear hierarchy: Audio & EQ (Your Sound), Appearance & Studios (Theme/Mini-Player/Nav/Widget/Icon), Downloads & Storage, Privacy & Local Vault, Listening Stats (Rewind), and About AURALIS (with original GPL v3.0 & attribution notices).
3. **Reusable components:** `SettingsTile.kt`, `SettingsControls.kt`, `OrbitEqualizerCard.kt`, `ParametricEqualizerPanel.kt`, `ThemeStudioScreen.kt`.
4. **Components requiring modification:** Extract/rebrand About section text away from hardcoded upstream URLs in `LevyraApp.kt:20500-20533`.
5. **New components:** Optional dedicated `AboutAuralisScreen.kt` (so we don't grow `LevyraApp.kt` further).
6. **Relevant files:** `ui/settings/*`, `ui/LevyraYourSoundScreen.kt`, `ui/theme/ThemeStudioScreen.kt`, `ui/LevyraApp.kt` (About lines only).
7. **ViewModels / State:** `AppearanceSettingsController`, `AudioSettingsPersistenceCoordinator`, `EqualizerController`, `AutoEqCatalogController`, `BackupVaultController`, `PlaybackPreferencesController`.
8. **Navigation:** Settings gear from Home/Library header; EQ shortcut from Now Playing.
9. **States:** Clear confirmation sheets for destructive actions (delete downloads, clear cache, restore Vault).
