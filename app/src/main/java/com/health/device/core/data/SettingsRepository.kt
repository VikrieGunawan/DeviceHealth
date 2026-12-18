package com.health.device.core.data

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AppSettings(
    val themeMode: Int = 0,
    val hapticsEnabled: Boolean = true,
    val autoRefresh: Boolean = true,
    val refreshIntervalSec: Int = 2,
    val keepScreenOn: Boolean = false,
    val temperatureUnit: Int = 0
)

object SettingsRepository {

    private const val FILE = "health_device_settings"
    private const val KEY_THEME = "theme_mode"
    private const val KEY_HAPTICS = "haptics_enabled"
    private const val KEY_AUTO = "auto_refresh"
    private const val KEY_INTERVAL = "refresh_interval"
    private const val KEY_KEEP_SCREEN_ON = "keep_screen_on"
    private const val KEY_TEMP_UNIT = "temperature_unit"

    val refreshIntervals = listOf(1, 2, 5, 10, 30)

    private lateinit var prefs: SharedPreferences
    private val _settings = MutableStateFlow(AppSettings())
    val settings: StateFlow<AppSettings> = _settings.asStateFlow()

    fun init(context: Context) {
        prefs = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
        _settings.value = AppSettings(
            themeMode = prefs.getInt(KEY_THEME, 0),
            hapticsEnabled = prefs.getBoolean(KEY_HAPTICS, true),
            autoRefresh = prefs.getBoolean(KEY_AUTO, true),
            refreshIntervalSec = prefs.getInt(KEY_INTERVAL, 2).takeIf { it in refreshIntervals } ?: 2,
            keepScreenOn = prefs.getBoolean(KEY_KEEP_SCREEN_ON, false),
            temperatureUnit = prefs.getInt(KEY_TEMP_UNIT, 0)
        )
    }

    fun setThemeMode(mode: Int) {
        _settings.value = _settings.value.copy(themeMode = mode)
        prefs.edit().putInt(KEY_THEME, mode).apply()
    }

    fun setHapticsEnabled(enabled: Boolean) {
        _settings.value = _settings.value.copy(hapticsEnabled = enabled)
        prefs.edit().putBoolean(KEY_HAPTICS, enabled).apply()
    }

    fun setAutoRefresh(enabled: Boolean) {
        _settings.value = _settings.value.copy(autoRefresh = enabled)
        prefs.edit().putBoolean(KEY_AUTO, enabled).apply()
    }

    fun setRefreshInterval(index: Int) {
        val seconds = refreshIntervals[index.coerceIn(0, refreshIntervals.lastIndex)]
        _settings.value = _settings.value.copy(refreshIntervalSec = seconds)
        prefs.edit().putInt(KEY_INTERVAL, seconds).apply()
    }

    fun setKeepScreenOn(enabled: Boolean) {
        _settings.value = _settings.value.copy(keepScreenOn = enabled)
        prefs.edit().putBoolean(KEY_KEEP_SCREEN_ON, enabled).apply()
    }

    fun setTemperatureUnit(index: Int) {
        _settings.value = _settings.value.copy(temperatureUnit = index)
        prefs.edit().putInt(KEY_TEMP_UNIT, index).apply()
    }
}
