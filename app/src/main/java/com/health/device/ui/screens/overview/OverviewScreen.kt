package com.health.device.ui.screens.overview

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.health.device.core.data.DeviceMonitor
import com.health.device.core.model.DeviceSnapshot
import com.health.device.core.util.Formatters
import com.health.device.ui.components.AppColors
import com.health.device.ui.components.AppIcons
import com.health.device.ui.components.ContentCard
import com.health.device.ui.components.EntranceItem
import com.health.device.ui.components.FloatingNavBar
import com.health.device.ui.components.HealthGauge
import com.health.device.ui.components.MetricTile
import com.health.device.ui.components.ScreenScaffold
import com.health.device.ui.components.SectionTitleModifier
import com.health.device.ui.navigation.Route
import top.yukonga.miuix.kmp.basic.BasicComponent
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.IconButton
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
fun OverviewScreen(onOpen: (Route) -> Unit, onTab: (Route) -> Unit) {
    val snapshot by DeviceMonitor.state.collectAsState()
    ScreenScaffold(
        title = "Health Device",
        actions = {
            IconButton(onClick = { DeviceMonitor.refresh() }) {
                Icon(
                    imageVector = AppIcons.Refresh,
                    contentDescription = "Refresh",
                    tint = MiuixTheme.colorScheme.onSurface
                )
            }
        },
        bottomBar = { FloatingNavBar(selected = Route.Overview, onSelect = onTab) }
    ) {
        EntranceItem(index = 0) {
            ContentCard {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    HealthGauge(
                        value = snapshot.health.overall.toFloat(),
                        color = AppColors.score(snapshot.health.overall),
                        label = "Health score",
                        caption = snapshot.health.status.label
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Updated " + Formatters.clock(snapshot.timestamp),
                        fontSize = 12.sp,
                        color = MiuixTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                }
            }
        }
        SmallTitle(text = "Metrics", modifier = SectionTitleModifier)
        EntranceItem(index = 1) {
            MetricGrid(snapshot = snapshot, onOpen = onOpen)
        }
        SmallTitle(text = "Device", modifier = SectionTitleModifier)
        EntranceItem(index = 2) {
            Card(modifier = Modifier.fillMaxWidth()) {
                BasicComponent(
                    title = snapshot.device.model.ifBlank { "Device" },
                    summary = "Android " + snapshot.device.androidRelease + " · SDK " + snapshot.device.sdkInt,
                    startAction = {
                        Icon(imageVector = AppIcons.Device, contentDescription = null, tint = MiuixTheme.colorScheme.primary)
                    },
                    onClick = { onOpen(Route.Device) }
                )
                BasicComponent(
                    title = "Display",
                    summary = "Resolution and refresh rate",
                    startAction = {
                        Icon(imageVector = AppIcons.Display, contentDescription = null, tint = MiuixTheme.colorScheme.primary)
                    },
                    onClick = { onOpen(Route.Display) }
                )
                BasicComponent(
                    title = "Uptime",
                    summary = Formatters.duration(snapshot.device.uptimeMillis),
                    startAction = {
                        Icon(imageVector = AppIcons.Timer, contentDescription = null, tint = MiuixTheme.colorScheme.primary)
                    },
                    onClick = {}
                )
            }
        }
    }
}

private data class MetricSpec(
    val route: Route,
    val icon: ImageVector,
    val title: String,
    val value: String,
    val fraction: Float,
    val color: Color
)

@Composable
private fun MetricGrid(snapshot: DeviceSnapshot, onOpen: (Route) -> Unit) {
    val cpuFraction = (snapshot.cpu.usagePercent ?: 20f) / 100f
    val items = listOf(
        MetricSpec(
            Route.Battery, AppIcons.Battery, "Battery",
            "${snapshot.battery.levelPercent}%",
            snapshot.battery.levelPercent / 100f,
            AppColors.level(snapshot.battery.levelPercent)
        ),
        MetricSpec(
            Route.Memory, AppIcons.Memory, "Memory",
            Formatters.percent(snapshot.memory.usedFraction),
            snapshot.memory.usedFraction,
            AppColors.usage(snapshot.memory.usedFraction)
        ),
        MetricSpec(
            Route.Storage, AppIcons.Storage, "Storage",
            Formatters.percent(snapshot.storage.usedFraction),
            snapshot.storage.usedFraction,
            AppColors.usage(snapshot.storage.usedFraction)
        ),
        MetricSpec(
            Route.Cpu, AppIcons.Cpu, "CPU",
            snapshot.cpu.usagePercent?.let { Formatters.percent(it / 100f) } ?: "${snapshot.cpu.coreCount} cores",
            cpuFraction,
            AppColors.usage(cpuFraction)
        ),
        MetricSpec(
            Route.Network, AppIcons.Network, "Network",
            snapshot.network.transport,
            if (snapshot.network.validated) 1f else 0.25f,
            if (snapshot.network.validated) AppColors.Excellent else AppColors.Fair
        ),
        MetricSpec(
            Route.Thermal, AppIcons.Thermal, "Thermal",
            snapshot.thermal.label,
            snapshot.thermal.status / 6f,
            AppColors.thermal(snapshot.thermal.status)
        )
    )
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val columns = if (maxWidth > 560.dp) 3 else 2
        Column {
            items.chunked(columns).forEach { rowItems ->
                Row(modifier = Modifier.fillMaxWidth()) {
                    rowItems.forEach { spec ->
                        MetricTile(
                            icon = spec.icon,
                            title = spec.title,
                            value = spec.value,
                            fraction = spec.fraction,
                            color = spec.color,
                            modifier = Modifier.weight(1f).padding(4.dp),
                            onClick = { onOpen(spec.route) }
                        )
                    }
                    repeat(columns - rowItems.size) {
                        Spacer(modifier = Modifier.weight(1f).padding(4.dp))
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
            }
        }
    }
}
