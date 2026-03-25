package com.example.shoestap

object ShoeRepository {
    fun returnShoeList(): List<Item> {
        return listOf(
            Item(1, "Runner Pro 2024", 120.0, "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=500"),
            Item(2, "Classic Street", 85.50, "https://images.unsplash.com/photo-1525966222134-fcfa99b8ae77?w=500"),
            Item(3, "Sport Ultra", 150.0, "https://images.unsplash.com/photo-1595950653106-6c9ebd614d3a?w=500"),
            Item(4, "Casual Soft", 60.0, "https://images.unsplash.com/photo-1560769629-975ec94e6a86?w=500"),
            Item(5, "Adventure Hike", 190.0, "https://images.unsplash.com/photo-1549298916-b41d501d3772?w=500"),
            Item(6, "Urban Style", 75.0, "https://images.unsplash.com/photo-1584466977773-e625c37cdd50?w=500"),
            Item(7, "Elite Performance", 140.0, "https://images.unsplash.com/photo-1608231387042-66d1773070a5?w=500"),
            Item(8, "Retro Low", 55.0, "https://images.unsplash.com/photo-1491553895911-0055eca6402d?w=500"),
            Item(9, "Speed Racer", 110.0, "https://images.unsplash.com/photo-1606107557195-0e29a4b5b4aa?w=500"),
            Item(10, "Cloud Walk", 95.0, "https://images.unsplash.com/photo-1605348532760-6753d2c43329?w=500")
        )
    }
}