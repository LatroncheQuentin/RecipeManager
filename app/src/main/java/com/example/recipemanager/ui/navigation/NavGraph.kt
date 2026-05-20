package com.example.recipemanager.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.recipemanager.data.RecipeRepository
import com.example.recipemanager.ui.screens.HomeScreen
import com.example.recipemanager.ui.screens.RecipeDetailScreen

// Routes
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object RecipeDetail : Screen("recipe/{recipeId}") {
        fun createRoute(recipeId: Int) = "recipe/$recipeId"
    }
}

@Composable
fun RecipeNavGraph(
    navController: NavHostController,
    repository: RecipeRepository
) {
    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen(
                repository = repository,
                onFolderClick = { /* Folder ID gestion ici si besoin */ },
                onRecipeClick = { recipeId ->
                    navController.navigate(Screen.RecipeDetail.createRoute(recipeId))
                },
                onRecipeCreated = { recipeId ->
                    navController.navigate(Screen.RecipeDetail.createRoute(recipeId))
                }
            )
        }

        composable(Screen.RecipeDetail.route) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getString("recipeId")?.toInt() ?: return@composable
            RecipeDetailScreen(
                recipeId = recipeId,
                repository = repository,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
