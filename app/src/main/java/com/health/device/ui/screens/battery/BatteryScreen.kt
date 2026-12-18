package com.health.device.ui.screens.battery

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
import androidx.compose.ui.unit.dp
import com.health.device.core.data.DeviceMonitor
import com.health.device.core.util.Formatters
import com.health.device.ui.components.AnimatedMeter
import com.health.device.ui.components.AppColors
import com.health.device.ui.components.ContentCard
import com.health.device.ui.components.EntranceItem
import com.health.device.ui.components.HealthGauge
import com.health.device.ui.components.ScreenScaffold
import com.health.device.ui.components.SectionTitleModifier
import com.health.device.ui.components.StatCard
import com.health.device.ui.components.StatRow
import top.yukonga.miuix.kmp.basic.SmallTitle

@Composable
fun BatteryScreen(onBack: () -> Unit) {
    val snapshot by DeviceMonitor.state.collectAsState()
    val battery = snapshot.battery
    ScreenScaffold(title = "Battery", onBack = onBack) {
        EntranceItem(index = 0) {
            ContentCard {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    HealthGauge(
                        value = battery.levelPercent.toFloat(),
                        color = AppColors.level(battery.levelPercent),
                        label = "Charge level",
                        caption = battery.status
                    )
                }
            }
        }
        SmallTitle(text = "Status", modifier = SectionTitleModifier)
        EntranceItem(index = 1) {
            StatCard {
                StatRow(label = "Status", value = battery.status)
                StatRow(label = "Health", value = battery.health)
                StatRow(label = "Power source", value = battery.charging)
                StatRow(label = "Technology", value = battery.technology)
            }
        }
        SmallTitle(text = "Measurements", modifier = SectionTitleModifier)
        EntranceItem(index = 2) {
            StatCard {
                StatRow(label = "Temperature", value = Formatters.temperature(battery.temperatureC))
                Spacer(modifier = Modifier.height(6.dp))
                AnimatedMeter(
                    fraction = (battery.temperatureC / 50f).coerceIn(0f, 1f),
                    color = AppColors.thermal(if (battery.temperatureC >= 42f) 2 else 0),
                    modifier = Modifier.padding(horizontal = 16.dp),
                    height = 6.dp
                )
                Spacer(modifier = Modifier.height(6.dp))
                StatRow(label = "Voltage", value = Formatters.voltage(battery.voltageMv))
                StatRow(label = "Current", value = battery.currentUa?.let { Formatters.current(it) } ?: "Unavailable")
                StatRow(label = "Charge counter", value = battery.chargeCounterUah?.let { Formatters.charge(it) } ?: "Unavailable")
            }
        }
    }
}
