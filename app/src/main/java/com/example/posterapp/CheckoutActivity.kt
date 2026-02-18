package com.example.posterapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class CheckoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        findViewById<View>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<View>(R.id.btnHome).setOnClickListener { goToMain() }

        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPhoneNumber = findViewById<EditText>(R.id.etPhoneNumber)
        val etAddress = findViewById<EditText>(R.id.etAddress)
        val etCity = findViewById<EditText>(R.id.etCity)
        val etState = findViewById<EditText>(R.id.etState)
        val etZipCode = findViewById<EditText>(R.id.etZipCode)
        val etCardNumber = findViewById<EditText>(R.id.etCardNumber)
        val etCardName = findViewById<EditText>(R.id.etCardName)
        val etExpiry = findViewById<EditText>(R.id.etExpiry)
        val etCvv = findViewById<EditText>(R.id.etCvv)

        val btnPlaceOrder = findViewById<MaterialButton>(R.id.btnPlaceOrder)
        btnPlaceOrder.setOnClickListener {
            if (validateFields(etFullName, etEmail, etPhoneNumber, etAddress, etCity, etState, etZipCode, etCardNumber, etCardName, etExpiry, etCvv)) {
                
                // Save Order to a global list so Admin can see it
                val newOrder = Order(
                    id = System.currentTimeMillis().toString(),
                    customerName = etFullName.text.toString(),
                    date = "2/16/2026", // Mock date
                    itemsCount = 1, // Mock count
                    address = "${etAddress.text}, ${etCity.text}, ${etState.text}",
                    totalPrice = 39.98, // Mock total
                    status = "pending",
                    paymentStatus = "paid"
                )
                OrderRepository.addOrder(newOrder)

                Toast.makeText(this, "Order Placed Successfully!", Toast.LENGTH_LONG).show()
                
                val intent = Intent(this, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            } else {
                Toast.makeText(this, "Please fill in all details", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun validateFields(vararg editTexts: EditText): Boolean {
        var isValid = true
        for (et in editTexts) {
            if (et.text.toString().trim().isEmpty()) {
                et.error = "This field is required"
                isValid = false
            }
        }
        return isValid
    }

    private fun goToMain() {
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }
}