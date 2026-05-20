package com.example.recipemanager.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

// Dossier
@Entity(tableName = "folders")
data class Folder(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val parentFolderId: Int? = null // null = dossier racine
)

// Sous-dossier = juste un Folder avec parentFolderId rempli

// Recette
@Entity(
    tableName = "recipes",
    foreignKeys = [
        ForeignKey(
            entity = Folder::class,
            parentColumns = ["id"],
            childColumns = ["folderId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Recipe(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val description: String = "",
    val ingredients: String = "", // JSON ou texte simple séparé par \n
    val instructions: String = "",
    val folderId: Int,
    val createdAt: Long = System.currentTimeMillis()
)