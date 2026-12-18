package com.health.device.core.model

data class NetworkSnapshot(
    val transport: String = "Offline",
    val metered: Boolean = false,
    val validated: Boolean = false,
    val linkSpeedMbps: Int? = null,
    val frequencyMhz: Int? = null,
    val signalPercent: Int? = null
)
