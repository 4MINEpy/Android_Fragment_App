package com.isetr.menufragapp.ui.liste

import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import android.widget.EditText
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.isetr.menufragapp.R
import com.isetr.menufragapp.data.Etudiant
import com.isetr.menufragapp.databinding.FragmentListeEtudiantsBinding
import com.isetr.menufragapp.viewModel.EtudiantViewModel
import kotlinx.coroutines.launch
import kotlin.getValue

class ListeEtudiantsFragment : Fragment() {
    private var _binding: FragmentListeEtudiantsBinding? = null
    private val binding get() = _binding!!
    private lateinit var etudiantAdapter: EtudiantAdapter
    private val etudiantViewModel: EtudiantViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentListeEtudiantsBinding.inflate(inflater, container, false)
        val root: View = binding.root
        // val textView: TextView = binding.textListe
        // textView.text = "Liste Etudiants Fragment"
        return root
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)
    }
     override fun onCreateOptionsMenu(menu: Menu, menuInflater : MenuInflater) {
        // Inflate the menu; this adds items to the action bar if it is present.
        menuInflater.inflate(R.menu.main, menu)
        val searchItem = menu.findItem(R.id.search_bar)
        val searchView = searchItem.actionView as androidx.appcompat.widget.SearchView
         Log.d("On create option menu","")

         searchView.setOnQueryTextListener(object : androidx.appcompat.widget.SearchView.OnQueryTextListener {
             override fun onQueryTextSubmit(query: String?): Boolean {
                 Log.d("onQueryTextSubmit: $query","")
                 return true

             }

             override fun onQueryTextChange(newText: String?): Boolean {
                 etudiantViewModel.setSearchQuery(newText ?: "")
                 Log.d("onQueryTextChange: $newText","")
                 return true
             }
         })
     }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // 🎯 L'appel de la méthode doit se faire ici !
        fillRecyclerView()
        // 2. Observation de l'état de la liste dans le ViewModel
        etudiantViewModel.allEtudiant.observe(viewLifecycleOwner) { nouvelleListe ->
            // Met à jour la liste dans l'Adapter et notifie le RecyclerView
           etudiantAdapter.updateList(nouvelleListe)
            // Note : Vous devrez implémenter une méthode `updateList` dans votre EtudAdapter.
        }
        etudiantViewModel.etudiantsRechercher.observe(viewLifecycleOwner) { nouvelleListe ->
            // Met à jour la liste dans l'Adapter et notifie le RecyclerView
            etudiantAdapter.updateList(nouvelleListe)
            // Note : Vous devrez implémenter une méthode `updateList` dans votre EtudAdapter.
        }
    }
    private fun fillRecyclerView() {
      
        val recyclerView: RecyclerView = binding.recyclerViewEtudiants
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.setHasFixedSize(true)
        etudiantAdapter = EtudiantAdapter(etudiants = mutableListOf(),
            onItemClicked = { etudiant ->
                Toast.makeText(requireContext(),
                    "etudiant selectionné ${etudiant.email}",
                    Toast.LENGTH_SHORT).show()
                // Ce bloc de code (lambda) est appelé quand un élément de la liste est cliqué
                // 1. Mettre à jour le LiveData dans le ViewModel (Partage de la donnée)
                etudiantViewModel.selectionnerEtudiant(etudiant)
                // 2. Naviguer vers le Fragment (Détail)
                findNavController().navigate(R.id.action_nav_liste_etudiants_to_nav_detail_etudiant)
            }
            , onItemLongClicked = { etudiant ->

                AlertDialog.Builder(requireContext())
                    .setTitle("Delete Student")
                    .setMessage("Are you sure you want to delete ${etudiant.email}?")
                    .setPositiveButton("Delete") { _, _ ->
                        etudiantViewModel.deleteEtudiant(etudiant)
                        Toast.makeText(requireContext(),
                            "Etudiant supprimé", Toast.LENGTH_SHORT).show()
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            },
             onItemUpdate = { etudiant ->
                 val dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_update_etudiant, null)
                 val editMail = dialogView.findViewById<EditText>(R.id.edit_mail)
                 val editClasse = dialogView.findViewById<EditText>(R.id.edit_classe)
                 editMail.setText(etudiant.email)
                 editClasse.setText(etudiant.classe)
                 AlertDialog.Builder(requireContext())
                     .setTitle("Update Student")
                     .setView(dialogView)
                     .setPositiveButton("Update") { _, _ ->
                         val updated = etudiant.copy(
                             email = editMail.text.toString(),
                             classe = editClasse.text.toString()
                         )
                         lifecycleScope.launch {
                             etudiantViewModel.update(updated)   // suspend OK
                         }
                     }
                     .setNegativeButton("Cancel", null)
                     .show()
             }


        )
        recyclerView.adapter = etudiantAdapter
    }
}

