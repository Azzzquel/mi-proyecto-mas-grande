package com.example.gorditasappalumno

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST
interface ApiService {
    // Saltamos la advertencia de Ngrok
    @Headers("ngrok-skip-browser-warning: true")
    // Dejamos solo la ruta final, Retrofit ya conoce la base
    @GET("api/Productos")
    fun getProductos(): Call<List<Producto>>

    @Headers("ngrok-skip-browser-warning: true")
    @POST("api/Pedidos")
    fun crearPedido(@Body pedido: PedidoDTO): Call<Void>
}