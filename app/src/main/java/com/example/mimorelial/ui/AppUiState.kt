package com.example.mimorelial.ui

import com.example.mimorelial.data.CategoryType
import com.example.mimorelial.data.Datasource
import com.example.mimorelial.data.Place


data class AppUiState(
    // La lista de lugares para la categoría actual
    val currentCategoryPlaces: List<Place> = emptyList(),

    // La categoría que está seleccionada actualmente
    val currentCategory: CategoryType = CategoryType.Cafeterias, // Valor inicial

    // El lugar que está seleccionado actualmente
    val currentPlace: Place? = null,

    // Para pantallas grandes, ¿está mostrando solo la lista o también el detalle?
    // (True = Muestra la pantalla inicial de categorías en modo compacto)
    val isShowingHomepage: Boolean = true
) {

    companion object {
        fun getInitialState(): AppUiState {
            val initialCategory = CategoryType.Cafeterias
            val initialPlaces = Datasource.getPlaces().filter { it.category == initialCategory }
            return AppUiState(
                currentCategory = initialCategory,
                currentCategoryPlaces = initialPlaces,
                currentPlace = initialPlaces.firstOrNull(),
                isShowingHomepage = true
            )
        }
    }
}