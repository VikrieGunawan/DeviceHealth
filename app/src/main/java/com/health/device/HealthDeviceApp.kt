package com.health.device

import android.app.Application
import com.health.device.core.data.DeviceMonitor
import com.health.device.core.data.SettingsRepository

class HealthDeviceApp : Application() {

    override fun onCreate() {
        super.onCreate()
        SettingsRepository.init(this)
        DeviceMonitor.init(this)
    }
}
