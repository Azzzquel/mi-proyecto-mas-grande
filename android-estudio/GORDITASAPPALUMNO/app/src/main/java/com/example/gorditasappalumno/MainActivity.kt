package com.example.gorditasappalumno

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var rvMenu: RecyclerView
    private lateinit var adapter: ProductosAdapter
    private lateinit var btnVerPedido: ExtendedFloatingActionButton

    // Aquí guardaremos el mapa global de los productos que el alumno va seleccionando
    private var carritoActual: Map<Int, Int> = emptyMap()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvMenu = findViewById(R.id.rvMenu)
        rvMenu.layoutManager = LinearLayoutManager(this)

        // Vincular el nuevo botón flotante
        btnVerPedido = findViewById(R.id.btnVerPedido)
        btnVerPedido.text = "Ver Pedido (0)"

        // Configurar la acción del botón flotante
        btnVerPedido.setOnClickListener {
            if (carritoActual.isEmpty()) {
                Toast.makeText(this, "El carrito está vacío. Agrega unas gorditas primero.", Toast.LENGTH_SHORT).show()
            } else {
                mostrarDialogoDatosAlumno()
            }
        }

        cargarMenuDesdeAPI()
    }

    fun cargarMenuDesdeAPI() {
        RetrofitClient.instance.getProductos().enqueue(object : Callback<List<Producto>> {
            override fun onResponse(call: Call<List<Producto>>, response: Response<List<Producto>>) {
                if (response.isSuccessful) {
                    val listaDeGorditas = response.body()

                    if (listaDeGorditas == null) {
                        Toast.makeText(this@MainActivity, "Servidor respondió bien, pero el cuerpo vino NULL", Toast.LENGTH_LONG).show()
                    } else if (listaDeGorditas.isEmpty()) {
                        Toast.makeText(this@MainActivity, "Tu tabla de SQL Server tiene 0 productos guardados", Toast.LENGTH_LONG).show()
                    } else {
                        // Le pasamos la lista Y el bloque de código para capturar los cambios
                        adapter = ProductosAdapter(listaDeGorditas) { carritoCambiado ->
                            carritoActual = carritoCambiado

                            // Calculamos el total de piezas pedidas para actualizar el texto del botón
                            val totalPiezas = carritoActual.values.sum()
                            btnVerPedido.text = "Ver Pedido ($totalPiezas)"
                        }
                        rvMenu.adapter = adapter
                        Toast.makeText(this@MainActivity, "¡Éxito! Cargados ${listaDeGorditas.size} productos", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@MainActivity, "Error Código: ${response.code()}", Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(call: Call<List<Producto>>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Fallo total: ${t.localizedMessage}", Toast.LENGTH_LONG).show()
            }
        })
    }

    // Ventana emergente para capturar los datos del Alumno
    private fun mostrarDialogoDatosAlumno() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Confirmar Orden")

        // Creamos una mini interfaz de forma dinámica con dos inputs de texto
        val inflater = LayoutInflater.from(this)
        val vistaDialogo = inflater.inflate(android.R.layout.activity_list_item, null) // Contenedor básico genérico

        // Forma rápida y limpia: Usamos un Layout vertical con dos EditTexts
        val layout = android.widget.LinearLayout(this).apply {
            orientation = android.widget.LinearLayout.VERTICAL
            setPadding(50, 40, 50, 10)
        }

        val etNombre = EditText(this).apply { hint = "Nombre Completo del Alumno" }
        val etTelefono = EditText(this).apply { hint = "Teléfono celular" }

        layout.addView(etNombre)
        layout.addView(etTelefono)
        builder.setView(layout)

        builder.setPositiveButton("Enviar Pedido") { _, _ ->
            val nombre = etNombre.text.toString().trim()
            val telefono = etTelefono.text.toString().trim()

            if (nombre.isEmpty() || telefono.isEmpty()) {
                Toast.makeText(this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show()
            } else {
                enviarPedidoAlBackend(nombre, telefono)
            }
        }

        builder.setNegativeButton("Cancelar", null)
        builder.show()
    }

    // POST: Enviar el JSON estructurado hacia C#
    private fun enviarPedidoAlBackend(nombre: String, telefono: String) {
        // Mapeamos el mapa actual de Kotlin a la lista de DetalleDTO que espera tu API
        val listaDetalles = carritoActual.map { (idProducto, cantidad) ->
            DetalleDTO(idProducto = idProducto, cantidad = cantidad)
        }

        // Creamos el objeto gordo con la cabecera y el array de productos
        val nuevoPedido = PedidoDTO(
            nombreAlumno = nombre,
            telefonoAlumno = telefono,
            productos = listaDetalles
        )

        // Hacemos el disparo por POST
        RetrofitClient.instance.crearPedido(nuevoPedido).enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@MainActivity, "¡Pedido registrado con éxito en el Tec!", Toast.LENGTH_LONG).show()

                    // Limpiamos el carrito local para el siguiente pedido
                    carritoActual = emptyMap()
                    btnVerPedido.text = "Ver Pedido (0)"
                    cargarMenuDesdeAPI() // Recargamos para resetear las cantidades en pantalla
                } else {
                    Toast.makeText(this@MainActivity, "Error al enviar orden: Código ${response.code()}", Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(call: Call<Void>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Error de red al mandar pedido: ${t.localizedMessage}", Toast.LENGTH_LONG).show()
            }
        })
    }
}