package com.example.posterapp

data class Order(
    val id: String,
    val customerName: String,
    val date: String,
    val itemsCount: Int,
    val address: String,
    val totalPrice: Double,
    val status: String, // e.g., "pending"
    val paymentStatus: String // e.g., "paid"
)