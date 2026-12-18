package com.health.device.core.model

data class DeviceInfo(
    val brand: String = "",
    val manufacturer: String = "",
    val model: String = "",
    val device: String = "",
    val product: String = "",
    val board: String = "",
    val hardware: String = "",
    val bootloader: String = "",
    val androidRelease: String = "",
    val sdkInt: Int = 0,
    val securityPatch: String = "",
    val buildDisplay: String = "",
    val buildType: String = "",
    val uptimeMillis: Long = 0L
)
