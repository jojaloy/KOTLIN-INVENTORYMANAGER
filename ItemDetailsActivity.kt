package com.example.inventorymanager

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ItemDetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_item_details)

        val name = intent.getStringExtra("name")
        val quantity = intent.getIntExtra("quantity", 0)
        val price = intent.getDoubleExtra("price", 0.0)

        findViewById<TextView>(R.id.tvName).text = name
        findViewById<TextView>(R.id.tvQuantity).text = "Qty: $quantity"
        findViewById<TextView>(R.id.tvPrice).text = "₱$price"

        findViewById<Button>(R.id.btnEdit).setOnClickListener {
            startActivity(Intent(this, AddItemActivity::class.java))
        }
        findViewById<Button>(R.id.btnDelete).setOnClickListener {
            Toast.makeText(this, "Item Deleted", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}