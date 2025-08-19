package com.example.yapracticumsprint27cohort23

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.yapracticumsprint27cohort23.base.ButtonComponent
import com.example.yapracticumsprint27cohort23.screens.first.FirstScreen
import com.example.yapracticumsprint27cohort23.screens.first.navigation.firstScreenNavigation
import com.example.yapracticumsprint27cohort23.screens.second.SecondScreen
import com.example.yapracticumsprint27cohort23.screens.second.navigation.secondScreenNavigation
import com.example.yapracticumsprint27cohort23.screens.third.navigation.thirdScreenNavigation
import com.example.yapracticumsprint27cohort23.ui.theme.LocalCustomColors
import com.example.yapracticumsprint27cohort23.ui.theme.YaPracticumSprint27Cohort23Theme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            YaPracticumSprint27Cohort23Theme {
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CustomNavHost(
                        navController = navController,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    @Composable
    fun CustomNavHost(
        navController: NavHostController,
        modifier: Modifier = Modifier
    ) {
        NavHost(
            navController = navController,
            startDestination = "first",
            modifier = modifier
        ) {
            firstScreenNavigation(navController)
            secondScreenNavigation(navController)
            thirdScreenNavigation(navController)
        }
    }
}
