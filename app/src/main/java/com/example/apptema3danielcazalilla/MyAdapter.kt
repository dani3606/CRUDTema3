package com.example.apptema3danielcazalilla

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.android.material.button.MaterialButton

class MyAdapter(
    private val items: MutableList<Coche>,
    private val context: Context
) : RecyclerView.Adapter<MyAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titulo: TextView = itemView.findViewById(R.id.txtTitulo)
        val descripcion: TextView = itemView.findViewById(R.id.txtDescripcion)
        val imagen: ImageView = itemView.findViewById(R.id.imgFoto)
        val btnEliminar: MaterialButton = itemView.findViewById(R.id.btnEliminar)
        val btnEditar: MaterialButton = itemView.findViewById(R.id.btnEditar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_card, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]

        holder.titulo.text = item.titulo
        holder.descripcion.text = item.descripcion

        Glide.with(holder.itemView.context)
            .load(item.imagenUrl)
            .into(holder.imagen)

        // Eliminar
        holder.btnEliminar.setOnClickListener {
            val pos = holder.adapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                items.removeAt(pos)
                notifyItemRemoved(pos)
                notifyItemRangeChanged(pos, items.size)
            }
        }

        // Editar
        holder.btnEditar.setOnClickListener {
            val pos = holder.adapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                val intent = Intent(context, EditCocheActivity::class.java).apply {
                    putExtra("pos", pos)
                    putExtra("titulo", item.titulo)
                    putExtra("descripcion", item.descripcion)
                    putExtra("imagen", item.imagenUrl)
                }
                // Necesitamos iniciar el activity para resultado
                (context as Tienda).startActivityForResult(intent, 200)
            }
        }
    }

    override fun getItemCount(): Int = items.size
}
