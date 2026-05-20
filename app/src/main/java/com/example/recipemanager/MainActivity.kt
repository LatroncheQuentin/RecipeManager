package com.example.recipemanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.example.recipemanager.data.AppDatabase
import com.example.recipemanager.data.RecipeRepository
import com.example.recipemanager.ui.navigation.RecipeNavGraph
import com.example.recipemanager.ui.theme.RecipeManagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialiser la base de données
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "recipe_manager_db"
        ).build()

        val folderDao = db.folderDao()
        val recipeDao = db.recipeDao()
        val repository = RecipeRepository(folderDao, recipeDao)

        setContent {
            RecipeManagerTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val navController = rememberNavController()
                    RecipeNavGraph(
                        navController = navController,
                        repository = repository
                    )
                }
            }
        }
    }
}