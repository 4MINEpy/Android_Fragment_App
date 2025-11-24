package com.isetr.menufragapp.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface EtudiantDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(etudiant: Etudiant)

    @Delete
    suspend fun delete(etudiant: Etudiant)

    @Query("SELECT * FROM etudiant_table ORDER BY identifiant ASC")
    fun getAllEtudiants(): LiveData<List<Etudiant>>

    @Query("SELECT * FROM etudiant_table WHERE identifiant = :identifiant")
    fun getEtudiantById(identifiant: Int): LiveData<Etudiant>

    @Query("DELETE FROM etudiant_table")
    suspend fun deleteAll()
    @Update
     suspend fun update(etudiant: Etudiant)

     @Query("SELECT * FROM etudiant_table WHERE classe LIKE :classe")
     suspend fun getEtudiantsByClasse(classe: String): List<Etudiant>
}