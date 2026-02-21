package com.sriram.recipedisplay

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val name = intent.getStringExtra("name")
        val ingredients = intent.getStringArrayListExtra("ingredients")
        val steps = intent.getStringArrayListExtra("steps")

        findViewById<TextView>(R.id.detailTitle).text = name
        findViewById<TextView>(R.id.detailIngredients).text =
            "Ingredients:\n" + ingredients?.joinToString("\n")

        findViewById<TextView>(R.id.detailSteps).text =
            "\nSteps:\n" + steps?.joinToString("\n")
    }
}