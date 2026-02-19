package com.example.posterapp

object FavoritesRepository {
    private val favorites = mutableListOf<Poster>()

    fun addFavorite(poster: Poster) {
        if (!favorites.any { it.id == poster.id }) {
            favorites.add(poster)
        }
    }

    fun removeFavorite(poster: Poster) {
        favorites.removeAll { it.id == poster.id }
    }

    fun getFavorites(): List<Poster> {
        return favorites
    }
    
    fun isFavorite(poster: Poster): Boolean {
        return favorites.any { it.id == poster.id }
    }
}