package com.example.posterapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class ShopPosterAdapter(
    private val posters: List<Poster>,
    private val onAddToCartClick: (Poster) -> Unit
) : RecyclerView.Adapter<ShopPosterAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivImage: ImageView = view.findViewById(R.id.ivPosterImage)
        val tvTitle: TextView = view.findViewById(R.id.tvPosterTitle)
        val tvDesc: TextView = view.findViewById(R.id.tvPosterDesc)
        val tvPrice: TextView = view.findViewById(R.id.tvPosterPrice)
        val btnAdd: MaterialButton = view.findViewById(R.id.btnAddToCart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_shop_poster, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val poster = posters[position]
        holder.tvTitle.text = poster.title
        holder.tvDesc.text = poster.description
        holder.tvPrice.text = "$${String.format("%.2f", poster.price)}"
        holder.ivImage.setImageResource(R.drawable.ic_launcher_background) // Placeholder
        
        holder.btnAdd.setOnClickListener { onAddToCartClick(poster) }
    }

    override fun getItemCount() = posters.size
}