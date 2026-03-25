package com.example.shoestap

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class CartAdapter(
    private var items: MutableList<Item>,
    private val onUpdateInterface: () -> Unit // Callback para refrescar el total
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    // Vincular componentes de la fila del carrito
    class CartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgCart: ImageView = view.findViewById(R.id.imgShoe)
        val txtName: TextView = view.findViewById(R.id.txtName)
        val txtPrice: TextView = view.findViewById(R.id.txtPrice)
        val txtQuantity: TextView = view.findViewById(R.id.txtQuantity)
        val btnPlus: ImageButton = view.findViewById(R.id.btnPlus)
        val btnMinus: ImageButton = view.findViewById(R.id.btnMinus)
        val btnDelete: ImageButton = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        // Inflar el diseño del elemento del carrito
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_shoe_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = items[position]

        // Asignar datos y calcular precio por cantidad
        holder.txtName.text = item.nombre
        holder.txtPrice.text = "$ ${item.precio * item.cantidad}"
        holder.txtQuantity.text = item.cantidad.toString()

        // Cargar imagen de internet usando Glide
        Glide.with(holder.itemView.context).load(item.imagen).into(holder.imgCart)

        // Incrementar cantidad y actualizar total
        holder.btnPlus.setOnClickListener {
            item.cantidad++; notifyItemChanged(position); onUpdateInterface()
        }

        // Decrementar cantidad (mínimo 1) y actualizar total
        holder.btnMinus.setOnClickListener {
            if (item.cantidad > 1) { item.cantidad--; notifyItemChanged(position); onUpdateInterface() }
        }

        // Eliminar producto del carrito y refrescar lista
        holder.btnDelete.setOnClickListener {
            CartManager.removeProduct(item)
            items.removeAt(position)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, items.size)
            onUpdateInterface()
        }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<Item>) {
        items = newItems.toMutableList()
        notifyDataSetChanged()
    }
}