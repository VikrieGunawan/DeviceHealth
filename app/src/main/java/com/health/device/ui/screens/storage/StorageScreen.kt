package com.health.device.ui.screens.storage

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
fun StorageScreen(onBack: () -> Unit) {
    val snapshot by DeviceMonitor.state.collectAsState()
    val storage = snapshot.storage
    ScreenScaffold(title = "Storage", onBack = onBack) {
        EntranceItem(index = 0) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    HealthGauge(
                        value = storage.usedFraction * 100f,
                        color = AppColors.usage(storage.usedFraction),
                        label = "Storage used",
                        caption = Formatters.percent(storage.usedFraction)
                    )
                }
            }
        }
        SmallTitle(text = "Internal storage", modifier = SectionTitleModifier)
        EntranceItem(index = 1) {
            Card(modifier = Modifier.fillMaxWidth()) {
                StatRow(label = "Total", value = Formatters.bytes(storage.totalBytes))
                StatRow(label = "Used", value = Formatters.bytes(storage.usedBytes))
                StatRow(label = "Free", value = Formatters.bytes(storage.freeBytes))
            }
        }
    }
}
