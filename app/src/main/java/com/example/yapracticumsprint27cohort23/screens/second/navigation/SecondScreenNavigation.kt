package com.example.yapracticumsprint27cohort23.screens.second.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.yapracticumsprint27cohort23.base.BaseThird
import com.example.yapracticumsprint27cohort23.base.ThirdScreen
import com.example.yapracticumsprint27cohort23.screens.second.SecondScreen

fun NavGraphBuilder.secondScreenNavigation(navController: NavHostController) {
    composable(
        route = "second",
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
        SecondScreen(
            onNextScreen = {
                navController.navigate(
                    BaseThird(
                        superArgument = "Hey, I'm a super argument!"
                    )
                )
            }
        )
    }
}