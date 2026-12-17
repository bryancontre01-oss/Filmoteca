package com.campusdigitalfp.filmoteca

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun FilmDataScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Datos de la película")

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = {
            navController.navigate(Routes.FILM_DATA)
        }) {
            Text("Ver película relacionada")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            navController.navigate(Routes.FILM_EDIT)
        }) {
            Text("Editar película")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            navController.navigate(Routes.FILM_LIST) {
                popUpTo(Routes.FILM_LIST) {
                    inclusive = false
                }
                launchSingleTop = true
            }
        }) {
            Text("Volver a la principal")
        }
    }
}