
package com.example.fefustore
data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Int,
    val imageUrl: String,
    val category: String,
    val sizes: List<String> = listOf("XXS", "XS", "S", "M", "L", "XL"),
    val isNew: Boolean = false
)

data class CartItem(
    val product: Product,
    val size: String,
    val color: String = "Серый",
    val quantity: Int = 1
)