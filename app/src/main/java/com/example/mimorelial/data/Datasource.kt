package com.example.mimorelial.data

import com.example.mimorelial.R

/**
 * Un objeto Singleton que contiene la lista de todos los lugares de Morelia.
 */
object Datasource {

    fun getPlaces(): List<Place> {
        return listOf(
            // --- Cafeterías ---
            Place(
                id = 1,
                name = "Café Michelena",
                description = "Ideal para una tarde tranquila, famoso por su café de olla y ambiente tradicional.",
                image = R.drawable.cafe_michelena,
                category = CategoryType.Cafeterias
            ),
            Place(
                id = 2,
                name = "Café del Centro",
                description = "El sabor de la tradición en un rincón acogedor. Perfecto para leer.",
                image = R.drawable.cafe_centro,
                category = CategoryType.Cafeterias
            ),
            Place(
                id = 3,
                name = "Café Conservatorio",
                description = "Música y buen café se unen cerca del conservatorio. Un lugar con arte.",
                image = R.drawable.cafe_conservatorio,
                category = CategoryType.Cafeterias
            ),

            // --- Restaurantes ---
            Place(
                id = 4,
                name = "San Miguelito",
                description = "Cocina de autor en un ambiente único, famoso por su decoración.",
                image = R.drawable.rest_sanmiguelito,
                category = CategoryType.Restaurantes
            ),
            Place(
                id = 5,
                name = "Los Mirasoles",
                description = "Frente a la plaza, con una vista espectacular y platillos regionales gourmet.",
                image = R.drawable.rest_mirasoles,
                category = CategoryType.Restaurantes
            ),
            Place(
                id = 6,
                name = "Lu Cocina Michoacana",
                description = "Alta cocina regional que redefine los sabores tradicionales.",
                image = R.drawable.rest_lu,
                category = CategoryType.Restaurantes
            ),

            // --- Parques ---
            Place(
                id = 7,
                name = "Jardín de las Rosas",
                description = "Un lugar histórico y tranquilo, rodeado de portales y arte.",
                image = R.drawable.parque_rosas,
                category = CategoryType.Parques
            ),
            Place(
                id = 8,
                name = "Plaza de Armas",
                description = "El corazón de Morelia, con su quiosco y hermosos jardines.",
                image = R.drawable.parque_armas,
                category = CategoryType.Parques
            ),
            Place(
                id = 9,
                name = "Bosque Cuauhtémoc",
                description = "El pulmón de la ciudad, perfecto para un día de campo o ejercicio.",
                image = R.drawable.parque_bosque,
                category = CategoryType.Parques
            )
        )
    }
}