package com.health.device.ui.screens.monitor

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.health.device.core.data.DeviceMonitor
import com.health.device.core.data.SettingsRepository
import com.health.device.core.util.Formatters
import com.health.device.ui.components.AnimatedMeter
import com.health.device.ui.components.AppColors
import com.health.device.ui.components.AppIcons
import com.health.device.ui.components.ContentCard
import com.health.device.ui.components.EntranceItem
import com.health.device.ui.components.FloatingNavBar
import com.health.device.ui.components.ScreenScaffold
import com.health.device.ui.components.StatRow
import com.health.device.ui.components.StatusPill
import com.health.device.ui.navigation.Route
import top.yukonga.miuix.kmp.basic.Button
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.IconButton
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.preference.ArrowPreference
import top.yukonga.miuix.kmp.theme.MiuixTheme

private data class MonitorDetail(val label: String, val onClick: () -> Unit)

@Composable
fun MonitorScreen(onOpen: (Route) -> Unit, onTab: (Route) -> Unit) {
    val snapshot by DeviceMonitor.state.collectAsState()
    val settings by SettingsRepository.settings.collectAsState()
    ScreenScaffold(
        title = "Monitor",
        actions = {
            IconButton(onClick = { DeviceMonitor.refresh() }) {
                Icon(
                    imageVector = AppIcons.Refresh,
                    contentDescription = "Refresh",
                    tint = MiuixTheme.colorScheme.onSurface
                )
            }
        },
        bottomBar = { FloatingNavBar(selected = Route.Monitor, onSelect = onTab) }
    ) {
        EntranceItem(index = 0) {
            ContentCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Live monitoring",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MiuixTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (settings.autoRefresh) "Every ${settings.refreshIntervalSec} s" else "Manual refresh",
                            fontSize = 12.sp,
                            color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                    Button(onClick = { DeviceMonitor.refresh() }) {
                        Text(
                            text = "Scan now",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MiuixTheme.colorScheme.onPrimary
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        EntranceItem(index = 1) {
            MonitorSection(
                icon = AppIcons.Battery,
                title = "Battery",
                pill = "${snapshot.battery.levelPercent}%",
                pillColor = AppColors.level(snapshot.battery.levelPercent),
                fraction = snapshot.battery.levelPercent / 100f,
                meterColor = AppColors.level(snapshot.battery.levelPercent),
                rows = listOf(
                    "Temperature" to Formatters.temperature(snapshot.battery.temperatureC),
                    "Power source" to snapshot.battery.charging
                ),
                details = listOf(MonitorDetail("Battery details") { onOpen(Route.Battery) })
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        EntranceItem(index = 2) {
            MonitorSection(
                icon = AppIcons.Cpu,
                title = "Performance",
                pill = snapshot.cpu.usagePercent?.let { Formatters.percent(it / 100f) } ?: "Live",
                pillColor = AppColors.usage((snapshot.cpu.usagePercent ?: 20f) / 100f),
                fraction = (snapshot.cpu.usagePercent ?: 20f) / 100f,
                meterColor = AppColors.usage((snapshot.cpu.usagePercent ?: 20f) / 100f),
                rows = listOf(
                    "Memory used" to (Formatters.bytes(snapshot.memory.usedBytes) + " / " + Formatters.bytes(snapshot.memory.totalBytes)),
                    "CPU cores" to snapshot.cpu.coreCount.toString()
                ),
                details = listOf(
                    MonitorDetail("CPU details") { onOpen(Route.Cpu) },
                    MonitorDetail("Memory details") { onOpen(Route.Memory) }
                )
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        EntranceItem(index = 3) {
            MonitorSection(
                icon = AppIcons.Storage,
                title = "Storage",
                pill = Formatters.percent(snapshot.storage.usedFraction),
                pillColor = AppColors.usage(snapshot.storage.usedFraction),
                fraction = snapshot.storage.usedFraction,
                meterColor = AppColors.usage(snapshot.storage.usedFraction),
                rows = listOf(
                    "Used" to Formatters.bytes(snapshot.storage.usedBytes),
                    "Free" to Formatters.bytes(snapshot.storage.freeBytes)
                ),
                details = listOf(MonitorDetail("Storage details") { onOpen(Route.Storage) })
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        EntranceItem(index = 4) {
            MonitorSection(
                icon = AppIcons.Network,
                title = "Network",
                pill = snapshot.network.transport,
                pillColor = if (snapshot.network.validated) AppColors.Excellent else AppColors.Fair,
                fraction = if (snapshot.network.validated) 1f else 0.25f,
                meterColor = if (snapshot.network.validated) AppColors.Excellent else AppColors.Fair,
                rows = listOf(
                    "Internet access" to if (snapshot.network.validated) "Available" else "Unavailable",
                    "Metered" to if (snapshot.network.metered) "Yes" else "No"
                ),
                details = listOf(MonitorDetail("Network details") { onOpen(Route.Network) })
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        EntranceItem(index = 5) {
            MonitorSection(
                icon = AppIcons.Thermal,
                title = "Thermal",
                pill = snapshot.thermal.label,
                pillColor = AppColors.thermal(snapshot.thermal.status),
                fraction = snapshot.thermal.status / 6f,
                meterColor = AppColors.thermal(snapshot.thermal.status),
                rows = listOf("Throttle level" to "${snapshot.thermal.status} / 6"),
                details = listOf(MonitorDetail("Thermal details") { onOpen(Route.Thermal) })
            )
        }
    }
}

@Composable
private fun MonitorSection(
    icon: ImageVector,
    title: String,
    pill: String,
    pillColor: Color,
    fraction: Float,
    meterColor: Color,
    rows: List<Pair<String, String>>,
    details: List<MonitorDetail>
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = meterColor, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = MiuixTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
            StatusPill(text = pill, color = pillColor)
        }
        Spacer(modifier = Modifier.height(10.dp))
        AnimatedMeter(fraction = fraction, color = meterColor, modifier = Modifier.padding(horizontal = 16.dp))
        Spacer(modifier = Modifier.height(6.dp))
        rows.forEach { StatRow(label = it.first, value = it.second) }
        details.forEach { detail -> ArrowPreference(title = detail.label, onClick = detail.onClick) }
        Spacer(modifier = Modifier.height(4.dp))
    }
}
