package com.example.posterapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class OrderAdapter(
    private var orders: MutableList<Order>,
    private val onViewDetailsClick: (Order) -> Unit
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    class OrderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvOrderId: TextView = view.findViewById(R.id.tvOrderId)
        val tvCustomerName: TextView = view.findViewById(R.id.tvCustomerName)
        val tvOrderDate: TextView = view.findViewById(R.id.tvOrderDate)
        val tvItemsCount: TextView = view.findViewById(R.id.tvItemsCount)
        val tvAddress: TextView = view.findViewById(R.id.tvAddress)
        val tvOrderPrice: TextView = view.findViewById(R.id.tvOrderPrice)
        val tvStatusPending: TextView = view.findViewById(R.id.tvStatusPending)
        val tvStatusPaid: TextView = view.findViewById(R.id.tvStatusPaid)
        val btnViewDetails: View = view.findViewById(R.id.btnViewDetails)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = orders[position]
        holder.tvOrderId.text = "Order #${order.id}"
        holder.tvCustomerName.text = order.customerName
        holder.tvOrderDate.text = order.date
        holder.tvItemsCount.text = "${order.itemsCount} poster(s)"
        holder.tvAddress.text = order.address
        holder.tvOrderPrice.text = "$${String.format("%.2f", order.totalPrice)}"

        if (order.status.equals("pending", ignoreCase = true)) {
            holder.tvStatusPending.visibility = View.VISIBLE
        } else {
            holder.tvStatusPending.visibility = View.GONE
        }

        if (order.paymentStatus.equals("paid", ignoreCase = true)) {
            holder.tvStatusPaid.visibility = View.VISIBLE
        } else {
            holder.tvStatusPaid.visibility = View.GONE
        }

        holder.btnViewDetails.setOnClickListener { onViewDetailsClick(order) }
    }

    override fun getItemCount() = orders.size
}