package com.health.device.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import top.yukonga.miuix.kmp.theme.ColorSchemeMode
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.ThemeController

@Composable
fun AppTheme(themeMode: Int, content: @Composable () -> Unit) {
    val controller = remember(themeMode) {
        ThemeController(
            when (themeMode) {
                1 -> ColorSchemeMode.Light
                2 -> ColorSchemeMode.Dark
                else -> ColorSchemeMode.System
            }
        )
    }
    MiuixTheme(controller = controller) {
        content()
    }
}
