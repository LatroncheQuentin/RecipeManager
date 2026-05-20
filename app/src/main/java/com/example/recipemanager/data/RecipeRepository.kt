package com.example.recipemanager.data

import com.example.recipemanager.model.Folder
import com.example.recipemanager.model.Recipe
import kotlinx.coroutines.flow.Flow

class RecipeRepository(
    private val folderDao: FolderDao,
    private val recipeDao: RecipeDao
) {
    // Dossiers
    fun getRootFolders(): Flow<List<Folder>> = folderDao.getRootFolders()

    fun getSubfolders(parentId: Int): Flow<List<Folder>> =
        folderDao.getSubfolders(parentId)

    suspend fun createFolder(name: String, parentId: Int?) {
        folderDao.insert(Folder(name = name, parentFolderId = parentId))
    }

    suspend fun deleteFolder(folder: Folder) = folderDao.delete(folder)

    // Recettes
    fun getRecipesByFolder(folderId: Int): Flow<List<Recipe>> =
        recipeDao.getRecipesByFolder(folderId)

    fun searchRecipes(query: String): Flow<List<Recipe>> =
        recipeDao.searchRecipes(query)

    fun getRecipeByIdFlow(id: Int): Flow<Recipe?> = recipeDao.getRecipeById(id)

    suspend fun createRecipe(recipe: Recipe) = recipeDao.insert(recipe)

    suspend fun deleteRecipe(recipe: Recipe) = recipeDao.delete(recipe)

    suspend fun updateRecipe(recipe: Recipe) = recipeDao.update(recipe)
}