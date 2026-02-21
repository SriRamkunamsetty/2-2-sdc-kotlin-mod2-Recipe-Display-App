package com.sriram.recipedisplay

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONArray

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private val recipeList = mutableListOf<Recipe>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recipeRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        loadRecipes()

        recyclerView.adapter = RecipeAdapter(this, recipeList)
    }

    private fun loadRecipes() {

        val jsonString = assets.open("recipes.json")
            .bufferedReader()
            .use { it.readText() }

        val jsonArray = JSONArray(jsonString)

        for (i in 0 until jsonArray.length()) {

            val obj = jsonArray.getJSONObject(i)

            val name = obj.getString("name")
            val image = obj.getString("image")

            val ingredients = mutableListOf<String>()
            val ingredientsArray = obj.getJSONArray("ingredients")

            for (j in 0 until ingredientsArray.length()) {
                ingredients.add(ingredientsArray.getString(j))
            }

            val steps = mutableListOf<String>()
            val stepsArray = obj.getJSONArray("steps")

            for (j in 0 until stepsArray.length()) {
                steps.add(stepsArray.getString(j))
            }

            recipeList.add(Recipe(name, image, ingredients, steps))
        }
    }
}