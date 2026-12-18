package com.health.device.core.data

import android.app.ActivityManager
import android.content.Context
import com.health.device.core.model.MemorySnapshot

object MemoryReader {

    fun read(context: Context): MemorySnapshot {
        val manager = context.getSystemService(ActivityManager::class.java)
            ?: return MemorySnapshot()
        val info = ActivityManager.MemoryInfo()
        manager.getMemoryInfo(info)
        return MemorySnapshot(
            totalBytes = info.totalMem,
            availableBytes = info.availMem,
            thresholdBytes = info.threshold,
            lowMemory = info.lowMemory
        )
    }
}
