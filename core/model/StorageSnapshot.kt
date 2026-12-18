package com.health.device.core.model

data class StorageSnapshot(
    val totalBytes: Long = 0L,
    val freeBytes: Long = 0L
) {
    val usedBytes: Long get() = (totalBytes - freeBytes).coerceAtLeast(0L)
    val usedFraction: Float
        get() = if (totalBytes > 0L) usedBytes.toFloat() / totalBytes.toFloat() else 0f
    val freeFraction: Float
        get() = if (totalBytes > 0L) freeBytes.toFloat() / totalBytes.toFloat() else 0f
}
