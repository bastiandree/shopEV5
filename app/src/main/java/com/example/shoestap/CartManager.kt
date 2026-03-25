package com.example.shoestap

// Gestor global del carrito (Singleton)
object CartManager {
    // Lista privada que contiene los productos agregados
    private val cartList = mutableListOf<Item>()

    // Agrega un producto o aumenta su cantidad si ya existe
    fun addToCart(item: Item) {
        val existingItem = cartList.find { it.id == item.id }
        if (existingItem != null) {
            existingItem.cantidad++
        } else {
            // Aseguramos que inicie con cantidad 1 al entrar al carrito
            item.cantidad = 1
            cartList.add(item)
        }
    }

    // Retorna la lista de productos (Usado en el Adapter y Fragment)
    fun getCartItems(): List<Item> = cartList

    // Elimina un producto específico (Usado en el botón borrar del Adapter)
    fun removeProduct(item: Item) {
        cartList.remove(item)
    }

    // Vacía toda la lista (Usado por el botón VACIAR CARRITO de tu XML)
    fun clearCart() {
        cartList.clear()
    }
}