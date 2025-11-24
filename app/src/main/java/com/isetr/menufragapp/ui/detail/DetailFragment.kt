package com.isetr.menufragapp.ui.detail

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import com.isetr.menufragapp.databinding.FragmentDetailBinding
import com.isetr.menufragapp.viewModel.EtudiantViewModel

class DetailFragment : Fragment() {

    private lateinit var _binding: FragmentDetailBinding
    private val binding get() = _binding

    // ✅ récupère le même ViewModel partagé avec les autres fragments
    private val etudiantViewModel: EtudiantViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // ✅ Observe l'étudiant sélectionné depuis le ViewModel
        etudiantViewModel.etudiantSelectionne.observe(viewLifecycleOwner) { etudiant ->
            if (etudiant != null) {
                binding.idEtudiant.text = "ID : ${etudiant.identifiant}"
                binding.classeEtudiant.text = "Classe : ${etudiant.classe}"
                binding.emailEtudiant.text = "Email : ${etudiant.email}"
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // no _binding = null because lateinit doesn't allow null
    }
}
