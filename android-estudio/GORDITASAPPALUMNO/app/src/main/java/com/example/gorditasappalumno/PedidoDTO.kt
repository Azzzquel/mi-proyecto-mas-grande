package com.example.gorditasappalumno

import com.google.gson.annotations.SerializedName

data class PedidoDTO(
    @SerializedName("nombre_alumno")
    val nombreAlumno: String,

    @SerializedName("telefono_alumno")
    val telefonoAlumno: String,

    @SerializedName("productos")
    val productos: List<DetalleDTO>
)

data class DetalleDTO(
    @SerializedName("id_producto")
    val idProducto: Int,

    @SerializedName("cantidad")
    val cantidad: Int
)