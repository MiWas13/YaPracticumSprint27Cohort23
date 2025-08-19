package com.example.yapracticumsprint27cohort23.screens.third.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.example.yapracticumsprint27cohort23.base.BaseThird
import com.example.yapracticumsprint27cohort23.base.ThirdScreen
import com.example.yapracticumsprint27cohort23.base.ThirdScreen2
import com.example.yapracticumsprint27cohort23.base.sharedViewModel
import com.example.yapracticumsprint27cohort23.screens.third.ThirdScreen1
import com.example.yapracticumsprint27cohort23.screens.third.ThirdScreen2
import com.example.yapracticumsprint27cohort23.screens.third.ThirdScreenViewModel

fun NavGraphBuilder.thirdScreenNavigation(navController: NavHostController) {

    navigation<BaseThird>(
        startDestination = ThirdScreen::class
    ) {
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
            val viewModel = it.sharedViewModel<ThirdScreenViewModel>(navController)

            ThirdScreen1(
                viewModel = viewModel,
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
            val viewModel = it.sharedViewModel<ThirdScreenViewModel>(navController)

            ThirdScreen2(
                viewModel = viewModel
            )
        }
    }
}