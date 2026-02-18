package com.example.posterapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class CartActivity : AppCompatActivity() {

    private lateinit var rvCartItems: RecyclerView
    private lateinit var tvEmptyCart: TextView
    private lateinit var layoutCartContent: View
    private lateinit var tvSubtotal: TextView
    private lateinit var tvTotal: TextView
    private lateinit var tvCartBadge: TextView

    private var cartItems = mutableListOf<CartItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        rvCartItems = findViewById(R.id.rvCartItems)
        tvEmptyCart = findViewById(R.id.tvEmptyCart)
        layoutCartContent = findViewById(R.id.layoutCartContent)
        tvSubtotal = findViewById(R.id.tvSubtotal)
        tvTotal = findViewById(R.id.tvTotal)
        tvCartBadge = findViewById(R.id.tvCartBadge)

        findViewById<View>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<View>(R.id.btnHome).setOnClickListener { finish() }
        findViewById<View>(R.id.btnContinueShopping).setOnClickListener { finish() }
        
        findViewById<MaterialButton>(R.id.btnCheckout).setOnClickListener {
            val intent = Intent(this, CheckoutActivity::class.java)
            startActivity(intent)
        }

        setupCart()
    }

    private fun setupCart() {
        // Mock data
        cartItems.add(CartItem(Poster(1, "Minimal Lines", "Minimalist", "Simple and elegant", 24.99, ""), 1))

        if (cartItems.isEmpty()) {
            tvEmptyCart.visibility = View.VISIBLE
            layoutCartContent.visibility = View.GONE
            tvCartBadge.visibility = View.GONE
        } else {
            tvEmptyCart.visibility = View.GONE
            layoutCartContent.visibility = View.VISIBLE
            tvCartBadge.visibility = View.VISIBLE
            tvCartBadge.text = cartItems.size.toString()
            
            val adapter = CartAdapter(cartItems) {
                updateTotals()
            }
            rvCartItems.layoutManager = LinearLayoutManager(this)
            rvCartItems.adapter = adapter
            updateTotals()
        }
    }

    private fun updateTotals() {
        var subtotal = 0.0
        for (item in cartItems) {
            subtotal += item.poster.price * item.quantity
        }
        val shipping = 9.99
        val total = subtotal + shipping

        tvSubtotal.text = "$${String.format("%.2f", subtotal)}"
        tvTotal.text = "$${String.format("%.2f", total)}"
    }
}