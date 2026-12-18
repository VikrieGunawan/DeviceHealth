package com.health.device.ui.screens.cpu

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
fun CpuScreen(onBack: () -> Unit) {
    val snapshot by DeviceMonitor.state.collectAsState()
    val cpu = snapshot.cpu
    val usage = cpu.usagePercent
    ScreenScaffold(title = "Processor", onBack = onBack) {
        EntranceItem(index = 0) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    HealthGauge(
                        value = usage ?: 0f,
                        color = AppColors.usage((usage ?: 20f) / 100f),
                        label = "CPU load",
                        caption = usage?.let { Formatters.percent(it / 100f) } ?: "Unavailable"
                    )
                }
            }
        }
        SmallTitle(text = "Hardware", modifier = SectionTitleModifier)
        EntranceItem(index = 1) {
            Card(modifier = Modifier.fillMaxWidth()) {
                StatRow(label = "Cores", value = cpu.coreCount.toString())
                StatRow(label = "ABIs", value = cpu.abis.joinToString(", ").ifBlank { "Unknown" })
            }
        }
        SmallTitle(text = "Frequencies", modifier = SectionTitleModifier)
        EntranceItem(index = 2) {
            Card(modifier = Modifier.fillMaxWidth()) {
                if (cpu.maxFrequenciesKHz.isEmpty()) {
                    StatRow(label = "Max frequency", value = "Unavailable")
                } else {
                    cpu.maxFrequenciesKHz.forEachIndexed { index, value ->
                        StatRow(label = "Core $index max", value = Formatters.frequency(value))
                    }
                }
                if (cpu.currentFrequenciesKHz.isNotEmpty()) {
                    cpu.currentFrequenciesKHz.forEachIndexed { index, value ->
                        StatRow(label = "Core $index current", value = Formatters.frequency(value))
                    }
                }
            }
        }
    }
}
