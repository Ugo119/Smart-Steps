package com.ugo.smartsteps

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.ugo.profile.presentation.ProfileScreenRoot

@Composable
fun NavigationRoot(
    navController: NavHostController,
) {
    NavHost(
        navController = navController,
        startDestination = "profile"
    ) {
        profileGraph(navController)
        stepsGraph(navController)
    }
}

private fun NavGraphBuilder.profileGraph(navController: NavHostController) {
    navigation(
        startDestination = "profile_home",
        route = "profile"
    ) {
        composable(route = "profile_home") {
            ProfileScreenRoot(
                onSkipClick = {},
                onNextClick = {}
            )
        }
    }
}

private fun NavGraphBuilder.stepsGraph(navController: NavHostController) {
    navigation(
        startDestination = "intro",
        route = "steps"
    ) {
        composable(route = "intro") {
            Text(
                text = "Start your journey"
            )
        }
    }
}