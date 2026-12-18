package com.health.device.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.health.device.ui.screens.battery.BatteryScreen
import com.health.device.ui.screens.cpu.CpuScreen
import com.health.device.ui.screens.device.DeviceScreen
import com.health.device.ui.screens.display.DisplayScreen
import com.health.device.ui.screens.memory.MemoryScreen
import com.health.device.ui.screens.monitor.MonitorScreen
import com.health.device.ui.screens.network.NetworkScreen
import com.health.device.ui.screens.overview.OverviewScreen
import com.health.device.ui.screens.settings.SettingsScreen
import com.health.device.ui.screens.storage.StorageScreen
import com.health.device.ui.screens.thermal.ThermalScreen

@Composable
fun AppRoot() {
    val navigator = remember { AppNavigator() }
    BackHandler(enabled = navigator.canGoBack) { navigator.goBack() }
    AnimatedContent(
        targetState = navigator.current,
        modifier = Modifier.fillMaxSize(),
        transitionSpec = {
            when {
                initialState.topLevel && targetState.topLevel ->
                    fadeIn(tween(240)) togetherWith fadeOut(tween(160))
                navigator.forward ->
                    (slideInHorizontally(tween(320, easing = FastOutSlowInEasing)) { it / 5 } + fadeIn(tween(320))) togetherWith
                        (slideOutHorizontally(tween(320, easing = FastOutSlowInEasing)) { -it / 8 } + fadeOut(tween(240)))
                else ->
                    (slideInHorizontally(tween(320, easing = FastOutSlowInEasing)) { -it / 8 } + fadeIn(tween(320))) togetherWith
                        (slideOutHorizontally(tween(320, easing = FastOutSlowInEasing)) { it / 5 } + fadeOut(tween(240)))
            }
        },
        label = "root"
    ) { route ->
        when (route) {
            Route.Overview -> OverviewScreen(onOpen = navigator::push, onTab = navigator::switchTab)
            Route.Monitor -> MonitorScreen(onOpen = navigator::push, onTab = navigator::switchTab)
            Route.Settings -> SettingsScreen(onTab = navigator::switchTab)
            Route.Battery -> BatteryScreen(onBack = navigator::goBack)
            Route.Memory -> MemoryScreen(onBack = navigator::goBack)
            Route.Storage -> StorageScreen(onBack = navigator::goBack)
            Route.Cpu -> CpuScreen(onBack = navigator::goBack)
            Route.Network -> NetworkScreen(onBack = navigator::goBack)
            Route.Thermal -> ThermalScreen(onBack = navigator::goBack)
            Route.Display -> DisplayScreen(onBack = navigator::goBack)
            Route.Device -> DeviceScreen(onBack = navigator::goBack)
        }
    }
}
