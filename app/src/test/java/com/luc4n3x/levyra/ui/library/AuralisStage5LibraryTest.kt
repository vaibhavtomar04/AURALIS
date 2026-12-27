package com.luc4n3x.levyra.ui.library

import com.luc4n3x.levyra.ui.theme.AuralisColors
import com.luc4n3x.levyra.ui.theme.LevyraThemes
import com.luc4n3x.levyra.ui.theme.levyraColorScheme
import org.junit.Assert.assertEquals
import org.junit.Test

class AuralisStage5LibraryTest {
    @Test
    fun smartCollectionConstantsRemainStableForNavigation() {
        assertEquals("favorites", SMART_COLLECTION_FAVORITES)
        assertEquals("recent", SMART_COLLECTION_RECENT)
        assertEquals("mostPlayed", SMART_COLLECTION_MOST_PLAYED)
    }

    @Test
    fun auralisSchemeProvidesDistinctPrimaryAndSecondaryAccentsForLibrary() {
        val scheme = levyraColorScheme(LevyraThemes.auralis)
        assertEquals(AuralisColors.Emerald, scheme.primary)
        assertEquals(AuralisColors.Copper, scheme.secondary)
        assertEquals(AuralisColors.Surface, scheme.surfaceVariant)
        assertEquals(AuralisColors.BackgroundPrimary, scheme.background)
    }
}
