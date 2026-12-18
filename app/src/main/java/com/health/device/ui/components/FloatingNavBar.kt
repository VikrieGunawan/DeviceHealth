package com.health.device.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.health.device.ui.navigation.Route
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.theme.MiuixTheme

private data class NavDestination(val route: Route, val icon: ImageVector, val label: String)

private val destinations = listOf(
    NavDestination(Route.Overview, AppIcons.Home, "Overview"),
    NavDestination(Route.Monitor, AppIcons.Pulse, "Monitor"),
    NavDestination(Route.Settings, AppIcons.Settings, "Settings")
)

@Composable
fun FloatingNavBar(selected: Route, onSelect: (Route) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(start = 24.dp, end = 24.dp, bottom = 10.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
            destinations.forEach { destination ->
                val active = destination.route == selected
                val tint by animateColorAsState(
                    targetValue = if (active) MiuixTheme.colorScheme.primary
                    else MiuixTheme.colorScheme.onSurface.copy(alpha = 0.55f),
                    animationSpec = tween(300),
                    label = "navTint"
                )
                val indicatorWidth by animateDpAsState(
                    targetValue = if (active) 16.dp else 0.dp,
                    animationSpec = spring(dampingRatio = 0.8f, stiffness = 500f),
                    label = "navIndicator"
                )
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .pressable({ onSelect(destination.route) })
                        .padding(vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = destination.icon,
                        contentDescription = destination.label,
                        tint = tint,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = destination.label,
                        fontSize = 11.sp,
                        fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal,
                        color = tint
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Box(
                        modifier = Modifier
                            .height(3.dp)
                            .width(indicatorWidth)
                            .clip(RoundedCornerShape(50))
                            .background(MiuixTheme.colorScheme.primary)
                    )
                }
            }
        }
    }
}
