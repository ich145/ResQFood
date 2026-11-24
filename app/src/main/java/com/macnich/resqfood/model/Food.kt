package com.macnich.resqfood.model

data class Food(
    val id: Int,
    val name: String,
    val description: String,
    val price: Int,
    val originalPrice: Int,
    val quantity: Int,
    val imageUrl: String,
    val location: String
)
