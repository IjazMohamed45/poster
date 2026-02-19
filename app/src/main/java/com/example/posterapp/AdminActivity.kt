package com.example.posterapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class AdminActivity : AppCompatActivity() {

    private lateinit var layoutDashboard: View
    private lateinit var layoutCategories: View
    private lateinit var layoutPosters: View
    private lateinit var layoutOrders: View
    private lateinit var progressBar: ProgressBar
    
    private lateinit var menuDashboard: View
    private lateinit var menuCategories: View
    private lateinit var menuPosters: View
    private lateinit var menuOrders: View

    private lateinit var rvCategories: RecyclerView
    private lateinit var categoryAdapter: CategoryAdapter
    
    private lateinit var rvPosters: RecyclerView
    private lateinit var posterAdapter: PosterAdapter

    private lateinit var rvOrders: RecyclerView
    private lateinit var orderAdapter: OrderAdapter

    private lateinit var tvTotalRevenue: TextView
    private lateinit var tvTotalOrders: TextView
    private lateinit var rvRecentOrders: RecyclerView
    private lateinit var tvNoOrders: TextView

    private val categoriesList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        // Initialize Layouts
        layoutDashboard = findViewById(R.id.layoutDashboard)
        layoutCategories = findViewById(R.id.layoutCategories)
        layoutPosters = findViewById(R.id.layoutPosters)
        layoutOrders = findViewById(R.id.layoutOrders)
        progressBar = findViewById(R.id.progressBar)

        // Initialize Menu Items (Bottom Bar)
        menuDashboard = findViewById(R.id.menuDashboard)
        menuCategories = findViewById(R.id.menuCategories)
        menuPosters = findViewById(R.id.menuPosters)
        menuOrders = findViewById(R.id.menuOrders)

        // Initialize Dashboard Stats Views
        tvTotalRevenue = findViewById(R.id.tvTotalRevenue)
        tvTotalOrders = findViewById(R.id.tvTotalOrders)
        rvRecentOrders = findViewById(R.id.rvRecentOrders)
        tvNoOrders = findViewById(R.id.tvNoOrders)
        
        // Initialize RecyclerViews
        rvCategories = findViewById(R.id.rvCategories)
        rvPosters = findViewById(R.id.rvPosters)
        rvOrders = findViewById(R.id.rvOrders)

        setupBottomBar()
        setupCategoriesList()
        setupPostersList()
        setupOrdersList()
        updateDashboardStats()

        findViewById<MaterialButton>(R.id.btnAddCategoryDialog).setOnClickListener {
            showAddCategoryDialog()
        }
        
        findViewById<MaterialButton>(R.id.btnAddPosterDialog).setOnClickListener {
            showAddPosterDialog()
        }

        findViewById<View>(R.id.btnLogout).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        // Show dashboard by default
        showDashboard()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_settings -> {
                startActivity(Intent(this, SettingsActivity::class.java))
                true
            }
            R.id.action_about -> {
                startActivity(Intent(this, AboutActivity::class.java))
                true
            }
            R.id.action_logout -> {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun setupBottomBar() {
        menuDashboard.setOnClickListener { showDashboard() }
        menuCategories.setOnClickListener { showCategories() }
        menuPosters.setOnClickListener { showPosters() }
        menuOrders.setOnClickListener { showOrders() }
    }

    private fun showDashboard() {
        simulateLoading {
            hideAllLayouts()
            layoutDashboard.visibility = View.VISIBLE
            updateBottomBarUI(menuDashboard)
            updateDashboardStats()
        }
    }

    private fun showCategories() {
        simulateLoading {
            hideAllLayouts()
            layoutCategories.visibility = View.VISIBLE
            updateBottomBarUI(menuCategories)
        }
    }

    private fun showPosters() {
        simulateLoading {
            hideAllLayouts()
            layoutPosters.visibility = View.VISIBLE
            updateBottomBarUI(menuPosters)
        }
    }

    private fun showOrders() {
        simulateLoading {
            hideAllLayouts()
            layoutOrders.visibility = View.VISIBLE
            updateBottomBarUI(menuOrders)
            refreshOrdersList()
        }
    }

    private fun simulateLoading(onDone: () -> Unit) {
        progressBar.visibility = View.VISIBLE
        // Simulate a delay for data fetching
        Handler(Looper.getMainLooper()).postDelayed({
            progressBar.visibility = View.GONE
            onDone()
        }, 800)
    }

    private fun hideAllLayouts() {
        layoutDashboard.visibility = View.GONE
        layoutCategories.visibility = View.GONE
        layoutPosters.visibility = View.GONE
        layoutOrders.visibility = View.GONE
    }

    private fun updateBottomBarUI(activeItem: View) {
        val menuItems = listOf(menuDashboard, menuCategories, menuPosters, menuOrders)
        
        for (item in menuItems) {
            val ivId = when(item.id) {
                R.id.menuDashboard -> R.id.ivMenuDashboard
                R.id.menuCategories -> R.id.ivMenuCategories
                R.id.menuPosters -> R.id.ivMenuPosters
                else -> R.id.ivMenuOrders
            }
            
            val iv = item.findViewById<ImageView>(ivId)

            if (item == activeItem) {
                iv.setColorFilter(ContextCompat.getColor(this, R.color.purple_primary))
            } else {
                iv.setColorFilter(ContextCompat.getColor(this, R.color.text_secondary))
            }
        }
    }

    private fun updateDashboardStats() {
        val revenue = OrderRepository.getTotalRevenue()
        val count = OrderRepository.getOrderCount()
        
        tvTotalRevenue.text = "$${String.format("%.2f", revenue)}"
        tvTotalOrders.text = count.toString()

        val orders = OrderRepository.getAllOrders()
        if (orders.isEmpty()) {
            tvNoOrders.visibility = View.VISIBLE
            rvRecentOrders.visibility = View.GONE
        } else {
            tvNoOrders.visibility = View.GONE
            rvRecentOrders.visibility = View.VISIBLE
            rvRecentOrders.layoutManager = LinearLayoutManager(this)
            rvRecentOrders.adapter = OrderAdapter(orders.take(5).toMutableList()) {}
        }
    }

    private fun setupCategoriesList() {
        val categories = CategoryRepository.getAllCategories().toMutableList()
        categoriesList.clear()
        categoriesList.addAll(categories.map { it.name })
        
        categoryAdapter = CategoryAdapter(categories, {}, {})
        rvCategories.layoutManager = LinearLayoutManager(this)
        rvCategories.adapter = categoryAdapter
    }

    private fun setupPostersList() {
        val initialPosters = mutableListOf(
            Poster(1, "Abstract Flow", "Abstract Art", "Modern abstract design", 29.99, ""),
            Poster(2, "Geometric Dreams", "Abstract Art", "Bold geometric patterns", 34.99, ""),
            Poster(3, "Minimal Lines", "Minimalist", "Simple and elegant", 24.99, ""),
            Poster(4, "Clean Space", "Minimalist", "Minimalist perfection", 27.99, "")
        )
        posterAdapter = PosterAdapter(initialPosters, {}, {})
        rvPosters.layoutManager = LinearLayoutManager(this)
        rvPosters.adapter = posterAdapter
    }

    private fun setupOrdersList() {
        rvOrders.layoutManager = LinearLayoutManager(this)
        refreshOrdersList()
    }

    private fun refreshOrdersList() {
        val orders = OrderRepository.getAllOrders().toMutableList()
        orderAdapter = OrderAdapter(orders) {}
        rvOrders.adapter = orderAdapter
    }

    private fun showAddCategoryDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_category, null)
        val dialog = AlertDialog.Builder(this).setView(dialogView).create()
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        val etName = dialogView.findViewById<EditText>(R.id.etCategoryName)
        val etDesc = dialogView.findViewById<EditText>(R.id.etDescription)
        val etImageUrl = dialogView.findViewById<EditText>(R.id.etImageUrl)
        
        dialogView.findViewById<MaterialButton>(R.id.btnAddCategory).setOnClickListener {
            val name = etName.text.toString()
            val imageUrl = etImageUrl.text.toString()
            if (name.isNotEmpty()) {
                val newCategory = Category(System.currentTimeMillis().toInt(), name, etDesc.text.toString(), imageUrl)
                CategoryRepository.addCategory(newCategory)
                categoryAdapter.addCategory(newCategory)
                if (!categoriesList.contains(name)) categoriesList.add(name)
                dialog.dismiss()
            }
        }
        dialogView.findViewById<ImageView>(R.id.btnClose).setOnClickListener { dialog.dismiss() }
        dialog.show()
    }

    private fun showAddPosterDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_poster, null)
        val dialog = AlertDialog.Builder(this).setView(dialogView).create()
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        val etTitle = dialogView.findViewById<EditText>(R.id.etPosterTitle)
        val spinnerCategory = dialogView.findViewById<Spinner>(R.id.spinnerCategory)
        val etPrice = dialogView.findViewById<EditText>(R.id.etPrice)
        val etDesc = dialogView.findViewById<EditText>(R.id.etDescription)
        val etImage = dialogView.findViewById<EditText>(R.id.etImageUrl)

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categoriesList)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCategory.adapter = adapter

        dialogView.findViewById<MaterialButton>(R.id.btnAddPoster).setOnClickListener {
            val title = etTitle.text.toString()
            val price = etPrice.text.toString().toDoubleOrNull() ?: 0.0
            if (title.isNotEmpty()) {
                posterAdapter.addPoster(Poster(
                    System.currentTimeMillis().toInt(),
                    title,
                    spinnerCategory.selectedItem.toString(),
                    etDesc.text.toString(),
                    price,
                    etImage.text.toString()
                ))
                dialog.dismiss()
            }
        }
        dialogView.findViewById<ImageView>(R.id.btnClose).setOnClickListener { dialog.dismiss() }
        dialog.show()
    }
}