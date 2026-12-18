package com.health.device.core.domain

import com.health.device.core.model.BatterySnapshot
import com.health.device.core.model.CpuSnapshot
import com.health.device.core.model.HealthReport
import com.health.device.core.model.HealthStatus
import com.health.device.core.model.MemorySnapshot
import com.health.device.core.model.StorageSnapshot
import com.health.device.core.model.ThermalSnapshot
import kotlin.math.roundToInt

object HealthScoreEngine {

    fun evaluate(
        battery: BatterySnapshot,
        memory: MemorySnapshot,
        storage: StorageSnapshot,
        cpu: CpuSnapshot,
        thermal: ThermalSnapshot
    ): HealthReport {
        val healthFactor = if (battery.health == "Good") 1f else 0.6f
        val temperaturePenalty = ((battery.temperatureC - 38f).coerceAtLeast(0f)) * 3f
        val batteryScore = ((40f + battery.levelPercent * 0.6f) * healthFactor - temperaturePenalty)
            .coerceIn(0f, 100f).roundToInt()
        val memoryScore = (memory.let { 1f - it.usedFraction } * 160f).coerceIn(0f, 100f).roundToInt()
        val storageScore = (storage.freeFraction * 250f).coerceIn(0f, 100f).roundToInt()
        val thermalScore = (100 - thermal.status * 18).coerceIn(0, 100)
        val cpuScore = cpu.usagePercent?.let { (100f - it).coerceIn(
