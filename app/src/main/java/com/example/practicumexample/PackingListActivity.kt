package com.example.practicumexample

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PackingListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_packing_list)

        val listView: ListView = findViewById(R.id.listView)
        val btnShowAll: Button = findViewById(R.id.btnShowAll)
        val btnShowMultiple: Button = findViewById(R.id.btnShowMultiple)
        val btnBack: Button = findViewById(R.id.btnBack)

        val itemNames = intent.getStringArrayListExtra("ITEM_NAMES") ?: arrayListOf()
        val categories = intent.getStringArrayListExtra("CATEGORIES") ?: arrayListOf()
        val quantities = intent.getIntegerArrayListExtra("QUANTITIES") ?: arrayListOf()
        val comments = intent.getStringArrayListExtra("COMMENTS") ?: arrayListOf()

        fun displayList(filterMultiple: Boolean = false) {
            val displayList = ArrayList<String>()
            for (i in itemNames.indices) {
                if (!filterMultiple || quantities[i] >= 2) {
                    displayList.add(
                        "Item: ${itemNames[i]}\n" +
                                "Category: ${categories[i]}\n" +
                                "Quantity: ${quantities[i]}\n" +
                                "Comments: ${comments[i]}"
                    )
                }
            }
            val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, displayList)
            listView.adapter = adapter
        }

        btnShowAll.setOnClickListener { displayList(false) }
        btnShowMultiple.setOnClickListener { displayList(true) }
        btnBack.setOnClickListener { finish() }
    }
}
