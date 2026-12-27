package com.luc4n3x.levyra.ui.settings

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luc4n3x.levyra.BuildConfig
import com.luc4n3x.levyra.ui.components.AuralisStatusBadge
import com.luc4n3x.levyra.ui.components.AuralisWordmark
import com.luc4n3x.levyra.ui.i18n.LocalLevyraStrings
import com.luc4n3x.levyra.ui.i18n.settingsFooterExitApplication
import com.luc4n3x.levyra.ui.theme.AuralisColors
import com.luc4n3x.levyra.ui.theme.AuralisShapes
import com.luc4n3x.levyra.ui.theme.AuralisSpacing

internal const val AURALIS_TAGLINE = "Your Music. Your Atmosphere."
internal const val AURALIS_LICENSE_LABEL = "GNU GPL v3.0"
internal const val AURALIS_ATTRIBUTION = "Based on Levyra by LUC4N3X"
internal const val AURALIS_OPEN_SOURCE_CREDITS =
    "Built with Kotlin, Jetpack Compose, Media3, Room, Coil, OkHttp, QuickJS-NG, LRCLIB, BetterLyrics & AutoEq"
private const val UPSTREAM_LEGAL_URL =
    "https://github.com/LUC4N3X/Levyra-deepsound/blob/main/docs/legal/LEGAL.md"

/**
 * Extracted AURALIS About & Attribution footer.
 * Preserves original GPL v3.0 / LUC4N3X attribution without routing users to upstream update/issue channels.
 */
@Composable
internal fun AboutAuralisFooter(
    onExitApplication: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = LocalLevyraStrings.current
    val context = LocalContext.current
    val version = BuildConfig.VERSION_NAME.removeSuffix("-pr-diagnostics")

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 24.dp, bottom = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextButton(onClick = onExitApplication) {
            Text(settingsFooterExitApplication(strings.code))
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(Dp.Hairline)
                .background(AuralisColors.OutlineSubtle)
        )
        Spacer(modifier = Modifier.height(18.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(AuralisColors.Surface, AuralisShapes.Card)
                .padding(horizontal = AuralisSpacing.lg, vertical = AuralisSpacing.lg),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(AuralisSpacing.sm)
        ) {
            AuralisWordmark()
            Text(
                text = "$AURALIS_TAGLINE  ·  v$version",
                color = AuralisColors.TextSecondary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )
            AuralisStatusBadge(
                label = AURALIS_LICENSE_LABEL,
                accent = AuralisColors.Copper
            )
            Text(
                text = AURALIS_ATTRIBUTION,
                color = AuralisColors.TextSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center
            )
            Text(
                text = AURALIS_OPEN_SOURCE_CREDITS,
                color = AuralisColors.TextTertiary,
                fontSize = 10.sp,
                lineHeight = 14.sp,
                textAlign = TextAlign.Center
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier
                .heightIn(min = 48.dp)
                .clickable {
                    runCatching {
                        context.startActivity(
                            Intent(Intent.ACTION_VIEW, Uri.parse(UPSTREAM_LEGAL_URL))
                        )
                    }
                }
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.Info,
                contentDescription = null,
                tint = AuralisColors.TextSecondary.copy(alpha = 0.72f),
                modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = strings.legalInformation,
                color = AuralisColors.TextSecondary.copy(alpha = 0.80f),
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )
        }
    }
}
