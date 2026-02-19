package com.example.posterapp

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FavoritesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorites)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        val rvFavorites = findViewById<RecyclerView>(R.id.rvFavorites)
        val tvEmpty = findViewById<TextView>(R.id.tvEmpty)

        val favorites = FavoritesRepository.getFavorites()

        if (favorites.isEmpty()) {
            tvEmpty.visibility = View.VISIBLE
            rvFavorites.visibility = View.GONE
        } else {
            tvEmpty.visibility = View.GONE
            rvFavorites.visibility = View.VISIBLE
            
            val adapter = FavoritesAdapter(favorites) { poster ->
                // Handle remove or other actions if needed
            }
            rvFavorites.layoutManager = GridLayoutManager(this, 2)
            rvFavorites.adapter = adapter
        }
    }
}