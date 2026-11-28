package com.macnich.resqfood.model


data class Food(
    val id: Int,
    val name: String,
    val description: String,
    val category: String,
    val price: Int,
    val originalPrice: Int,
    val quantity: Int,
    val pickupStart: String,
    val pickupEnd: String,
    val imageUrl: String,
    val merchantName: String,
    val location: String
)

