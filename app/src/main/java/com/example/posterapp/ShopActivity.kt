package com.example.posterapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ShopActivity : AppCompatActivity() {

    private lateinit var layoutShopCategories: View
    private lateinit var layoutShopPosters: View
    private lateinit var rvShopCategories: RecyclerView
    private lateinit var rvShopPosters: RecyclerView
    private lateinit var tvCartBadge: TextView
    
    private var cartCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shop)

        layoutShopCategories = findViewById(R.id.layoutShopCategories)
        layoutShopPosters = findViewById(R.id.layoutShopPosters)
        rvShopCategories = findViewById(R.id.rvShopCategories)
        rvShopPosters = findViewById(R.id.rvShopPosters)
        tvCartBadge = findViewById(R.id.tvCartBadge)

        setupCategories()
        
        findViewById<View>(R.id.btnHome).setOnClickListener { showCategories() }
        findViewById<View>(R.id.btnCategories).setOnClickListener { showCategories() }
        findViewById<View>(R.id.btnFavorites).setOnClickListener {
            val intent = Intent(this, FavoritesActivity::class.java)
            startActivity(intent)
        }
        findViewById<View>(R.id.btnBack).setOnClickListener { finish() }
        
        // Navigation to Cart
        findViewById<View>(R.id.ivCart).setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        setupCategories() // Refresh categories from repository
    }

    private fun setupCategories() {
        val categories = CategoryRepository.getAllCategories()

        val adapter = ShopCategoryAdapter(categories) { category ->
            showPostersForCategory(category)
        }
        rvShopCategories.layoutManager = GridLayoutManager(this, 2)
        rvShopCategories.adapter = adapter
    }

    private fun showPostersForCategory(category: Category) {
        layoutShopCategories.visibility = View.GONE
        layoutShopPosters.visibility = View.VISIBLE

        val posters = listOf(
            Poster(1, "Minimal Lines", category.name, "Simple and elegant", 24.99, ""),
            Poster(2, "Clean Space", category.name, "Minimalist perfection", 27.99, "")
        )

        val adapter = ShopPosterAdapter(posters) { poster ->
            addToCart(poster)
        }
        rvShopPosters.layoutManager = GridLayoutManager(this, 2)
        rvShopPosters.adapter = adapter
    }

    private fun showCategories() {
        layoutShopCategories.visibility = View.VISIBLE
        layoutShopPosters.visibility = View.GONE
    }

    private fun addToCart(poster: Poster) {
        cartCount++
        tvCartBadge.visibility = View.VISIBLE
        tvCartBadge.text = cartCount.toString()
        Toast.makeText(this, "Added to cart: ${poster.title}", Toast.LENGTH_SHORT).show()
    }
}