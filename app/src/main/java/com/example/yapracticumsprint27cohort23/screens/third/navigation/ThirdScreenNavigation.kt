package com.example.yapracticumsprint27cohort23.screens.third.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.yapracticumsprint27cohort23.base.ThirdScreen
import com.example.yapracticumsprint27cohort23.base.ThirdScreen2
import com.example.yapracticumsprint27cohort23.screens.third.ThirdScreen1
import com.example.yapracticumsprint27cohort23.screens.third.ThirdScreen2

fun NavGraphBuilder.thirdScreenNavigation(navController: NavHostController) {
    composable<ThirdScreen>(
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
        ThirdScreen1(
            onNextScreen = {
                navController.navigate(ThirdScreen2)
            }
        )
    }


    composable<ThirdScreen2>(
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

        ThirdScreen2()
    }
}