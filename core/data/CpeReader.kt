package com.health.device.core.data

import android.os.Build
import com.health.device.core.model.CpuSnapshot
import java.io.File
import kotlinx.coroutines.delay

object CpuReader {

    suspend fun read(): CpuSnapshot {
        val cores = Runtime.getRuntime().availableProcessors()
        val max = (0 until cores).mapNotNull { readFrequency(it, "scaling_max_freq") }
        val current = (0 until cores).mapNotNull { readFrequency(it, "scaling_cur_freq") }
        return CpuSnapshot(
            coreCount = cores,
            abis = Build.SUPPORTED_ABIS.toList(),
            maxFrequenciesKHz = max,
            currentFrequenciesKHz = current,
            usagePercent = sampleUsage()
        )
    }

    private fun readFrequency(core: Int, name: String): Long? = runCatching {
        File("/sys/devices/system/cpu/cpu$core/cpufreq/$name").readText().trim().toLong()
    }.getOrNull()

    private suspend fun sampleUsage(): Float? {
        val first = readStat() ?: return null
        delay(250L)
        val second = readStat() ?: return null
        if (first.size != second.size || first.size < 5) return null
        val total = second.sum() - first.sum()
        val idle = (second[3] + second[4]) - (first[3] + first[4])
        if (total <= 0L) return null
        return ((total - idle) * 100f / total).coerceIn(0f, 100f)
    }

    private fun readStat(): LongArray? = runCatching {
        File("/proc/stat").useLines { lines ->
            lines.first().trim().split(Regex("\\s+")).drop(1).take(8).map(String::toLong).toLongArray()
        }
    }.getOrNull()
}
