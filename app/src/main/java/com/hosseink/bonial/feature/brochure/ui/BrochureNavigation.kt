package com.hosseink.bonial.feature.brochure.ui

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data object BrochureRoute

fun NavGraphBuilder.brochureScreen() {

    composable<BrochureRoute> {
        BrochureScreen()
    }
}