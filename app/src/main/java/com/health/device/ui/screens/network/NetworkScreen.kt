package com.health.device.ui.screens.network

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

@Composable
fun NetworkScreen(onBack: () -> Unit) {
    val snapshot by DeviceMonitor.state.collectAsState()
    val network = snapshot.network
    val statusColor = if (network.validated) AppColors.Excellent else AppColors.Fair
    ScreenScaffold(title = "Network", onBack = onBack) {
        EntranceItem(index = 0) {
            ContentCard {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = network.transport,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = MiuixTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    StatusPill(
                        text = if (network.validated) "Connected" else "No internet",
                        color = statusColor
                    )
                }
            }
        }
        SmallTitle(text = "Connection", modifier = SectionTitleModifier)
        EntranceItem(index = 1) {
            StatCard {
                StatRow(label = "Transport", value = network.transport)
                StatRow(label = "Internet access", value = if (network.validated) "Available" else "Unavailable")
                StatRow(label = "Metered", value = if (network.metered) "Yes" else "No")
            }
        }
        SmallTitle(text = "Wi-Fi", modifier = SectionTitleModifier)
        EntranceItem(index = 2) {
            StatCard {
                StatRow(label = "Link speed", value = network.linkSpeedMbps?.let { "$it Mbps" } ?: "Unavailable")
                StatRow(label = "Frequency", value = network.frequencyMhz?.let { "$it MHz" } ?: "Unavailable")
                StatRow(label = "Signal", value = network.signalPercent?.let { "$it%" } ?: "Unavailable")
                Spacer(modifier = Modifier.height(6.dp))
                AnimatedMeter(
                    fraction = (network.signalPercent ?: 0) / 100f,
                    color = statusColor,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    height = 6.dp
                )
                Spacer(modifier = Modifier.height(6.dp))
            }
        }
    }
}
