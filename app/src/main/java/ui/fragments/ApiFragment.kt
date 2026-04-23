package com.example.apphuaccachiyariel.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.apphuaccachiyariel.data.remote.RetrofitClient
import com.example.apphuaccachiyariel.databinding.FragmentApiBinding
import com.example.apphuaccachiyariel.ui.adapter.ProductAdapter
import kotlinx.coroutines.launch

class ApiFragment : Fragment() {

    private var _binding: FragmentApiBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentApiBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.recyclerApi.layoutManager = LinearLayoutManager(requireContext())

        cargarProductos()
    }

    private fun cargarProductos() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.getProducts()

                if (response.isSuccessful) {
                    val lista = response.body()?.products ?: emptyList()
                    val filtrados = lista.filter { it.price > 100 }
                    binding.recyclerApi.adapter = ProductAdapter(filtrados)
                } else {
                    Toast.makeText(requireContext(), "Error al consumir API", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}