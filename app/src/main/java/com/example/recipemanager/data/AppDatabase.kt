package com.example.recipemanager.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.recipemanager.model.Folder
import com.example.recipemanager.model.Recipe

@Database(entities = [Folder::class, Recipe::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun folderDao(): FolderDao
    abstract fun recipeDao(): RecipeDao
}