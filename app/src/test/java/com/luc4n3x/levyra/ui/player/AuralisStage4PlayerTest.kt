package com.luc4n3x.levyra.ui.player

import androidx.compose.ui.graphics.Color
import com.luc4n3x.levyra.domain.PlayerColorMode
import com.luc4n3x.levyra.ui.harmonizePlayerAccents
import com.luc4n3x.levyra.ui.miniPlayerSpinAngle
import com.luc4n3x.levyra.ui.playerFixedAccents
import com.luc4n3x.levyra.ui.theme.AuralisColors
import com.luc4n3x.levyra.ui.theme.LevyraPlayerDesign
import com.luc4n3x.levyra.ui.theme.LevyraThemes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class AuralisStage4PlayerTest {
    @Test
    fun playerDesignUsesAuralisObsidianAndTextTokens() {
        assertEquals(AuralisColors.TextPrimary, LevyraPlayerDesign.TextPrimary)
        assertEquals(AuralisColors.TextSecondary, LevyraPlayerDesign.TextSecondary)
        assertEquals(AuralisColors.TextTertiary, LevyraPlayerDesign.TextTertiary)
    }

    @Test
    fun fixedAccentsUseDynamicNullAndThemePairForAuralis() {
        assertNull(playerFixedAccents(PlayerColorMode.Dynamic, LevyraThemes.auralis, 0))
        val themed = playerFixedAccents(PlayerColorMode.Theme, LevyraThemes.auralis, 0)
        assertNotNull(themed)
    }

    @Test
    fun mistDecodeResolutionRespectsHardwareBlurSdkThreshold() {
        assertEquals(96, mistDecodePxForApi(31))
        assertEquals(96, mistDecodePxForApi(35))
        assertEquals(512, mistDecodePxForApi(30))
        assertEquals(512, mistDecodePxForApi(26))
    }

    @Test
    fun miniPlayerSpinAngleWrapsSmoothlyWithinSweep() {
        assertEquals(0f, miniPlayerSpinAngle(start = 0f, elapsedMillis = 0L), 0.001f)
        assertEquals(180f, miniPlayerSpinAngle(start = 0f, elapsedMillis = 7_000L, periodMillis = 14_000), 0.001f)
        assertEquals(0f, miniPlayerSpinAngle(start = 0f, elapsedMillis = 14_000L, periodMillis = 14_000), 0.001f)
    }

    @Test
    fun harmonizePlayerAccentsPreservesNonConflictingPair() {
        val pair = harmonizePlayerAccents(AuralisColors.Emerald, AuralisColors.Copper)
        assertEquals(AuralisColors.Emerald, pair.primary)
        assertEquals(AuralisColors.Copper, pair.secondary)
    }
}
