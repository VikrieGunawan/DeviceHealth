package com.health.device.core.data

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.wifi.WifiManager
import com.health.device.core.model.NetworkSnapshot

object NetworkReader {

    @Suppress("DEPRECATION")
    fun read(context: Context): NetworkSnapshot {
        val connectivity = context.getSystemService(ConnectivityManager::class.java)
            ?: return NetworkSnapshot()
        val capabilities = connectivity.activeNetwork?.let { connectivity.getNetworkCapabilities(it) }
            ?: return NetworkSnapshot()
        val transport = when {
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> "Wi-Fi"
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> "Cellular"
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> "Ethernet"
            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_VPN) -> "VPN"
            else -> "Other"
        }
        val metered = !capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_METERED)
        val validated = capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
        var linkSpeed: Int? = null
        var frequency: Int? = null
        var signal: Int? = null
        if (transport == "Wi-Fi") {
            val wifi = context.applicationContext.getSystemService(Context.WIFI_SERVICE) as? WifiManager
            val info = wifi?.connectionInfo
            if (info != null) {
                linkSpeed = info.linkSpeed.takeIf { it > 0 }
                frequency = info.frequency.takeIf { it > 0 }
                signal = info.rssi.takeIf { it in -100..-1 }?.let { ((it + 100) * 100 / 70).coerceIn(0, 100) }
            }
        }
        return NetworkSnapshot(
            transport = transport,
            metered = metered,
            validated = validated,
            linkSpeedMbps = linkSpeed,
            frequencyMhz = frequency,
            signalPercent = signal
        )
    }
}
