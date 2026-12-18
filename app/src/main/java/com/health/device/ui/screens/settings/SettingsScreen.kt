package com.health.device.ui.screens.settings

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.health.device.core.data.SettingsRepository
import com.health.device.ui.components.AppIcons
import com.health.device.ui.components.EntranceItem
import com.health.device.ui.components.FloatingNavBar
import com.health.device.ui.components.ScreenScaffold
import com.health.device.ui.components.SectionTitleModifier
import com.health.device.ui.components.StatCard
import com.health.device.ui.components.StatRow
import com.health.device.ui.navigation.Route
import top.yukonga.miuix.kmp.basic.BasicComponent
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.preference.OverlayDropdownPreference
import top.yukonga.miuix.kmp.preference.SwitchPreference
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
fun SettingsScreen(onTab: (Route) -> Unit) {
    val settings by SettingsRepository.settings.collectAsState()
    val intervalIndex = SettingsRepository.refreshIntervals.indexOf(settings.refreshIntervalSec).coerceAtLeast(0)
    ScreenScaffold(
        title = "Settings",
        bottomBar = { FloatingNavBar(selected = Route.Settings, onSelect = onTab) }
    ) {
        SmallTitle(text = "Appearance", modifier = SectionTitleModifier)
        EntranceItem(index = 0) {
            Card(modifier = Modifier.fillMaxWidth()) {
                OverlayDropdownPreference(
                    title = "Theme",
                    summary = "App color scheme",
                    items = listOf("System", "Light", "Dark"),
                    selectedIndex = settings.themeMode,
                    onSelectedIndexChange = { SettingsRepository.setThemeMode(it) },
                    startAction = {
                        Icon(imageVector = AppIcons.Theme, contentDescription = null, tint = MiuixTheme.colorScheme.primary)
                    }
                )
                SwitchPreference(
                    title = "Haptic feedback",
                    summary = "Vibrate on touch",
                    checked = settings.hapticsEnabled,
                    onCheckedChange = { SettingsRepository.setHapticsEnabled(it) },
                    startAction = {
                        Icon(imageVector = AppIcons.Pulse, contentDescription = null, tint = MiuixTheme.colorScheme.primary)
                    }
                )
            }
        }
        SmallTitle(text = "Monitoring", modifier = SectionTitleModifier)
        EntranceItem(index = 1) {
            Card(modifier = Modifier.fillMaxWidth()) {
                SwitchPreference(
                    title = "Auto refresh",
                    summary = "Update metrics periodically",
                    checked = settings.autoRefresh,
                    onCheckedChange = { SettingsRepository.setAutoRefresh(it) },
                    startAction = {
                        Icon(imageVector = AppIcons.Refresh, contentDescription = null, tint = MiuixTheme.colorScheme.primary)
                    }
                )
                OverlayDropdownPreference(
                    title = "Refresh interval",
                    summary = "How often metrics update",
                    items = SettingsRepository.refreshIntervals.map { "$it s" },
                    selectedIndex = intervalIndex,
                    onSelectedIndexChange = { SettingsRepository.setRefreshInterval(it) },
                    startAction = {
                        Icon(imageVector = AppIcons.Timer, contentDescription = null, tint = MiuixTheme.colorScheme.primary)
                    }
                )
                SwitchPreference(
                    title = "Keep screen on",
                    summary = "Prevent sleep while app is open",
                    checked = settings.keepScreenOn,
                    onCheckedChange = { SettingsRepository.setKeepScreenOn(it) },
                    startAction = {
                        Icon(imageVector = AppIcons.Display, contentDescription = null, tint = MiuixTheme.colorScheme.primary)
                    }
                )
            }
        }
        SmallTitle(text = "Units", modifier = SectionTitleModifier)
        EntranceItem(index = 2) {
            Card(modifier = Modifier.fillMaxWidth()) {
                OverlayDropdownPreference(
                    title = "Temperature unit",
                    summary = "Used across the app",
                    items = listOf("Celsius (°C)", "Fahrenheit (°F)"),
                    selectedIndex = settings.temperatureUnit,
                    onSelectedIndexChange = { SettingsRepository.setTemperatureUnit(it) },
                    startAction = {
                        Icon(imageVector = AppIcons.Thermal, contentDescription = null, tint = MiuixTheme.colorScheme.primary)
                    }
                )
            }
        }
        SmallTitle(text = "About", modifier = SectionTitleModifier)
        EntranceItem(index = 3) {
            Card(modifier = Modifier.fillMaxWidth()) {
                BasicComponent(
                    title = "Health Device",
                    summary = "Device health monitor",
                    startAction = {
                        Icon(imageVector = AppIcons.Pulse, contentDescription = null, tint = MiuixTheme.colorScheme.primary)
                    },
                    onClick = {}
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        EntranceItem(index = 4) {
            StatCard {
                StatRow(label = "Version", value = "1.0.0-beta")
                StatRow(label = "Package", value = "com.health.device")
                StatRow(label = "Build type", value = "Release")
                StatRow(label = "Min Android", value = "10 (API 29)")
                StatRow(label = "UI", value = "MIUIX 0.9.4")
            }
        }
    }
}
