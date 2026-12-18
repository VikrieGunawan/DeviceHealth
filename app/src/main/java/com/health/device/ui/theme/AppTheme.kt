package com.health.device.ui.theme

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalConfiguration
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
fun AppTheme(themeMode: Int, content: @Composable () -> Unit) {
    val base = LocalConfiguration.current
    val configuration = remember(base, themeMode) {
        when (themeMode) {
            1 -> Configuration(base).apply {
                uiMode = (uiMode and Configuration.UI_MODE_NIGHT_MASK.inv()) or Configuration.UI_MODE_NIGHT_NO
            }
            2 -> Configuration(base).apply {
                uiMode = (uiMode and Configuration.UI_MODE_NIGHT_MASK.inv()) or Configuration.UI_MODE_NIGHT_YES
            }
            else -> base
        }
    }
    CompositionLocalProvider(LocalConfiguration provides configuration) {
        MiuixTheme {
            content()
        }
    }
}
