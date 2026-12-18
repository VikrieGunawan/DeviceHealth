package com.health.device.core.data

import android.content.Context
import android.os.PowerManager
import com.health.device.core.model.ThermalSnapshot

object ThermalReader {

    fun read(context: Context): ThermalSnapshot {
        val manager = context.getSystemService(PowerManager::class.java)
        val status = manager?.currentThermalStatus ?: PowerManager.THERMAL_STATUS_NONE
        val label = when (status) {
            PowerManager.THERMAL_STATUS_NONE -> "None"
            PowerManager.THERMAL_STATUS_LIGHT -> "Light"
            PowerManager.THERMAL_STATUS_MODERATE -> "Moderate"
            PowerManager.THERMAL_STATUS_SEVERE -> "Severe"
            PowerManager.THERMAL_STATUS_CRITICAL -> "Critical"
            PowerManager.THERMAL_STATUS_EMERGENCY -> "Emergency"
            PowerManager.THERMAL_STATUS_SHUTDOWN -> "Shutdown"
            else -> "Unknown"
        }
        return ThermalSnapshot(status = status, label = label)
    }
}
