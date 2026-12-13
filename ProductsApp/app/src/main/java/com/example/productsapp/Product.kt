package com.example.productsapp

data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double
)

data class ProductsResponse(
    val products: List<Product>
)