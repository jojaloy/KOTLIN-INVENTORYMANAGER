package com.example.inventorymanager

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class InventoryListActivity : AppCompatActivity() {

    // Hardcoded mock data
    private val itemList = listOf(
        Item("Gaming Keyboard", 15, 799.0),
        Item("Wireless Mouse", 25, 299.0),
        Item("24-inch Monitor", 10, 5999.0),
        Item("USB-C Cable", 50, 99.0),
        Item("Webcam 1080p", 12, 1200.0)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inventory_list)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // This connects the data to the list
        recyclerView.adapter = ItemAdapter(itemList) { item ->
            val intent = Intent(this, ItemDetailsActivity::class.java)
            intent.putExtra("name", item.name)
            intent.putExtra("quantity", item.quantity)
            intent.putExtra("price", item.price)
            startActivity(intent)
        }
    }
}