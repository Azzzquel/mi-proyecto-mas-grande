package com.example.gorditasappalumno

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProductosAdapter(
    private val listaProductos: List<Producto>,
    private val onCarritoCambiado: (Map<Int, Int>) -> Unit // Evento para avisar a MainActivity
) : RecyclerView.Adapter<ProductosAdapter.ProductoViewHolder>() {

    // Diccionario para guardar: Key = IdProducto, Value = Cantidad elegida
    private val cantidadesSeleccionadas = mutableMapOf<Int, Int>()

    class ProductoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNombre: TextView = view.findViewById(R.id.tvNombreGordita)
        val tvPrecio: TextView = view.findViewById(R.id.tvPrecioGordita)
        val tvCantidad: TextView = view.findViewById(R.id.tvCantidad)
        val btnMas: Button = view.findViewById(R.id.btnMas)
        val btnMenos: Button = view.findViewById(R.id.btnMenos)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductoViewHolder {
        val root = LayoutInflater.from(parent.context).inflate(R.layout.item_producto, parent, false)
        return ProductoViewHolder(root)
    }

    override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
        val producto = listaProductos[position]
        holder.tvNombre.text = producto.nombre
        holder.tvPrecio.text = String.format("$%.2f", producto.precio)

        // Verificamos si ya hay una cantidad guardada en el mapa para este producto
        val cantidadActual = cantidadesSeleccionadas[producto.id_producto] ?: 0
        holder.tvCantidad.text = cantidadActual.toString()

        // Botón MÁS (+)
        holder.btnMas.setOnClickListener {
            val nuevaCantidad = (cantidadesSeleccionadas[producto.id_producto] ?: 0) + 1
            cantidadesSeleccionadas[producto.id_producto] = nuevaCantidad
            holder.tvCantidad.text = nuevaCantidad.toString()
            onCarritoCambiado(cantidadesSeleccionadas) // Notificamos el cambio
        }

        // Botón MENOS (-)
        holder.btnMenos.setOnClickListener {
            val cantidadActualProd = cantidadesSeleccionadas[producto.id_producto] ?: 0
            if (cantidadActualProd > 0) {
                val nuevaCantidad = cantidadActualProd - 1
                if (nuevaCantidad == 0) {
                    cantidadesSeleccionadas.remove(producto.id_producto)
                } else {
                    cantidadesSeleccionadas[producto.id_producto] = nuevaCantidad
                }
                holder.tvCantidad.text = nuevaCantidad.toString()
                onCarritoCambiado(cantidadesSeleccionadas) // Notificamos el cambio
            }
        }
    }

    override fun getItemCount(): Int = listaProductos.size
}