package com.health.device.ui.screens.memory

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.health.device.core.data.DeviceMonitor
import com.health.device.core.util.Formatters
import com.health.device.ui.components.AppColors
import com.health.device.ui.components.EntranceItem
import com.health.device.ui.components.HealthGauge
import com.health.device.ui.components.ScreenScaffold
import com.health.device.ui.components.SectionTitleModifier
import com.health.device.ui.components.StatRow
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.SmallTitle

@Composable
fun MemoryScreen(onBack: () -> Unit) {
    val snapshot by DeviceMonitor.state.collectAsState()
    val memory = snapshot.memory
    ScreenScaffold(title = "Memory", onBack = onBack) {
        EntranceItem(index = 0) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    HealthGauge(
                        value = memory.usedFraction * 100f,
                        color = AppColors.usage(memory.usedFraction),
                        label = "Memory used",
                        caption = Formatters.percent(memory.usedFraction)
                    )
                }
            }
        }
        SmallTitle(text = "Details", modifier = SectionTitleModifier)
        EntranceItem(index = 1) {
            Card(modifier = Modifier.fillMaxWidth()) {
                StatRow(label = "Total", value = Formatters.bytes(memory.totalBytes))
                StatRow(label = "Used", value = Formatters.bytes(memory.usedBytes))
                StatRow(label = "Available", value = Formatters.bytes(memory.availableBytes))
                StatRow(label = "Low memory threshold", value = Formatters.bytes(memory.thresholdBytes))
                StatRow(label = "Low memory state", value = if (memory.lowMemory) "Active" else "Normal")
            }
        }
    }
}
