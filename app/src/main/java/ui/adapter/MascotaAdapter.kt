package com.example.apphuaccachiyariel.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.apphuaccachiyariel.data.local.Mascota
import com.example.apphuaccachiyariel.databinding.ItemMascotaBinding

class MascotaAdapter(private val lista: List<Mascota>) :
    RecyclerView.Adapter<MascotaAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemMascotaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMascotaBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = lista.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val mascota = lista[position]

        // ORDEN CORRECTO (como pide el examen)
        holder.binding.txtCodigo.text = "Codigo: ${mascota.codigo}"
        holder.binding.txtNombre.text = mascota.nombre
        holder.binding.txtTipo.text = "Tipo: ${mascota.tipo}"
        holder.binding.txtEdad.text = "Edad: ${mascota.edad}"
    }
}