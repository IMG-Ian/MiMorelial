package com.example.mimorelial.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.mimorelial.data.CategoryType
import com.example.mimorelial.data.Place
import androidx.compose.foundation.layout.weight

@Composable
fun AppScreenExpanded(
    uiState: AppUiState,
    onCategoryClick: (CategoryType) -> Unit,
    onPlaceClick: (Place) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier.fillMaxSize()) {

        CategoryListScreen(
            categories = CategoryType.values().toList(),
            onCategoryClick = onCategoryClick,
            modifier = Modifier.weight(1f)
        )


        PlaceListScreen(
            places = uiState.currentCategoryPlaces,
            onPlaceClick = onPlaceClick,
            onBackPressed = null, // No hay botón de regreso en modo tablet
            modifier = Modifier.weight(1.5f)
        )


        uiState.currentPlace?.let {
            PlaceDetailScreen(
                place = it,
                onBackPressed = null, // No hay botón de regreso en modo tablet
                modifier = Modifier.weight(2f)
            )
        }
    }
}