package com.example.shoestap

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide

class DetailFragment : Fragment(R.layout.fragment_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val id = arguments?.getInt("id") ?: 0
        val nombre = arguments?.getString("nombre") ?: ""

        val precio = arguments?.getFloat("precio")?.toDouble() ?: 0.0
        val imagenUrl = arguments?.getString("imagen") ?: ""


        val imgDetail = view.findViewById<ImageView>(R.id.imgDetail)
        val txtName = view.findViewById<TextView>(R.id.txtDetailName)
        val txtPrice = view.findViewById<TextView>(R.id.txtDetailPrice)
        val btnAdd = view.findViewById<Button>(R.id.btnAddToCart)


        txtName.text = nombre
        txtPrice.text = "Precio: $ $precio"


        Glide.with(this)
            .load(imagenUrl)
            .placeholder(android.R.drawable.ic_menu_report_image)
            .error(android.R.drawable.stat_notify_error)
            .into(imgDetail)


        btnAdd.setOnClickListener {
            val productoParaCarrito = Item(
                id = id,
                nombre = nombre,
                precio = precio,
                imagen = imagenUrl
            )
            CartManager.addToCart(productoParaCarrito)
            Toast.makeText(requireContext(), "$nombre agregado al carrito", Toast.LENGTH_SHORT).show()
        }
    }
}