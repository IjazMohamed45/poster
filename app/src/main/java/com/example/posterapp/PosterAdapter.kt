package com.example.posterapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class PosterAdapter(
    private var posters: MutableList<Poster>,
    private val onEditClick: (Poster) -> Unit,
    private val onDeleteClick: (Poster) -> Unit
) : RecyclerView.Adapter<PosterAdapter.PosterViewHolder>() {

    class PosterViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivPosterImage: ImageView = view.findViewById(R.id.ivPosterImage)
        val tvPosterTitle: TextView = view.findViewById(R.id.tvPosterTitle)
        val tvPosterCategory: TextView = view.findViewById(R.id.tvPosterCategory)
        val tvPosterDescription: TextView = view.findViewById(R.id.tvPosterDescription)
        val tvPosterPrice: TextView = view.findViewById(R.id.tvPosterPrice)
        val btnEdit: View = view.findViewById(R.id.btnEditPoster)
        val btnDelete: MaterialCardView = view.findViewById(R.id.btnDeletePoster)
        val ivMore: ImageView = view.findViewById(R.id.ivMore)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PosterViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_poster, parent, false)
        return PosterViewHolder(view)
    }

    override fun onBindViewHolder(holder: PosterViewHolder, position: Int) {
        val poster = posters[position]
        holder.tvPosterTitle.text = poster.title
        holder.tvPosterCategory.text = poster.category
        holder.tvPosterDescription.text = poster.description
        holder.tvPosterPrice.text = "$${String.format("%.2f", poster.price)}"
        
        // Placeholder image
        holder.ivPosterImage.setImageResource(R.drawable.ic_launcher_background)

        holder.btnEdit.setOnClickListener { onEditClick(poster) }
        holder.btnDelete.setOnClickListener { onDeleteClick(poster) }
        
        holder.ivMore.setOnClickListener { view ->
            val popup = PopupMenu(view.context, view)
            popup.menu.add("View Details")
            popup.menu.add("Share Poster")
            popup.menu.add("Report Issue")
            
            popup.setOnMenuItemClickListener { item ->
                Toast.makeText(view.context, "${item.title} clicked for ${poster.title}", Toast.LENGTH_SHORT).show()
                true
            }
            popup.show()
        }
    }

    override fun getItemCount() = posters.size

    fun addPoster(poster: Poster) {
        posters.add(poster)
        notifyItemInserted(posters.size - 1)
    }
}