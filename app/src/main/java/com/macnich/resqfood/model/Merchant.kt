package com.macnich.resqfood.model

data class Merchant(
    val id: Int,
    val name: String,
    val address:String,
    val distance_km: Double,
    val rating: Double,
)
