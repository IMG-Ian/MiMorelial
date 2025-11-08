package com.example.mimorelial.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mimorelial.data.CategoryType
import com.example.mimorelial.data.Place

object AppDestinations {
    const val CATEGORY_LIST = "categoryList"
    const val PLACE_LIST = "placeList"
    const val PLACE_DETAIL = "placeDetail"
}


@Composable
fun AppScreenCompact(
    uiState: AppUiState,
    onCategoryClick: (CategoryType) -> Unit,
    onPlaceClick: (Place) -> Unit,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = AppDestinations.CATEGORY_LIST
    ) {

        composable(AppDestinations.CATEGORY_LIST) {
            CategoryListScreen(
                categories = CategoryType.values().toList(),
                onCategoryClick = { category ->
                    onCategoryClick(category) // Actualiza el ViewModel
                    navController.navigate(AppDestinations.PLACE_LIST) // Navega
                }
            )
        }


        composable(AppDestinations.PLACE_LIST) {
            PlaceListScreen(
                places = uiState.currentCategoryPlaces,
                onPlaceClick = { place ->
                    onPlaceClick(place) // Actualiza el ViewModel
                    navController.navigate(AppDestinations.PLACE_DETAIL) // Navega
                },
                onBackPressed = { navController.popBackStack() } // Botón de regreso
            )
        }

        // --- Pantalla 3: Detalle del Lugar ---
        composable(AppDestinations.PLACE_DETAIL) {
            uiState.currentPlace?.let {
                PlaceDetailScreen(
                    place = it,
                    onBackPressed = { navController.popBackStack() } // Botón de regreso
                )
            }
        }
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryListScreen(
    categories: List<CategoryType>,
    onCategoryClick: (CategoryType) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Mi Morelia",
                style = MaterialTheme.typography.displaySmall,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
        items(categories) { category ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                onClick = { onCategoryClick(category) },
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    text = category.name,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(24.dp)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaceListScreen(
    places: List<Place>,
    onPlaceClick: (Place) -> Unit,
    onBackPressed: (() -> Unit)? = null, // Hacemos el botón de regreso opcional
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            // La barra superior solo muestra el botón de regreso si "onBackPressed" existe
            if (onBackPressed != null) {
                CenterAlignedTopAppBar(
                    title = { Text(places.firstOrNull()?.category?.name ?: "Lugares") },
                    navigationIcon = {
                        IconButton(onClick = onBackPressed) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar")
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = modifier.padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(places) { place ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onPlaceClick(place) },
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = place.image),
                            contentDescription = null,
                            modifier = Modifier.height(60.dp).width(60.dp),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(Modifier.width(16.dp))
                        Text(text = place.name, style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaceDetailScreen(
    place: Place,
    onBackPressed: (() -> Unit)? = null, // Hacemos el botón de regreso opcional
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            // La barra superior solo muestra el botón de regreso si "onBackPressed" existe
            if (onBackPressed != null) {
                CenterAlignedTopAppBar(
                    title = { Text(place.name) },
                    navigationIcon = {
                        IconButton(onClick = onBackPressed) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar")
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                )
            }
        }
    ) { padding ->
        Column(
            modifier = modifier.padding(padding).padding(16.dp)
        ) {
            Image(
                painter = painterResource(id = place.image),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(250.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = place.name,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = place.description,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}