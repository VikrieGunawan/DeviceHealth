package com.health.device.core.model

enum class HealthStatus(val label: String) {
    Excellent("Excellent"),
    Good("Good"),
    Fair("Fair"),
    Poor("Poor")
}

data class HealthReport(
    val overall: Int = 0,
    val battery: Int = 0,
    val memory: Int = 0,
    val storage: Int = 0,
    val thermal: Int = 0,
    val cpu: Int = 0,
    val status: HealthStatus = HealthStatus.Poor
)
