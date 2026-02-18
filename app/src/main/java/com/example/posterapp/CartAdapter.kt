package com.example.posterapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(
    private val cartItems: MutableList<CartItem>,
    private val onQuantityChanged: () -> Unit
) : RecyclerView.Adapter<CartAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvCartItemTitle)
        val tvDesc: TextView = view.findViewById(R.id.tvCartItemDesc)
        val tvPrice: TextView = view.findViewById(R.id.tvCartItemPrice)
        val tvQuantity: TextView = view.findViewById(R.id.tvQuantity)
        val btnIncrease: View = view.findViewById(R.id.btnIncreaseQty)
        val btnDecrease: View = view.findViewById(R.id.btnDecreaseQty)
        val btnRemove: View = view.findViewById(R.id.btnRemoveItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = cartItems[position]
        holder.tvTitle.text = item.poster.title
        holder.tvDesc.text = item.poster.description
        holder.tvPrice.text = "$${String.format("%.2f", item.poster.price * item.quantity)}"
        holder.tvQuantity.text = item.quantity.toString()

        holder.btnIncrease.setOnClickListener {
            item.quantity++
            notifyItemChanged(position)
            onQuantityChanged()
        }

        holder.btnDecrease.setOnClickListener {
            if (item.quantity > 1) {
                item.quantity--
                notifyItemChanged(position)
                onQuantityChanged()
            }
        }

        holder.btnRemove.setOnClickListener {
            cartItems.removeAt(position)
            notifyDataSetChanged()
            onQuantityChanged()
        }
    }

    override fun getItemCount() = cartItems.size
}