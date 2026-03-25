package com.example.shoestap

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class CheckoutFragment : Fragment(R.layout.fragment_checkout) {

    private lateinit var txtTotal: TextView
    private lateinit var btnPagar: Button

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        txtTotal = view.findViewById(R.id.txtTotalCheckout)
        btnPagar = view.findViewById(R.id.btnConfirmarPago)

        val total = CartManager.getCartItems().sumOf { it.precio * it.cantidad }
        txtTotal.text = "Total a pagar: $ $total"

        btnPagar.setOnClickListener {
            procesarPagoSimulado()
        }
    }

    private fun procesarPagoSimulado() {
        btnPagar.isEnabled = false

        // 1. Mostrar diálogo de "Procesando"
        val dialogProcesando = AlertDialog.Builder(requireContext())
            .setTitle("Procesando Pago")
            .setMessage("Estamos validando tu tarjeta...")
            .setCancelable(false)
            .show()

        // 2. Esperar 3 segundos antes de mostrar el éxito
        Handler(Looper.getMainLooper()).postDelayed({
            dialogProcesando.dismiss()
            mostrarExitoFinal()
        }, 3000)
    }

    private fun mostrarExitoFinal() {
        AlertDialog.Builder(requireContext())
            .setTitle("¡Pago Exitoso!")
            .setMessage("Tu pedido ha sido procesado correctamente.")
            .setCancelable(false)
            .setPositiveButton("Aceptar") { _, _ ->
                CartManager.clearCart()
                // Volvemos a la lista de productos
                findNavController().navigate(R.id.action_checkoutFragment_to_productListFragment)
            }
            .show()
    }
} // <--- Esta es la llave que faltaba en tu error de la línea 75