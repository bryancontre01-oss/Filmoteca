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
import android.net.Uri

@Composable
fun FilmDataScreen(navController: NavController, filmName: String) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Datos de la película: $filmName")

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = {
            navController.navigate(
                "filmData/${Uri.encode("Película relacionada")}"
            )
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