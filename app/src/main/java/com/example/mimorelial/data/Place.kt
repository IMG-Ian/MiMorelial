package com.example.mimorelial.data

import androidx.annotation.DrawableRes


enum class CategoryType {
    Cafeterias,
    Restaurantes,
    Parques
}

data class Place(
    val id: Int,
    val name: String,
    val description: String,
    @DrawableRes val image: Int, // Usará un ID de tu carpeta 'drawable'
    val category: CategoryType
)