package com.luc4n3x.levyra.desktop.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AuralisDesktopStage7Test {
    @Test
    fun appInfoExposesAuralisIdentityAndAttribution() {
        assertEquals("AURALIS", AppInfo.APP_NAME)
        assertEquals("Your Music. Your Atmosphere.", AppInfo.TAGLINE)
        assertEquals("GNU GPL v3.0", AppInfo.LICENSE_LABEL)
        assertTrue(AppInfo.ATTRIBUTION.contains("LUC4N3X"))
        assertTrue(AppInfo.ATTRIBUTION.contains("Levyra"))
    }

    @Test
    fun launchRouterAcceptsBothAuralisAndLevyraDeepLinks() {
        assertEquals("auralis://playlist/123", DesktopLinkRouter.launchPayload(arrayOf("auralis://playlist/123")))
        assertEquals("levyra://playlist/123", DesktopLinkRouter.launchPayload(arrayOf("levyra://playlist/123")))
    }
}
