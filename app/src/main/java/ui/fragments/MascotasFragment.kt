package com.example.apphuaccachiyariel.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apphuaccachiyariel.databinding.FragmentMascotasBinding
import com.example.apphuaccachiyariel.ui.adapter.MascotaAdapter
import com.example.apphuaccachiyariel.viewmodel.MascotaViewModel

class MascotasFragment : Fragment() {

    private var _binding: FragmentMascotasBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MascotaViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMascotasBinding.inflate(inflater, container, false)

        binding.recyclerMascotas.layoutManager = LinearLayoutManager(requireContext())

        viewModel.listaMascotas.observe(viewLifecycleOwner) { lista ->
            binding.recyclerMascotas.adapter = MascotaAdapter(lista)
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}