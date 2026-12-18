package com.health.device.core.model

data class DeviceSnapshot(
    val battery: BatterySnapshot = BatterySnapshot(),
    val memory: MemorySnapshot = MemorySnapshot(),
    val storage: StorageSnapshot = StorageSnapshot(),
    val cpu: CpuSnapshot = CpuSnapshot(),
    val network: NetworkSnapshot = NetworkSnapshot(),
    val thermal: ThermalSnapshot = ThermalSnapshot(),
    val device: DeviceInfo = DeviceInfo(),
    val health: HealthReport = HealthReport(),
    val timestamp: Long = 0L
)
