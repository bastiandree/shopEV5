package com.example.shoestap

data class Item(
    val id: Int,
    val nombre: String,
    val precio: Double,
    val imagen: String,
    var cantidad: Int = 1
)