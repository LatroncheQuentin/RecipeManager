package com.example.recipemanager.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recipemanager.data.RecipeRepository
import com.example.recipemanager.viewmodel.RecipeDetailViewModel
import com.example.recipemanager.viewmodel.RecipeDetailViewModelFactory

@Composable
fun RecipeDetailScreen(
    recipeId: Int,
    repository: RecipeRepository,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val viewModel: RecipeDetailViewModel = viewModel(
        factory = RecipeDetailViewModelFactory(repository, recipeId)
    )

    val recipe by viewModel.recipe.collectAsState()
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var ingredients by remember { mutableStateOf("") }
    var instructions by remember { mutableStateOf("") }

    LaunchedEffect(recipe?.id) {
        recipe?.let { currentRecipe ->
            name = currentRecipe.name
            description = currentRecipe.description
            ingredients = currentRecipe.ingredients
            instructions = currentRecipe.instructions
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Header avec bouton retour
        Row(
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            IconButton(onClick = onBackClick) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour")
            }
            TextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nom de la recette") },
                modifier = Modifier.weight(1f),
                singleLine = true
            )
        }

        recipe?.let { r ->
            TextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                minLines = 3
            )

            TextField(
                value = ingredients,
                onValueChange = { ingredients = it },
                label = { Text("Ingrédients") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                minLines = 5
            )

            TextField(
                value = instructions,
                onValueChange = { instructions = it },
                label = { Text("Instructions") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                minLines = 6
            )

            Button(
                onClick = {
                    viewModel.updateRecipe(
                        r.copy(
                            name = name.trim(),
                            description = description,
                            ingredients = ingredients,
                            instructions = instructions
                        )
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = name.isNotBlank()
            ) {
                Text("Enregistrer")
            }
        }
    }
}
