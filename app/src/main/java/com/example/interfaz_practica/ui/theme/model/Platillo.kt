package com.example.interfaz_practica.ui.theme.model

import android.net.Uri

data class Platillo(
    val nombre: String,
    val precio: String,
    val descripcion: String,
    val imagenUri: Uri?
)