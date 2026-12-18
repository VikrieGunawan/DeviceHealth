package com.health.device.ui.screens.thermal

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.health.device.core.data.DeviceMonitor
import com.health.device.ui.components.AnimatedMeter
import com.health.device.ui.components.AppColors
import com.health.device.ui.components.ContentCard
import com.health.device.ui.components.EntranceItem
import com.health.device.ui.components.ScreenScaffold
import com.health.device.ui.components.SectionTitleModifier
import com.health.device.ui.components.StatCard
import com.health.device.ui.components.StatRow
import com.health.device.ui.components.StatusPill
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.theme.MiuixTheme

private fun thermalDescription(status: Int): String = when (status) {
    0 -> "No thermal throttling is active. The device is running at full performance."
    1 -> "Light throttling. Background work may be slightly limited."
    2 -> "Moderate throttling. Performance is being reduced to control temperature."
    3 -> "Severe throttling. Performance is significantly limited."
    4 -> "Critical throttling. The device is very hot."
    5 -> "Emergency level. The device may shut down soon."
    else -> "Shutdown level. Immediate cooling is required."
}

@Composable
fun ThermalScreen(onBack: () -> Unit) {
    val snapshot by DeviceMonitor.state.collectAsState()
    val thermal = snapshot.thermal
    val color = AppColors.thermal(thermal.status)
    ScreenScaffold(title = "Thermal", onBack = onBack) {
        EntranceItem(index = 0) {
            ContentCard {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = thermal.label,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = MiuixTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    StatusPill(text = "Level ${thermal.status} / 6", color = color)
                    Spacer(modifier = Modifier.height(12.dp))
                    AnimatedMeter(fraction = thermal.status / 6f, color = color)
                }
            }
        }
        SmallTitle(text = "Status", modifier = SectionTitleModifier)
        EntranceItem(index = 1) {
            StatCard {
                StatRow(label = "Thermal status", value = thermal.label)
                StatRow(label = "Throttle level", value = "${thermal.status} / 6")
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = thermalDescription(thermal.status),
                    fontSize = 13.sp,
                    color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }
        }
    }
}
