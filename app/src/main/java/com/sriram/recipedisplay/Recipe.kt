package com.sriram.recipedisplay

data class Recipe(
    val name: String,
    val image: String,
    val ingredients: List<String>,
    val steps: List<String>
)