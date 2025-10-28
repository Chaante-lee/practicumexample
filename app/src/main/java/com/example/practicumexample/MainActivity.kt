package com.example.practicumexample

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Parallel arrays for storing packing data
    private val itemNames = ArrayList<String>()
    private val categories = ArrayList<String>()
    private val quantities = ArrayList<Int>()
    private val comments = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnAdd: Button = findViewById(R.id.btnAdd)
        val btnViewList: Button = findViewById(R.id.btnViewList)
        val btnExit: Button = findViewById(R.id.btnExit)

        btnAdd.setOnClickListener { showAddItemDialog() }

        btnViewList.setOnClickListener {
            val intent = Intent(this, PackingListActivity::class.java)
            intent.putStringArrayListExtra("ITEM_NAMES", itemNames)
            intent.putStringArrayListExtra("CATEGORIES", categories)
            intent.putIntegerArrayListExtra("QUANTITIES", ArrayList(quantities))
            intent.putStringArrayListExtra("COMMENTS", comments)
            startActivity(intent)
        }

        btnExit.setOnClickListener { finish() }
    }

    private fun showAddItemDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialogue_add_item, null)
        val dialog = AlertDialog.Builder(this)
            .setTitle("Add to Packing List")
            .setView(dialogView)
            .setPositiveButton("Add") { _, _ ->
                val nameInput = dialogView.findViewById<EditText>(R.id.etItemName)
                val categoryInput = dialogView.findViewById<EditText>(R.id.etCategory)
                val quantityInput = dialogView.findViewById<EditText>(R.id.etQuantity)
                val commentInput = dialogView.findViewById<EditText>(R.id.etComment)

                val name = nameInput.text.toString().trim()
                val category = categoryInput.text.toString().trim()
                val quantityStr = quantityInput.text.toString().trim()
                val comment = commentInput.text.toString().trim()

                if (name.isEmpty() || category.isEmpty() || quantityStr.isEmpty() || comment.isEmpty()) {
                    Toast.makeText(this, "Please fill in all fields.", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                val quantity = quantityStr.toIntOrNull()
                if (quantity == null || quantity <= 0) {
                    Toast.makeText(this, "Quantity must be a positive number.", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                itemNames.add(name)
                categories.add(category)
                quantities.add(quantity)
                comments.add(comment)

                Toast.makeText(this, "Item added successfully!", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .create()
        dialog.show()
    }
}
