package com.health.device.core.data

import android.content.Context
import com.health.device.core.domain.HealthScoreEngine
import com.health.device.core.model.DeviceSnapshot
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

object DeviceMonitor {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val _state = MutableStateFlow(DeviceSnapshot())
    val state: StateFlow<DeviceSnapshot> = _state.asStateFlow()
    private var appContext: Context? = null
    private var started = false

    fun init(context: Context) {
        appContext = context.applicationContext
        if (started) return
        started = true
        scope.launch {
            while (isActive) {
                val settings = SettingsRepository.settings.value
                if (settings.autoRefresh) {
                    runCatching { sample() }
                }
                delay(settings.refreshIntervalSec * 1000L)
            }
        }
    }

    fun refresh() {
        scope.launch { runCatching { sample() } }
    }

    private suspend fun sample() {
        val context = appContext ?: return
        val battery = BatteryReader.read(context)
        val memory = MemoryReader.read(context)
        val storage = StorageReader.read()
        val cpu = CpuReader.read()
        val network = NetworkReader.read(context)
        val thermal = ThermalReader.read(context)
        val device = DeviceReader.read()
        val health = HealthScoreEngine.evaluate(battery, memory, storage, cpu, thermal)
        _state.value = DeviceSnapshot(
            battery = battery,
            memory = memory,
            storage = storage,
            cpu = cpu,
            network = network,
            thermal = thermal,
            device = device,
            health = health,
            timestamp = System.currentTimeMillis()
        )
    }
}
