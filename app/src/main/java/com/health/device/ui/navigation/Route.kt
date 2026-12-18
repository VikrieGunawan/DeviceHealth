package com.health.device.ui.navigation

sealed interface Route {
    val topLevel: Boolean get() = false

    data object Overview : Route {
        override val topLevel: Boolean get() = true
    }

    data object Monitor : Route {
        override val topLevel: Boolean get() = true
    }

    data object Settings : Route {
        override val topLevel: Boolean get() = true
    }

    data object Battery : Route
    data object Memory : Route
    data object Storage : Route
    data object Cpu : Route
    data object Network : Route
    data object Thermal : Route
    data object Display : Route
    data object Device : Route
}
