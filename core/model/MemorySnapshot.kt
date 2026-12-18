package com.health.device.core.model

data class MemorySnapshot(
    val totalBytes: Long = 0L,
    val availableBytes: Long = 0L,
    val thresholdBytes: Long = 0L,
    val lowMemory: Boolean = false
) {
    val usedBytes: Long get() = (totalBytes - availableBytes).coerceAtLeast(0L)
    val usedFraction: Float
        get() = if (totalBytes > 0L) usedBytes.toFloat() / totalBytes.toFloat() else 0f
}
