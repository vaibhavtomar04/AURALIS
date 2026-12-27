package com.luc4n3x.levyra.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Canonical AURALIS design tokens: dark-first Obsidian / Deep Emerald / Muted Copper.
 * Single source of truth for rebranded surfaces, accents, spacing, and shapes.
 */
object AuralisColors {
    val BackgroundPrimary = Color(0xFF090B0A)
    val BackgroundSecondary = Color(0xFF111613)
    val Surface = Color(0xFF19211C)
    val SurfaceElevated = Color(0xFF222D26)
    val SurfaceHighlight = Color(0xFF2A3830)
    val Emerald = Color(0xFF19C37D)
    val EmeraldDeep = Color(0xFF129760)
    val EmeraldSoft = Color(0x3319C37D)
    val Copper = Color(0xFFC58B60)
    val CopperSoft = Color(0x29C58B60)
    val TextPrimary = Color(0xFFF4F6F3)
    val TextSecondary = Color(0xFFA0AAA2)
    val TextTertiary = Color(0xFF707C73)
    val OutlineSubtle = Color(0x26A0AAA2)
    val OutlineAccent = Color(0x4019C37D)
    val Error = Color(0xFFE05D5D)
}

object AuralisSpacing {
    val xs = 4.dp
    val sm = 8.dp
    val md = 12.dp
    val lg = 16.dp
    val xl = 24.dp
    val xxl = 32.dp
}

object AuralisShapes {
    val ArtworkSmall = RoundedCornerShape(10.dp)
    val ArtworkMedium = RoundedCornerShape(16.dp)
    val ArtworkHero = RoundedCornerShape(24.dp)
    val Card = RoundedCornerShape(18.dp)
    val MiniPlayer = RoundedCornerShape(20.dp)
    val Pill = RoundedCornerShape(999.dp)
}

object AuralisGradients {
    fun atmosphere(accent: Color = AuralisColors.Emerald): Brush = Brush.verticalGradient(
        colors = listOf(
            accent.copy(alpha = 0.22f),
            AuralisColors.BackgroundSecondary.copy(alpha = 0.92f),
            AuralisColors.BackgroundPrimary
        )
    )

    fun cardGlass(): Brush = Brush.verticalGradient(
        colors = listOf(
            AuralisColors.SurfaceElevated.copy(alpha = 0.72f),
            AuralisColors.Surface.copy(alpha = 0.54f)
        )
    )
}

const val AuralisPaletteId = "auralis"

internal fun auralisColorScheme(): ColorScheme = darkColorScheme(
    primary = AuralisColors.Emerald,
    onPrimary = AuralisColors.BackgroundPrimary,
    primaryContainer = AuralisColors.SurfaceElevated,
    onPrimaryContainer = AuralisColors.TextPrimary,
    inversePrimary = AuralisColors.EmeraldDeep,
    secondary = AuralisColors.Copper,
    onSecondary = AuralisColors.BackgroundPrimary,
    secondaryContainer = AuralisColors.Surface,
    onSecondaryContainer = AuralisColors.TextPrimary,
    tertiary = AuralisColors.Copper,
    onTertiary = AuralisColors.BackgroundPrimary,
    tertiaryContainer = AuralisColors.Surface,
    onTertiaryContainer = AuralisColors.Copper,
    background = AuralisColors.BackgroundPrimary,
    onBackground = AuralisColors.TextPrimary,
    surface = AuralisColors.BackgroundSecondary,
    onSurface = AuralisColors.TextPrimary,
    surfaceVariant = AuralisColors.Surface,
    onSurfaceVariant = AuralisColors.TextSecondary,
    surfaceTint = Color.Transparent,
    inverseSurface = AuralisColors.TextPrimary,
    inverseOnSurface = AuralisColors.BackgroundPrimary,
    error = AuralisColors.Error,
    onError = AuralisColors.BackgroundPrimary,
    outline = AuralisColors.OutlineSubtle,
    outlineVariant = AuralisColors.OutlineAccent,
    surfaceDim = AuralisColors.BackgroundPrimary,
    surfaceBright = AuralisColors.SurfaceHighlight,
    surfaceContainerLowest = AuralisColors.BackgroundPrimary,
    surfaceContainerLow = AuralisColors.BackgroundSecondary,
    surfaceContainer = AuralisColors.Surface,
    surfaceContainerHigh = AuralisColors.SurfaceElevated,
    surfaceContainerHighest = AuralisColors.SurfaceHighlight
)
