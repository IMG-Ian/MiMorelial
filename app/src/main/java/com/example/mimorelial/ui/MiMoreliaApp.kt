package com.example.mimorelial.ui

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel



@Composable
fun MiMoreliaApp(
    windowWidthSizeClass: WindowWidthSizeClass
) {
    val viewModel: AppViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    val isExpanded = windowWidthSizeClass == WindowWidthSizeClass.Expanded

    if (isExpanded) {
        AppScreenExpanded(
            uiState = uiState,
            onCategoryClick = { category ->
                viewModel.updateCurrentCategory(category)
            },
            onPlaceClick = { place ->
                viewModel.updateCurrentPlace(place)
            }
        )
    } else {

        AppScreenCompact(
            uiState = uiState,
            onCategoryClick = { category ->
                viewModel.updateCurrentCategory(category)
            },
            onPlaceClick = { place ->
                viewModel.updateCurrentPlace(place)
            }
        )

    }
}