package com.example.recipemanager.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.recipemanager.data.RecipeRepository
import com.example.recipemanager.ui.components.FolderCard
import com.example.recipemanager.ui.components.RecipeCard
import com.example.recipemanager.viewmodel.RecipeListViewModel
import com.example.recipemanager.viewmodel.RecipeListViewModelFactory

@Composable
fun HomeScreen(
    repository: RecipeRepository,
    onFolderClick: (Int) -> Unit,
    onRecipeClick: (Int) -> Unit,
    onRecipeCreated: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val viewModel: RecipeListViewModel = viewModel(
        factory = RecipeListViewModelFactory(repository)
    )

    val folders by viewModel.folders.collectAsState()
    val recipes by viewModel.recipes.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val currentFolderId by viewModel.currentFolderId.collectAsState()

    var showCreateFolderDialog by remember { mutableStateOf(false) }
    var showCreateRecipeDialog by remember { mutableStateOf(false) }
    var newFolderName by remember { mutableStateOf("") }
    var newRecipeName by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Titre
        Text(
            text = if (currentFolderId == null) "Mes Recettes" else "Dossier",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Barre de recherche
        SearchBar(
            query = searchQuery,
            onQueryChange = { viewModel.searchRecipes(it) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        // Boutons d'action
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { showCreateFolderDialog = true },
                modifier = Modifier.weight(1f)
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
                Spacer(modifier = Modifier.width(4.dp))
                Text("Dossier")
            }

            Button(
                onClick = { showCreateRecipeDialog = true },
                modifier = Modifier.weight(1f)
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
                Spacer(modifier = Modifier.width(4.dp))
                Text("Recette")
            }

            if (currentFolderId != null) {
                Button(
                    onClick = { viewModel.loadRootFolders() },
                    modifier = Modifier.weight(0.8f)
                ) {
                    Text("Retour")
                }
            }
        }

        // Liste des dossiers et recettes
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(folders) { folder ->
                FolderCard(
                    folder = folder,
                    onFolderClick = {
                        viewModel.openFolder(folder.id)
                        onFolderClick(folder.id)
                    },
                    onDeleteClick = { viewModel.deleteFolder(it) }
                )
            }

            items(recipes) { recipe ->
                RecipeCard(
                    recipe = recipe,
                    onRecipeClick = { onRecipeClick(recipe.id) },
                    onDeleteClick = { viewModel.deleteRecipe(it) }
                )
            }
        }
    }

    // Dialog créer dossier
    if (showCreateFolderDialog) {
        AlertDialog(
            onDismissRequest = { showCreateFolderDialog = false },
            title = { Text("Créer un dossier") },
            text = {
                TextField(
                    value = newFolderName,
                    onValueChange = { newFolderName = it },
                    label = { Text("Nom du dossier") },
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newFolderName.isNotEmpty()) {
                            viewModel.createFolder(newFolderName)
                            newFolderName = ""
                            showCreateFolderDialog = false
                        }
                    }
                ) {
                    Text("Créer")
                }
            },
            dismissButton = {
                TextButton(onClick = { showCreateFolderDialog = false }) {
                    Text("Annuler")
                }
            }
        )
    }

    // Dialog créer recette
    if (showCreateRecipeDialog) {
        AlertDialog(
            onDismissRequest = { showCreateRecipeDialog = false },
            title = { Text("Créer une recette") },
            text = {
                TextField(
                    value = newRecipeName,
                    onValueChange = { newRecipeName = it },
                    label = { Text("Nom de la recette") },
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        val recipeName = newRecipeName.trim()
                        val folderId = currentFolderId
                        if (recipeName.isNotEmpty() && folderId != null) {
                            viewModel.createRecipe(recipeName, "", folderId) { recipeId ->
                                onRecipeCreated(recipeId)
                            }
                            newRecipeName = ""
                            showCreateRecipeDialog = false
                        }
                    }
                ) {
                    Text("Créer")
                }
            },
            dismissButton = {
                TextButton(onClick = { showCreateRecipeDialog = false }) {
                    Text("Annuler")
                }
            }
        )
    }
}

@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        value = query,
        onValueChange = onQueryChange,
        label = { Text("Rechercher une recette...") },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        modifier = modifier,
        singleLine = true,
        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
    )
}
