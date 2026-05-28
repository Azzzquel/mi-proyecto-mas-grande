package com.example.gorditasappalumno

import com.google.gson.annotations.SerializedName

data class Producto(
    @SerializedName("id_producto")
    val id_producto: Int, // Cambiado 'int' por 'Int' con mayúscula

    @SerializedName("nombre")
    val nombre: String,

    @SerializedName("precio")
    val precio: Double,

    @SerializedName("disponible")
    val disponible: Boolean
)