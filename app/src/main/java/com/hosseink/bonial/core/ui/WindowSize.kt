package com.hosseink.bonial.core.ui

import androidx.compose.material3.windowsizeclass.WindowHeightSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.staticCompositionLocalOf

data class WindowSize(
    val width: WindowWidthSizeClass,
    val height: WindowHeightSizeClass
)

val LocalWindowSize = staticCompositionLocalOf {
    WindowSize(WindowWidthSizeClass.Compact, WindowHeightSizeClass.Compact)
}