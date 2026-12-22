
package com.campusdigitalfp.filmoteca

import android.app.Activity
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.foundation.clickable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmDataScreen(navController: NavController, filmId: Int) {

    val film = FilmDataSource.films.getOrNull(filmId)
    val context = LocalContext.current

    if (film == null) {
        Text("Película no encontrada")
        return
    }

    val generoList = context.resources
        .getStringArray(R.array.genero_list).toList()

    val formatoList = context.resources
        .getStringArray(R.array.formato_list).toList()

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
                    Image(
                        painter = painterResource(R.drawable.filmoteca),
                        contentDescription = "Inicio",
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .size(40.dp)
                            .clickable {
                                navController.navigate(Routes.FILM_LIST) {
                                    popUpTo(Routes.FILM_LIST) {
                                        inclusive = false
                                    }
                                    launchSingleTop = true
                                }
                            }
                    )
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(id = film.imageResId),
                contentDescription = film.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("Nombre: ${film.title ?: ""}")
            Text("Director: ${film.director ?: ""}")
            Text("Año de estreno: ${film.year}")
            Text("Género: ${generoList.getOrNull(film.genre) ?: ""}")
            Text("Formato: ${formatoList.getOrNull(film.format) ?: ""}")

            Spacer(modifier = Modifier.height(12.dp))

            Text("Notas: ${film.comments ?: ""}")

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                val intent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(film.imdbUrl ?: "")
                )
                context.startActivity(intent)
            }) {
                Text("Ver en IMDb")
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (resultado.isNotEmpty()) {
                Text(resultado)
                Spacer(modifier = Modifier.height(16.dp))
            }

            Button(onClick = {
                navController.navigate("filmEdit/${film.id}")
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
