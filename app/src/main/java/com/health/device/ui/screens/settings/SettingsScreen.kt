package com.health.device.ui.screens.settings

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.health.device.core.data.SettingsRepository
import com.health.device.ui.components.AppIcons
import com.health.device.ui.components.EntranceItem
import com.health.device.ui.components.FloatingNavBar
import com.health.device.ui.components.ScreenScaffold
import com.health.device.ui.components.SectionTitleModifier
import com.health.device.ui.components.StatRow
import com.health.device.ui.navigation.Route
import top.yukonga.miuix.kmp.basic.BasicComponent
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.preference.ArrowPreference
import top.yukonga.miuix.kmp.preference.SwitchPreference
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
fun SettingsScreen(onTab: (Route) -> Unit) {
    val settings by SettingsRepository.settings.collectAsState()
    val themeNames = listOf("System", "Light", "Dark")
    ScreenScaffold(
        title = "Settings",
        bottomBar = { FloatingNavBar(selected = Route.Settings, onSelect = onTab) }
    ) {
        SmallTitle(text = "Appearance", modifier = SectionTitleModifier)
        EntranceItem(index = 0) {
            Card(modifier = Modifier.fillMaxWidth()) {
                ArrowPreference(
                    title = "Theme",
                    summary = themeNames[settings.themeMode],
                    startAction = {
                        Icon(imageVector = AppIcons.Theme, contentDescription = null, tint = MiuixTheme.colorScheme.primary)
                    },
                    onClick = { SettingsRepository.setThemeMode((settings.themeMode + 1) % themeNames.size) }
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
                ArrowPreference(
                    title = "Refresh interval",
                    summary = "${settings.refreshIntervalSec} s",
                    startAction = {
                        Icon(imageVector = AppIcons.Timer, contentDescription = null, tint = MiuixTheme.colorScheme.primary)
                    },
                    onClick = { SettingsRepository.cycleInterval() }
                )
            }
        }
        SmallTitle(text = "About", modifier = SectionTitleModifier)
        EntranceItem(index = 2) {
            Card(modifier = Modifier.fillMaxWidth()) {
                BasicComponent(
                    title = "Health Device",
                    summary = "Device health monitor",
                    startAction = {
                        Icon(imageVector = AppIcons.Pulse, contentDescription = null, tint = MiuixTheme.colorScheme.primary)
                    },
                    onClick = {}
                )
                StatRow(label = "Version", value = "1.0.0-beta")
                StatRow(label = "Package", value = "com.health.device")
                StatRow(label = "Min Android", value = "10 (API 29)")
                StatRow(label = "UI", value = "MIUIX")
            }
        }
    }
}
