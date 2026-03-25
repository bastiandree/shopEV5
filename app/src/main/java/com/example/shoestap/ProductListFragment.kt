package com.example.shoestap

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProductListFragment : Fragment(R.layout.fragment_products), ShoeContract.View {

    private lateinit var presenter: ShoePresenter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        presenter = ShoePresenter(this)
        presenter.getProducts()
    }

    override fun showProducts(products: List<Item>) {
        val recyclerView = view?.findViewById<RecyclerView>(R.id.rvProducts)
        recyclerView?.layoutManager = GridLayoutManager(context, 2)
        recyclerView?.adapter = ShoeAdapter(products) { item ->
            presenter.onProductSelected(item)
        }
    }

    override fun navigateToDetail(item: Item) {
        val bundle = Bundle().apply {
            putInt("id", item.id)
            putString("nombre", item.nombre)
            putFloat("precio", item.precio.toFloat())
            putString("imagen", item.imagen)
        }
        findNavController().navigate(R.id.action_productListFragment_to_detailFragment, bundle)
    }
}