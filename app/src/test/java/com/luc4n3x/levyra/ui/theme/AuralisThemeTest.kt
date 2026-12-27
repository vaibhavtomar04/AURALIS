package com.luc4n3x.levyra.ui.theme

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class AuralisThemeTest {
    @Test
    fun auralisIsDefaultDarkPaletteWithExpectedTokens() {
        val palette = LevyraThemes.byId("unknown_theme_id")
        assertEquals(AuralisPaletteId, palette.id)
        assertEquals("AURALIS", palette.label)
        assertFalse(palette.isLight)
        assertEquals(AuralisColors.BackgroundPrimary, palette.black)
        assertEquals(AuralisColors.BackgroundSecondary, palette.ink)
        assertEquals(AuralisColors.Surface, palette.panel)
        assertEquals(AuralisColors.Emerald, palette.cyan)
        assertEquals(AuralisColors.Copper, palette.violet)
        assertEquals(AuralisColors.TextPrimary, palette.text)
        assertEquals(AuralisColors.TextSecondary, palette.muted)
    }

    @Test
    fun legacyLevyraAuraIdStillResolvesForExistingPreferences() {
        assertEquals(LevyraThemes.LEVYRA_AURA, LevyraThemes.byId(LevyraThemes.LEVYRA_AURA).id)
        assertEquals(LevyraThemes.LEVYRA_AURA, LevyraThemes.byId("apple_music").id)
    }

    @Test
    fun auralisColorSchemeMapsCanonicalBrandRoles() {
        val scheme = levyraColorScheme(LevyraThemes.auralis)
        assertEquals(AuralisColors.Emerald, scheme.primary)
        assertEquals(AuralisColors.Copper, scheme.secondary)
        assertEquals(AuralisColors.BackgroundPrimary, scheme.background)
        assertEquals(AuralisColors.BackgroundSecondary, scheme.surface)
        assertEquals(AuralisColors.Surface, scheme.surfaceVariant)
        assertEquals(AuralisColors.TextPrimary, scheme.onBackground)
        assertEquals(AuralisColors.TextSecondary, scheme.onSurfaceVariant)
    }
}
