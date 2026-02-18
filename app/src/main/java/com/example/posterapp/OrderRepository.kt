package com.example.posterapp

object OrderRepository {
    private val orders = mutableListOf<Order>()

    fun addOrder(order: Order) {
        orders.add(order)
    }

    fun getAllOrders(): List<Order> {
        return orders
    }

    fun getTotalRevenue(): Double {
        return orders.sumOf { it.totalPrice }
    }

    fun getOrderCount(): Int {
        return orders.size
    }
}