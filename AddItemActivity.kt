package com.example.inventorymanager

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddItemActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_item)

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            Toast.makeText(this, "Item Saved Successfully!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}