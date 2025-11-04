package com.example.huerto_hogar_ev2.data.model

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val imageResId: Int,
    val description: String,
    val stock: Int
)
