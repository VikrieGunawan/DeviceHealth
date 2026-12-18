package com.health.device.core.data

import android.os.Build
import android.os.SystemClock
import com.health.device.core.model.DeviceInfo

object DeviceReader {

    fun read(): DeviceInfo = DeviceInfo(
        brand = Build.BRAND.orEmpty(),
        manufacturer = Build.MANUFACTURER.orEmpty(),
        model = Build.MODEL.orEmpty(),
        device = Build.DEVICE.orEmpty(),
        product = Build.PRODUCT.orEmpty(),
        board = Build.BOARD.orEmpty(),
        hardware = Build.HARDWARE.orEmpty(),
        bootloader = Build.BOOTLOADER.orEmpty(),
        androidRelease = Build.VERSION.RELEASE.orEmpty(),
        sdkInt = Build.VERSION.SDK_INT,
        securityPatch = Build.VERSION.SECURITY_PATCH.orEmpty(),
        buildDisplay = Build.DISPLAY.orEmpty(),
        buildType = Build.TYPE.orEmpty(),
        uptimeMillis = SystemClock.elapsedRealtime()
    )
}
