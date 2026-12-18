package com.health.device.core.data

import android.content.Context
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatDelegate
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AppSettings(
    val themeMode: Int = 0,
    val autoRefresh: Boolean = true,
    val refreshIntervalSec: Int = 2
)

object SettingsRepository {

    private const val FILE = "health_device_settings"
    private const val KEY_THEME = "theme_mode"
    private const val KEY_AUTO = "auto_refresh"
    private const val KEY_INTERVAL = "refresh_interval"
    private val intervals = listOf(1, 2, 5, 10)
    private lateinit var prefs: SharedPreferences
    private val _settings = MutableStateFlow(AppSettings())
    val settings: StateFlow<AppSettings> = _settings.asStateFlow()

    fun init(context: Context) {
        prefs = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
        _settings.value = AppSettings(
            themeMode = prefs.getInt(KEY_THEME, 0),
            autoRefresh = prefs.getBoolean(KEY_AUTO, true),
            refreshIntervalSec = prefs.getInt(KEY_INTERVAL, 2)
        )
        applyTheme(_settings.value.themeMode)
    }

    fun setThemeMode(mode: Int) {
        _settings.value = _settings.value.copy(themeMode = mode)
        prefs.edit().putInt(KEY_THEME, mode).apply()
        applyTheme(mode)
    }

    fun setAutoRefresh(enabled: Boolean) {
        _settings.value = _settings.value.copy(autoRefresh = enabled)
        prefs.edit().putBoolean(KEY_AUTO, enabled).apply()
    }

    fun cycleInterval() {
        val index = intervals.indexOf(_settings.value.refreshIntervalSec)
        val next = intervals[(index + 1) % intervals.size]
        _settings.value = _settings.value.copy(refreshIntervalSec = next)
        prefs.edit().putInt(KEY_INTERVAL, next).apply()
    }

    private fun applyTheme(mode: Int) {
        AppCompatDelegate.setDefaultNightMode(
            when (mode) {
                1 -> AppCompatDelegate.MODE_NIGHT_NO
                2 -> AppCompatDelegate.MODE_NIGHT_YES
                else -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
            }
        )
    }
}
