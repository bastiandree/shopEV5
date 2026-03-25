package com.example.shoestap

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class ShoeAdapter(
    private val items: List<Item>,
    private val onClick: (Item) -> Unit // Callback para navegar al detalle
) : RecyclerView.Adapter<ShoeAdapter.ViewHolder>() {

    // Vincular las vistas del diseño item_shoe.xml
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgShoe)
        val name: TextView = view.findViewById(R.id.txtName)
        val price: TextView = view.findViewById(R.id.txtPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // Inflar el layout de la tarjeta del producto
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_shoe, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.name.text = item.nombre
        holder.price.text = "$ ${item.precio}"

        // Cargar imagen desde URL con Glide
        Glide.with(holder.itemView.context)
            .load(item.imagen)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .into(holder.img)

        // Configurar clic para ver detalle del producto
        holder.itemView.setOnClickListener { onClick(item) }
    }

    override fun getItemCount(): Int = items.size
}