package com.health.device.ui.navigation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class AppNavigator {

    var current by mutableStateOf<Route>(Route.Overview)
        private set

    var forward by mutableStateOf(true)
        private set

    private val backStack = mutableListOf<Route>()

    val canGoBack: Boolean get() = backStack.isNotEmpty()

    fun push(route: Route) {
        backStack.add(current)
        forward = true
        current = route
    }

    fun switchTab(route: Route) {
        if (current == route) return
        backStack.clear()
        forward = true
        current = route
    }

    fun goBack() {
        if (backStack.isEmpty()) return
        forward = false
        current = backStack.removeAt(backStack.lastIndex)
    }
}
