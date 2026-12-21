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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import android.app.Activity
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.padding

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmDataScreen(navController: NavController, filmName: String) {
    var resultado by remember { mutableStateOf("") }

    val backStackEntry by navController.currentBackStackEntryAsState()

    LaunchedEffect(backStackEntry) {
        val codigoResultado = backStackEntry
            ?.savedStateHandle
            ?.get<Int>("resultado_edicion")

        if (codigoResultado == Activity.RESULT_OK) {
            resultado = "La película ha sido modificada."
        } else if (codigoResultado == Activity.RESULT_CANCELED) {
            resultado = "Se han descartado los cambios."
        }

        backStackEntry?.savedStateHandle?.remove<Int>("resultado_edicion")
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Datos de la película")
                },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Datos de la película: $filmName")
            Text(resultado)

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
}