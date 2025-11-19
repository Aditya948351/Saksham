package com.example.saksham

import androidx.compose.animation.core.Transition
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp

@Composable
fun MultiActionFAB(onHomeClick: () -> Unit, onSettingsClick: () -> Unit) {
    var isExpanded by remember { mutableStateOf(false) }
    val transition = updateTransition(targetState = isExpanded, label = "FAB Transition")

    val rotation by transition.animateFloat(label = "Rotation") {
        if (it) 45f else 0f
    }

    Box(contentAlignment = Alignment.Center) {
        SubAction(transition, icon = Icons.Default.Home, angle = 320f, onClick = onHomeClick)
        SubAction(transition, icon = Icons.Default.Cake, angle = 270f, onClick = onSettingsClick)
        SubAction(transition, icon = Icons.Default.Settings, angle = 220f, onClick = onSettingsClick)

        Canvas(
            modifier = Modifier
                .size(64.dp)
                .clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) {
                    isExpanded = !isExpanded
                }
        ) {
            drawCircle(color = Color(0xFFFF9933), radius = 64.dp.toPx() / 2)
        }

        Icon(
            Icons.Default.Add, contentDescription = "FAB", tint = Color.White, modifier = Modifier.rotate(rotation)
        )
    }
}

@Composable
private fun SubAction(
    transition: Transition<Boolean>,
    icon: ImageVector,
    angle: Float,
    onClick: () -> Unit
) {
    val alpha by transition.animateFloat(label = "Alpha") {
        if (it) 1f else 0f
    }
    val scale by transition.animateFloat(label = "Scale") {
        if (it) 1f else 0f
    }

    val density = LocalDensity.current
    val offset = remember(angle, density) {
        val rad = Math.toRadians(angle.toDouble())
        val offsetPx = with(density) { 80.dp.toPx() }
        Offset((offsetPx * kotlin.math.cos(rad)).toFloat(), (offsetPx * kotlin.math.sin(rad)).toFloat())
    }

    Canvas(
        modifier = Modifier
            .size(48.dp)
            .alpha(alpha)
            .clickable { onClick() }
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                translationX = offset.x
                translationY = offset.y
            }
    ) {
        drawCircle(color = Color(0xFF138808), radius = 48.dp.toPx() / 2)
    }
    Icon(
        icon, contentDescription = null, tint = Color.White, modifier = Modifier
            .alpha(alpha)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                translationX = offset.x
                translationY = offset.y
            }
    )
}
