package com.health.device.core.model

data class CpuSnapshot(
    val coreCount: Int = 0,
    val abis: List<String> = emptyList(),
    val maxFrequenciesKHz: List<Long> = emptyList(),
    val currentFrequenciesKHz: List<Long> = emptyList(),
    val usagePercent: Float? = null
)
