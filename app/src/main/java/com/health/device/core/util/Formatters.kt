package com.health.device.core.util

import com.health.device.core.data.SettingsRepository
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt

object Formatters {

    fun bytes(value: Long): String {
        if (value <= 0L) return "0 B"
        val units = arrayOf("B", "KB", "MB", "GB", "TB")
        var size = value.toDouble()
        var index = 0
        while (size >= 1024.0 && index < units.lastIndex) {
            size /= 1024.0
            index++
        }
        return if (index == 0) {
            String.format(Locale.US, "%.0f %s", size, units[index])
        } else {
            String.format(Locale.US, "%.1f %s", size, units[index])
        }
    }

    fun percent(fraction: Float): String = "${(fraction * 100f).roundToInt()}%"

    fun temperature(celsius: Float): String =
        if (SettingsRepository.settings.value.temperatureUnit == 1) {
            String.format(Locale.US, "%.1f°F", celsius * 9f / 5f + 32f)
        } else {
            String.format(Locale.US, "%.1f°C", celsius)
        }

    fun voltage(millivolts: Int): String = String.format(Locale.US, "%.2f V", millivolts / 1000f)

    fun current(microamps: Int): String = String.format(Locale.US, "%d mA", microamps / 1000)

    fun charge(microampHours: Int): String = String.format(Locale.US, "%d mAh", microampHours / 1000)

    fun frequency(kilohertz: Long): String = if (kilohertz >= 1_000_000L) {
        String.format(Locale.US, "%.2f GHz", kilohertz / 1_000_000f)
    } else {
        String.format(Locale.US, "%.0f MHz", kilohertz / 1000f)
    }

    fun duration(millis: Long): String {
        val totalMinutes = millis / 60_000L
        val days = totalMinutes / 1440
        val hours = (totalMinutes % 1440) / 60
        val minutes = totalMinutes % 60
        return when {
            days > 0 -> "${days}d ${hours}h ${minutes}m"
            hours > 0 -> "${hours}h ${minutes}m"
            else -> "${minutes}m"
        }
    }

    fun clock(timestamp: Long): String = if (timestamp <= 0L) {
        "Pending"
    } else {
        SimpleDateFormat("HH:mm:ss", Locale.US).format(Date(timestamp))
    }
}
