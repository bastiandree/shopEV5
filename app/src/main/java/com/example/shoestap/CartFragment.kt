package com.example.shoestap

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartFragment : Fragment(R.layout.fragment_cart) {

    private lateinit var adapter: CartAdapter
    private lateinit var txtTotal: TextView
    private lateinit var txtVacio: TextView
    private lateinit var btnVaciar: Button
    private lateinit var btnFinalizar: Button
    private lateinit var rvCart: RecyclerView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        txtTotal = view.findViewById(R.id.txtTotalCarrito)
        txtVacio = view.findViewById(R.id.txtVacio)
        btnVaciar = view.findViewById(R.id.btnVaciarCarrito)
        btnFinalizar = view.findViewById(R.id.btnFinalizarCompra)
        rvCart = view.findViewById(R.id.rvCart)

        adapter = CartAdapter(CartManager.getCartItems().toMutableList()) {
            actualizarInterfaz()
        }

        rvCart.layoutManager = LinearLayoutManager(requireContext())
        rvCart.adapter = adapter

        btnVaciar.setOnClickListener { mostrarConfirmacionVaciar() }

        // CORRECCIÓN: Ahora este botón solo navega, no muestra el diálogo de éxito aquí
        btnFinalizar.setOnClickListener {
            findNavController().navigate(R.id.action_cartFragment_to_checkoutFragment)
        }

        actualizarInterfaz()
    }

    private fun mostrarConfirmacionVaciar() {
        AlertDialog.Builder(requireContext())
            .setTitle("¿Vaciar carrito?")
            .setMessage("Se eliminarán todos los productos.")
            .setPositiveButton("Sí") { _, _ ->
                CartManager.clearCart()
                actualizarInterfaz()
            }
            .setNegativeButton("No", null)
            .show()
    }


    fun actualizarInterfaz() {
        val items = CartManager.getCartItems()
        adapter.updateData(items)

        val sumaTotal = items.sumOf { producto ->
            producto.precio * producto.cantidad
        }

        txtTotal.text = "Total: $ $sumaTotal"

        if (items.isEmpty()) {
            txtVacio.visibility = View.VISIBLE
            rvCart.visibility = View.GONE
            btnVaciar.isEnabled = false
            btnFinalizar.isEnabled = false
            txtTotal.text = "Total: $ 0.0"
        } else {
            txtVacio.visibility = View.GONE
            rvCart.visibility = View.VISIBLE
            btnVaciar.isEnabled = true
            btnFinalizar.isEnabled = true
        }
    }
}