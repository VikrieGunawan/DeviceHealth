package com.health.device.ui.components

import androidx.compose.ui.graphics.Color

object AppColors {

    val Excellent = Color(0xFF34C759)
    val Good = Color(0xFF30B0C7)
    val Fair = Color(0xFFFF9F0A)
    val Poor = Color(0xFFFF453A)

    fun score(value: Int): Color = when {
        value >= 85 -> Excellent
        value >= 70 -> Good
        value >= 50 -> Fair
        else -> Poor
    }

    fun level(percent: Int): Color = when {
        percent >= 60 -> Excellent
        percent >= 25 -> Fair
        else -> Poor
    }

    fun usage(fraction: Float): Color = when {
        fraction < 0.6f -> Excellent
        fraction < 0.85f -> Fair
        else -> Poor
    }

    fun thermal(status: Int): Color = when (status) {
        0 -> Excellent
        1 -> Good
        2 -> Fair
        else -> Poor
    }
}
