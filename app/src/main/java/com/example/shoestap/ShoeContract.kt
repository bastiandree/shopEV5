package com.example.shoestap

interface ShoeContract {

    interface View {
        fun showProducts(products: List<Item>)
        fun navigateToDetail(item: Item)
    }

    interface Presenter {
        fun getProducts()
        fun onProductSelected(item: Item)
    }
}