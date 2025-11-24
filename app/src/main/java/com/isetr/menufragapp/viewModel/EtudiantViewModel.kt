package com.isetr.menufragapp.viewModel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.isetr.menufragapp.data.Etudiant
import com.isetr.menufragapp.data.EtudiantRepository
import kotlinx.coroutines.launch

class EtudiantViewModel(private val repository: EtudiantRepository) : ViewModel() {
    // Utilisation de MutableLiveData pour que la liste soit observable et modifiable
    val allEtudiant: LiveData<List<Etudiant>> = repository.allEtudiants

    private val _etudiantsRechercher = MutableLiveData<List<Etudiant>>()
    val etudiantsRechercher : LiveData<List<Etudiant>> = _etudiantsRechercher

    val etudiantSelectionne = MutableLiveData<Etudiant?>()

    // Fonction pour ajouter un étudiant.
    // Notifie automatiquement les Observateurs (comme le Fragment Liste).
    fun insertEtudiant(etudiant: Etudiant) = viewModelScope.launch {
        repository.insert(etudiant)
    }
    fun deleteEtudiant(etudiant: Etudiant) = viewModelScope.launch {
        repository.delete(etudiant)
    }
    fun selectionnerEtudiant(etudiant: Etudiant) {
        etudiantSelectionne.value = etudiant // Notifie le DetailEtudiantFragment
    }
     suspend fun update(etudiant: Etudiant){
        repository.update(etudiant)
    }
    fun setSearchQuery(query: String) {
        viewModelScope.launch {
            val searchQuery = "%$query%"
            Log.d("setSearchQuery", "Query: $searchQuery")
            val result = repository.search(searchQuery)
            _etudiantsRechercher.postValue(result)
        }
    }
}
