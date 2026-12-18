package com.health.device.ui.screens.device

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.health.device.core.data.DeviceMonitor
import com.health.device.core.util.Formatters
import com.health.device.ui.components.EntranceItem
import com.health.device.ui.components.ScreenScaffold
import com.health.device.ui.components.SectionTitleModifier
import com.health.device.ui.components.StatRow
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.SmallTitle

@Composable
fun DeviceScreen(onBack: () -> Unit) {
    val snapshot by DeviceMonitor.state.collectAsState()
    val device = snapshot.device
    ScreenScaffold(title = "Device", onBack = onBack) {
        SmallTitle(text = "Identity", modifier = SectionTitleModifier)
        EntranceItem(index = 0) {
            Card(modifier = Modifier.fillMaxWidth()) {
                StatRow(label = "Brand", value = device.brand.ifBlank { "Unknown" })
                StatRow(label = "Manufacturer", value = device.manufacturer.ifBlank { "Unknown" })
                StatRow(label = "Model", value = device.model.ifBlank { "Unknown" })
                StatRow(label = "Device", value = device.device.ifBlank { "Unknown" })
                StatRow(label = "Product", value = device.product.ifBlank { "Unknown" })
            }
        }
        SmallTitle(text = "Platform", modifier = SectionTitleModifier)
        EntranceItem(index = 1) {
            Card(modifier = Modifier.fillMaxWidth()) {
                StatRow(label = "Board", value = device.board.ifBlank { "Unknown" })
                StatRow(label = "Hardware", value = device.hardware.ifBlank { "Unknown" })
                StatRow(label = "Bootloader", value = device.bootloader.ifBlank { "Unknown" })
            }
        }
        SmallTitle(text = "System", modifier = SectionTitleModifier)
        EntranceItem(index = 2) {
            Card(modifier = Modifier.fillMaxWidth()) {
                StatRow(label = "Android version", value = device.androidRelease.ifBlank { "Unknown" })
                StatRow(label = "SDK", value = device.sdkInt.toString())
                StatRow(label = "Security patch", value = device.securityPatch.ifBlank { "Unknown" })
                StatRow(label = "Build", value = device.buildDisplay.ifBlank { "Unknown" })
                StatRow(label = "Build type", value = device.buildType.ifBlank { "Unknown" })
                StatRow(label = "Uptime", value = Formatters.duration(device.uptimeMillis))
            }
        }
    }
}
