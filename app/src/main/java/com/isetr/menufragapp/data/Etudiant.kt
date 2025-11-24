package com.isetr.menufragapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Modèle de données pour un étudiant.
 * Utilise 'data class' pour obtenir automatiquement des méthodes utiles comme equals() et copy().
 */
@Entity(tableName = "etudiant_table")
data class Etudiant(
    @PrimaryKey(autoGenerate = true) val identifiant: Int,
    val classe: String,
    val email: String
)