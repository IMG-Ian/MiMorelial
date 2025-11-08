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
                currentPlace = places.firstOrNull(),
                isShowingHomepage = false
            )
        }
    }


    fun updateCurrentPlace(place: Place) {
        _uiState.update { currentState ->
            currentState.copy(
                currentPlace = place,
                isShowingHomepage = false
            )
        }
    }


    fun navigateToPlacesList() {
        _uiState.update { currentState ->
            currentState.copy(
                currentPlace = currentState.currentCategoryPlaces.firstOrNull()
            )
        }
    }


    fun navigateToCategoryList() {
        _uiState.update { currentState ->
            currentState.copy(
                isShowingHomepage = true
            )
        }
    }
}