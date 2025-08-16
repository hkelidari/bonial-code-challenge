package com.hosseink.bonial.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.CompositionLocalProvider
import com.hosseink.bonial.core.ui.LocalWindowSize
import com.hosseink.bonial.core.ui.WindowSize
import com.hosseink.bonial.core.ui.theme.BonialTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            BonialTheme {

                val windowSizeClass = calculateWindowSizeClass(this)
                val windowSize = WindowSize(
                    width = windowSizeClass.widthSizeClass,
                    height = windowSizeClass.heightSizeClass
                )

                CompositionLocalProvider(LocalWindowSize provides windowSize) {
                    BonialApp()
                }
            }
        }
    }
}