package com.example.shoestap

class ShoePresenter(private val view: ShoeContract.View) : ShoeContract.Presenter {

    override fun getProducts() {

        val list = ShoeRepository.returnShoeList()

        view.showProducts(list)
    }

    override fun onProductSelected(item: Item) {

        view.navigateToDetail(item)
    }
}