package com.health.device.core.model

data class BatterySnapshot(
    val levelPercent: Int = 0,
    val status: String = "Unknown",
    val health: String = "Unknown",
    val charging: String = "Unplugged",
    val temperatureC: Float = 0f,
    val voltageMv: Int = 0,
    val technology: String = "Unknown",
    val currentUa: Int? = null,
    val chargeCounterUah: Int? = null
)
