package com.example.posterapp

object CategoryRepository {
    private val categories = mutableListOf(
        Category(1, "Abstract Art", "Modern abstract designs and patterns", "https://img.freepik.com/free-vector/hand-painted-abstract-art-background_52683-65230.jpg"),
        Category(2, "Minimalist", "Clean and simple designs", "https://img.freepik.com/free-vector/minimalist-art-nature-line-landscape-background_23-2149069562.jpg"),
        Category(3, "Nature & Landscapes", "Beautiful natural scenery", "https://img.freepik.com/free-vector/watercolor-landscape-background_23-2149144365.jpg")
    )

    fun getAllCategories(): List<Category> {
        return categories
    }

    fun addCategory(category: Category) {
        categories.add(category)
    }
}