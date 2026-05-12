package com.example.minigroceryapp.model

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val imageUrl: String,
    val category: String,
    var quantityInCart: Int = 0
)
