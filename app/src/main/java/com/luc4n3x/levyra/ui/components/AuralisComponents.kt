package com.luc4n3x.levyra.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luc4n3x.levyra.ui.theme.AuralisColors
import com.luc4n3x.levyra.ui.theme.AuralisGradients
import com.luc4n3x.levyra.ui.theme.AuralisShapes
import com.luc4n3x.levyra.ui.theme.AuralisSpacing

@Composable
fun AuralisWordmark(
    modifier: Modifier = Modifier,
    showTagline: Boolean = false
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AuralisSpacing.sm)
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(AuralisColors.Emerald)
        )
        Text(
            text = "AURALIS",
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.4.sp
            ),
            color = AuralisColors.TextPrimary
        )
        if (showTagline) {
            Text(
                text = "Your Music. Your Atmosphere.",
                style = MaterialTheme.typography.labelSmall,
                color = AuralisColors.TextSecondary
            )
        }
    }
}

@Composable
fun AuralisAtmosphereSurface(
    modifier: Modifier = Modifier,
    accent: Color = AuralisColors.Emerald,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier.background(AuralisGradients.atmosphere(accent)),
        content = content
    )
}

@Composable
fun AuralisStatusBadge(
    label: String,
    modifier: Modifier = Modifier,
    accent: Color = AuralisColors.Emerald
) {
    Box(
        modifier = modifier
            .clip(AuralisShapes.Pill)
            .background(accent.copy(alpha = 0.14f))
            .border(1.dp, accent.copy(alpha = 0.32f), AuralisShapes.Pill)
            .padding(horizontal = AuralisSpacing.md, vertical = AuralisSpacing.xs)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            color = accent
        )
    }
}
