package com.health.device.core.data

import android.os.Environment
import android.os.StatFs
import com.health.device.core.model.StorageSnapshot

object StorageReader {

    fun read(): StorageSnapshot = runCatching {
        val stat = StatFs(Environment.getDataDirectory().absolutePath)
        StorageSnapshot(
            totalBytes = stat.totalBytes,
            freeBytes = stat.availableBytes
        )
    }.getOrDefault(StorageSnapshot())
}
