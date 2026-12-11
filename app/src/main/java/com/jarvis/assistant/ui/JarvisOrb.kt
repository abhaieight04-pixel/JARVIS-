package com.jarvis.assistant.ui

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate

@Composable
fun JarvisOrb(active: Boolean, modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "orb")
    val rotation by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(9000, easing = LinearEasing)),
        label = "rotation"
    )
    val rotationReverse by transition.animateFloat(
        initialValue = 360f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(tween(6000, easing = LinearEasing)),
        label = "rotationReverse"
    )
    val pulse by transition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            tween(if (active) 700 else 2000, easing = FastOutSlowInEasing),
            RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Canvas(modifier = modifier.aspectRatio(1f)) {
        val c = center
        val r = size.minDimension / 2f

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(JarvisColors.Cyan.copy(alpha = 0.35f), Color.Transparent),
                center = c,
                radius = r
            ),
            radius = r * pulse,
            center = c
        )

        val outer = r * 0.92f
        rotate(rotation, pivot = c) {
            drawArc(
                color = JarvisColors.Cyan,
                startAngle = 0f,
                sweepAngle = 100f,
                useCenter = false,
                topLeft = Offset(c.x - outer, c.y - outer),
                size = Size(outer * 2, outer * 2),
                style = Stroke(width = 6f, cap = StrokeCap.Round)
            )
            drawArc(
                color = JarvisColors.Cyan,
                startAngle = 180f,
                sweepAngle = 100f,
                useCenter = false,
                topLeft = Offset(c.x - outer, c.y - outer),
                size = Size(outer * 2, outer * 2),
                style = Stroke(width = 6f, cap = StrokeCap.Round)
            )
        }

        val mid = r * 0.72f
        rotate(rotationReverse, pivot = c) {
            drawArc(
                color = JarvisColors.Blue,
                startAngle = 40f,
                sweepAngle = 220f,
                useCenter = false,
                topLeft = Offset(c.x - mid, c.y - mid),
                size = Size(mid * 2, mid * 2),
                style = Stroke(width = 4f, cap = StrokeCap.Round)
            )
        }

        drawCircle(
            color = JarvisColors.Cyan.copy(alpha = 0.5f),
            radius = r * 0.5f,
            center = c,
            style = Stroke(width = 2f)
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(JarvisColors.Cyan, JarvisColors.Blue),
                center = c,
                radius = r * 0.3f * pulse
            ),
            radius = r * 0.3f * pulse,
            center = c
        )
    }
}
