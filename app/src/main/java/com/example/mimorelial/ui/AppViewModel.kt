package com.example.mimorelial.ui

import androidx.lifecycle.ViewModel
import com.example.mimorelial.data.CategoryType
import com.example.mimorelial.data.Datasource
import com.example.mimorelial.data.Place
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AppViewModel : ViewModel() {

    // El _uiState privado y mutable
    private val _uiState = MutableStateFlow(AppUiState.getInitialState())
    // El uiState público y de solo lectura
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()


    fun updateCurrentCategory(category: CategoryType) {
        _uiState.update { currentState ->
            val places = Datasource.getPlaces().filter { it.category == category }
            currentState.copy(
                currentCategory = category,
                currentCategoryPlaces = places,
                currentPlace = places.first(), // Selecciona el primer lugar de esa categoría por defecto
                isShowingHomepage = false // Ya no está en la "home"
            )
        }
    }


    fun updateCurrentPlace(place: Place) {
        _uiState.update { currentState ->
            currentState.copy(
                currentPlace = place,
                isShowingHomepage = false // Muestra el detalle
            )
        }
    }


    fun navigateToPlacesList() {
        _uiState.update { currentState ->
            currentState.copy(
                currentPlace = currentState.currentCategoryPlaces.first() // Resetea al primer lugar
            )
        }
    }


    fun navigateToCategoryList() {
        _uiState.update { currentState ->
            currentState.copy(
                isShowingHomepage = true // Vuelve a mostrar la "home" de categorías
            )
        }
    }
}