package com.example.posterapp

import android.view.ContextMenu
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.android.material.card.MaterialCardView

class CategoryAdapter(
    private var categories: MutableList<Category>,
    private val onEditClick: (Category) -> Unit,
    private val onDeleteClick: (Category) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    class CategoryViewHolder(view: View) : RecyclerView.ViewHolder(view), View.OnCreateContextMenuListener {
        val ivCategoryImage: ImageView = view.findViewById(R.id.ivCategoryImage)
        val tvCategoryName: TextView = view.findViewById(R.id.tvCategoryName)
        val tvCategoryDescription: TextView = view.findViewById(R.id.tvCategoryDescription)
        val btnEdit: View = view.findViewById(R.id.btnEdit)
        val btnDelete: MaterialCardView = view.findViewById(R.id.btnDelete)
        
        var currentCategory: Category? = null

        init {
            view.setOnCreateContextMenuListener(this)
        }

        override fun onCreateContextMenu(menu: ContextMenu?, v: View?, menuInfo: ContextMenu.ContextMenuInfo?) {
            menu?.setHeaderTitle("Category Options")
            menu?.add(0, 1, 0, "View Statistics")?.setOnMenuItemClickListener {
                Toast.makeText(v?.context, "Showing stats for ${currentCategory?.name}", Toast.LENGTH_SHORT).show()
                true
            }
            menu?.add(0, 2, 0, "Export Category Data")?.setOnMenuItemClickListener {
                Toast.makeText(v?.context, "Exporting ${currentCategory?.name}...", Toast.LENGTH_SHORT).show()
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]
        holder.currentCategory = category
        holder.tvCategoryName.text = category.name
        holder.tvCategoryDescription.text = category.description
        
        Glide.with(holder.itemView.context)
            .load(category.imageUrl)
            .placeholder(R.drawable.ic_launcher_background)
            .into(holder.ivCategoryImage)

        holder.btnEdit.setOnClickListener { onEditClick(category) }
        holder.btnDelete.setOnClickListener { onDeleteClick(category) }
    }

    override fun getItemCount() = categories.size

    fun addCategory(category: Category) {
        categories.add(category)
        notifyItemInserted(categories.size - 1)
    }

    fun updateData(newCategories: List<Category>) {
        categories.clear()
        categories.addAll(newCategories)
        notifyDataSetChanged()
    }
}