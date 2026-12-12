package com.personal.algovisualizer.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.personal.algovisualizer.core.model.AlgorithmCategory
import com.personal.algovisualizer.ui.screens.HomeScreen
import com.personal.algovisualizer.ui.screens.VisualizerScreen

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Visualizer : Screen("visualizer/{category}") {
        fun createRoute(category: AlgorithmCategory) = "visualizer/${category.name}"
    }
}

@Composable
fun AlgoVisualizerNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onCategoryClick = { category ->
                    navController.navigate(Screen.Visualizer.createRoute(category))
                }
            )
        }

        composable(
            route = Screen.Visualizer.route,
            arguments = listOf(
                navArgument("category") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val categoryName = backStackEntry.arguments?.getString("category")
            val category = categoryName?.let { runCatching { AlgorithmCategory.valueOf(it) }.getOrNull() }
                ?: AlgorithmCategory.SORTING

            VisualizerScreen(
                category = category,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
