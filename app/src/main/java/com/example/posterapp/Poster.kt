package com.example.posterapp

data class Poster(
    val id: Int,
    val title: String,
    val category: String,
    val description: String,
    val price: Double,
    val imageUrl: String
)