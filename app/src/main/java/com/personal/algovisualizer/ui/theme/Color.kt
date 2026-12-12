package com.personal.algovisualizer.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Dark Theme Colors
val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

// Light Theme Colors
val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

// Visualization Colors
data class VisualizationColors(
    val defaultElement: Color = Color(0xFF64B5F6),
    val comparingElement: Color = Color(0xFFFFB74D),
    val activeElement: Color = Color(0xFFE57373),
    val sortedElement: Color = Color(0xFF81C784),
    val pivotElement: Color = Color(0xFFBA68C8),
    val pathVisited: Color = Color(0xFF4DD0E1),
    val pathShortest: Color = Color(0xFFAED581),
    val wallObstacle: Color = Color(0xFF424242)
)

val LocalVisualizationColors = staticCompositionLocalOf { VisualizationColors() }
