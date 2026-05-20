package com.example.recipemanager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipemanager.data.RecipeRepository
import com.example.recipemanager.model.Folder
import com.example.recipemanager.model.Recipe
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class RecipeListViewModel(private val repository: RecipeRepository) : ViewModel() {

    // État privé
    private val _folders = MutableStateFlow<List<Folder>>(emptyList())
    val folders: StateFlow<List<Folder>> = _folders.asStateFlow()

    private val _recipes = MutableStateFlow<List<Recipe>>(emptyList())
    val recipes: StateFlow<List<Recipe>> = _recipes.asStateFlow()

    private val _currentFolderId = MutableStateFlow<Int?>(null)
    val currentFolderId: StateFlow<Int?> = _currentFolderId.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private var foldersJob: Job? = null
    private var recipesJob: Job? = null
    private var searchJob: Job? = null

    init {
        loadRootFolders()
    }

    fun loadRootFolders() {
        foldersJob?.cancel()
        recipesJob?.cancel()
        searchJob?.cancel()
        _currentFolderId.value = null
        _recipes.value = emptyList()
        foldersJob = viewModelScope.launch {
            repository.getRootFolders().collect { _folders.value = it }
        }
    }

    fun openFolder(folderId: Int) {
        foldersJob?.cancel()
        recipesJob?.cancel()
        searchJob?.cancel()
        _currentFolderId.value = folderId
        foldersJob = viewModelScope.launch {
            repository.getSubfolders(folderId).collect { _folders.value = it }
        }
        recipesJob = viewModelScope.launch {
            repository.getRecipesByFolder(folderId).collect { _recipes.value = it }
        }
    }

    fun createFolder(name: String) {
        viewModelScope.launch {
            repository.createFolder(name, _currentFolderId.value)
        }
    }

    fun deleteFolder(folder: Folder) {
        viewModelScope.launch {
            repository.deleteFolder(folder)
        }
    }

    fun createRecipe(name: String, description: String, folderId: Int, onRecipeCreated: (Int) -> Unit) {
        viewModelScope.launch {
            val recipe = Recipe(
                name = name,
                description = description,
                folderId = folderId
            )
            val recipeId = repository.createRecipe(recipe).toInt()
            onRecipeCreated(recipeId)
        }
    }

    fun deleteRecipe(recipe: Recipe) {
        viewModelScope.launch {
            repository.deleteRecipe(recipe)
        }
    }

    fun searchRecipes(query: String) {
        _searchQuery.value = query
        searchJob?.cancel()
        if (query.isNotEmpty()) {
            foldersJob?.cancel()
            recipesJob?.cancel()
            _folders.value = emptyList()
            searchJob = viewModelScope.launch {
                repository.searchRecipes(query).collect { _recipes.value = it }
            }
        } else {
            loadRootFolders()
        }
    }
}
