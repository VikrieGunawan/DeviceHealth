package com.health.device.ui.screens.display

import android.app.Activity
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.health.device.ui.components.EntranceItem
import com.health.device.ui.components.ScreenScaffold
import com.health.device.ui.components.SectionTitleModifier
import com.health.device.ui.components.StatRow
import com.health.device.ui.components.StatusPill
import java.util.Locale
import kotlin.math.pow
import kotlin.math.sqrt
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
fun DisplayScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val density = LocalDensity.current
    val configuration = LocalConfiguration.current
    val densityDpi = context.resources.displayMetrics.densityDpi
    val display = (context as? Activity)?.display
    val mode = display?.mode
    val widthPx = mode?.physicalWidth ?: 0
    val heightPx = mode?.physicalHeight ?: 0
    val refreshRate = display?.refreshRate ?: 0f
    val diagonal = if (widthPx > 0 && heightPx > 0 && densityDpi > 0) {
        sqrt(
            (widthPx.toDouble() / densityDpi).pow(2) +
                (heightPx.toDouble() / densityDpi).pow(2)
        )
    } else {
        0.0
    }
    ScreenScaffold(title = "Display", onBack = onBack) {
        EntranceItem(index = 0) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (widthPx > 0) "$widthPx × $heightPx" else "Unavailable",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = MiuixTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    StatusPill(
                        text = String.format(Locale.US, "%.0f Hz", refreshRate),
                        color = MiuixTheme.colorScheme.primary
                    )
                }
            }
        }
        SmallTitle(text = "Panel", modifier = SectionTitleModifier)
        EntranceItem(index = 1) {
            Card(modifier = Modifier.fillMaxWidth()) {
                StatRow(label = "Resolution", value = if (widthPx > 0) "$widthPx × $heightPx px" else "Unavailable")
                StatRow(label = "Refresh rate", value = String.format(Locale.US, "%.0f Hz", refreshRate))
                StatRow(label = "Density", value = "$densityDpi dpi")
                StatRow(label = "Scale factor", value = String.format(Locale.US, "%.2fx", density.density))
                StatRow(label = "Diagonal", value = if (diagonal > 0.0) String.format(Locale.US, "%.1f in", diagonal) else "Unavailable")
                StatRow(label = "Screen size", value = "${configuration.screenWidthDp} × ${configuration.screenHeightDp} dp")
            }
        }
    }
}
