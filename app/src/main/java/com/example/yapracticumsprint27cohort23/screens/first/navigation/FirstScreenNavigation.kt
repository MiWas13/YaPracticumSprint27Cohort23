package com.example.yapracticumsprint27cohort23.screens.first.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.yapracticumsprint27cohort23.screens.first.FirstScreen

fun NavGraphBuilder.firstScreenNavigation(navController: NavHostController) {
    composable(
        route = "first",
        enterTransition = {
            return@composable slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Start, tween(350)
            )
        },
        exitTransition = {
            return@composable slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.Start, tween(350)
            )
        },
        popEnterTransition = {
            return@composable slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.End, tween(350)
            )
        },
        popExitTransition = {
            return@composable slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.End, tween(350)
            )
        }
    ) {
        FirstScreen(
            onNextScreen = {
                navController.navigate("second")
            }
        )
    }
}