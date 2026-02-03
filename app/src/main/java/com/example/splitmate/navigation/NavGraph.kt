package com.example.splitmate.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.splitmate.ui.screens.HomeScreen
import com.example.splitmate.ui.screens.InputScreen
import com.example.splitmate.ui.screens.ResultScreen
import com.example.splitmate.viewmodel.SplitViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Input : Screen("input")
    object Result : Screen("result/{calcId}") {
        fun createRoute(calcId: String) = "result/$calcId"
    }
}

@Composable
fun NavGraph(
    navController: NavHostController = rememberNavController(),
    viewModel: SplitViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onStartClick = {
                    navController.navigate(Screen.Input.route)
                }
            )
        }
        
        composable(Screen.Input.route) {
            InputScreen(
                viewModel = viewModel,
                onCalculateClick = { calcId ->
                    navController.navigate(Screen.Result.createRoute(calcId))
                }
            )
        }
        
        composable(
            route = Screen.Result.route,
            arguments = listOf(
                navArgument("calcId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val calcId = backStackEntry.arguments?.getString("calcId") ?: ""
            val calculation = viewModel.getCalculation(calcId)
            
            ResultScreen(
                calculation = calculation,
                onBackToEdit = {
                    navController.popBackStack()
                },
                onNewCalculation = {
                    viewModel.resetInput()
                    navController.navigate(Screen.Input.route) {
                        popUpTo(Screen.Home.route) { inclusive = false }
                    }
                }
            )
        }
    }
}
