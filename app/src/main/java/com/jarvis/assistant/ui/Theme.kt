package com.jarvis.assistant.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object JarvisColors {
    val Black = Color(0xFF000000)
    val Panel = Color(0xFF0A1118)
    val Cyan = Color(0xFF00E5FF)
    val Blue = Color(0xFF2979FF)
    val Dim = Color(0xFF6B8794)
    val Text = Color(0xFFE6F7FF)
}

@Composable
fun JarvisTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = JarvisColors.Cyan,
            secondary = JarvisColors.Blue,
            background = JarvisColors.Black,
            surface = JarvisColors.Panel,
            onPrimary = JarvisColors.Black,
            onBackground = JarvisColors.Text,
            onSurface = JarvisColors.Text
        ),
        content = content
    )
}
