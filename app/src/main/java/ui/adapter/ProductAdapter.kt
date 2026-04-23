package com.example.apphuaccachiyariel.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.apphuaccachiyariel.data.remote.Product
import com.example.apphuaccachiyariel.databinding.ItemProductBinding

class ProductAdapter(private val lista: List<Product>) :
    RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = lista.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val product = lista[position]

        holder.binding.txtTitle.text = product.title
        holder.binding.txtPrice.text = "Precio: ${product.price}"
        holder.binding.txtCategory.text = "Categoria: ${product.category}"

        Glide.with(holder.itemView.context)
            .load(product.thumbnail)
            .into(holder.binding.imgProducto)
    }
}