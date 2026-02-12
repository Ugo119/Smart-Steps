package com.ugo.core.presentation.designsystem.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import com.ugo.core.presentation.designsystem.extended

@Composable
fun RadarScanner(
    modifier: Modifier = Modifier,
    scannerColor: Color = MaterialTheme.colorScheme.extended.buttonPrimary, // Using #F1FF95 from your palette
    backgroundColor: Color = MaterialTheme.colorScheme.extended.backgroundSecondary // Using #0A131D
) {
    val infiniteTransition = rememberInfiniteTransition(label = "RadarTransition")

    // Animate the rotation angle from 0 to 360 degrees continuously
    // This drives the rotation of the radar sweep
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing), // 3 seconds for a full rotation
            repeatMode = RepeatMode.Restart
        ),
        label = "RadarRotation"
    )

    Canvas(modifier = modifier.aspectRatio(1f)) {
        val center = Offset(size.width / 2, size.height / 2)
        // Calculate radius based on the smallest dimension to ensure it fits in the canvas
        val radius = size.minDimension / 2

        // 1. Draw Background Circles (Static)
        // We draw 3 concentric circles to create the radar grid
        for (i in 1..3) {
            val isOuter = i == 3
            // Make the outermost circle thicker (3.dp) compared to inner circles (1.dp)
            val strokeWidth = if (isOuter) 3.dp.toPx() else 1.dp.toPx()
            
            drawCircle(
                color = if(isOuter) scannerColor else scannerColor.copy(alpha = 0.15f),
                // Radius increases by 33% for each circle, ending at 100% (full radius)
                radius = radius * (i / 3f),
                center = center,
                style = Stroke(width = strokeWidth)
            )
        }

        // 2. Draw the Rotating Sweep
        // We rotate the canvas context to animate the sweep
        rotate(degrees = rotation, pivot = center) {
            // Draw the sweep as an arc with a gradient
            drawArc(
                brush = Brush.sweepGradient(
                    // The gradient defines the "trail" of the radar.
                    // 0.5f corresponds to 180 degrees (transparent tail)
                    // 0.75f corresponds to 270 degrees (opaque leading edge)
                    // This matches the arc sector defined below (-180 to -90 degrees)
                    0.5f to Color.Transparent,
                    0.75f to scannerColor.copy(alpha = 0.5f),
                    center = center
                ),
                // Start angle at -180 degrees (9 o'clock)
                startAngle = -180f,
                // Sweep 90 degrees clockwise to -90 degrees (12 o'clock)
                // This places the leading edge at 12 o'clock relative to the rotation
                sweepAngle = 90f,
                useCenter = true, // Connects the arc ends to the center to form a wedge
                style = Fill,
            )
        }

        // 3. Draw Center Point
        // A small static dot in the center of the radar
        drawCircle(
            color = scannerColor,
            radius = 5.dp.toPx(),
            center = center
        )
    }
}