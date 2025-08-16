package com.hosseink.bonial.app

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.hosseink.bonial.feature.brochure.ui.BrochureRoute
import com.hosseink.bonial.feature.brochure.ui.brochureScreen

@Composable
fun BonialNavHost(
    modifier: Modifier = Modifier
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = BrochureRoute,
        modifier = modifier
    ) {
        brochureScreen()
    }
}