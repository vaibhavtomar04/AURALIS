package com.luc4n3x.levyra.ui.settings

import com.luc4n3x.levyra.ui.theme.LevyraThemes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AuralisStage6SettingsTest {
    @Test
    fun aboutAuralisPreservesTaglineLicenseAndOriginalAttribution() {
        assertEquals("Your Music. Your Atmosphere.", AURALIS_TAGLINE)
        assertEquals("GNU GPL v3.0", AURALIS_LICENSE_LABEL)
        assertTrue(AURALIS_ATTRIBUTION.contains("LUC4N3X"))
        assertTrue(AURALIS_ATTRIBUTION.contains("Levyra"))
        assertTrue(AURALIS_OPEN_SOURCE_CREDITS.contains("Media3"))
        assertTrue(AURALIS_OPEN_SOURCE_CREDITS.contains("Room"))
    }

    @Test
    fun themeCatalogPreservesAllLegacyAndAlternateThemes() {
        val ids = LevyraThemes.presets.map { it.id }.toSet()
        assertTrue(ids.contains(LevyraThemes.AURALIS))
        assertTrue(ids.contains(LevyraThemes.LEVYRA_AURA))
        assertTrue(ids.contains(LevyraThemes.FROST))
        assertTrue(ids.contains(LevyraThemes.AMOLED))
        assertTrue(ids.contains(LevyraThemes.EDITORIAL))
    }
}
