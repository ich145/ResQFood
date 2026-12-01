package com.macnich.resqfood.model

data class Order(
    val id: Int,
    val foodName: String,
    val merchantName: String,
    val quantity: Int,
    val totalPrice: Int,
    val pickupTime: String,
    val status: String
)

