package com.example.posterapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class FavoritesAdapter(
    private val posters: List<Poster>,
    private val onRemoveClick: (Poster) -> Unit
) : RecyclerView.Adapter<FavoritesAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivImage: ImageView = view.findViewById(R.id.ivPosterImage)
        val tvTitle: TextView = view.findViewById(R.id.tvPosterTitle)
        val tvDesc: TextView = view.findViewById(R.id.tvPosterDesc)
        val tvPrice: TextView = view.findViewById(R.id.tvPosterPrice)
        // We can reuse item_shop_poster but maybe hide the add to cart button or change it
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
        holder.ivImage.setImageResource(R.drawable.ic_launcher_background)
        
        // Change "Add to Cart" to "Remove" for favorites page if we want, 
        // or just hide it. Let's hide it for simplicity or leave it.
        // holder.itemView.findViewById<View>(R.id.btnAddToCart).visibility = View.GONE
    }

    override fun getItemCount() = posters.size
}