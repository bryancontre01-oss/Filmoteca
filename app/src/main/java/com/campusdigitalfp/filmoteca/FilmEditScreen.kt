
package com.campusdigitalfp.filmoteca

import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.foundation.clickable
import android.util.Log

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmEditScreen(navController: NavController, filmId: Int) {
    val TAG = "FilmEditScreen"
    val film = FilmDataSource.films.getOrNull(filmId) ?: return

    var titulo by remember(filmId) { mutableStateOf(film.title ?: "") }
    var director by remember(filmId) { mutableStateOf(film.director ?: "") }
    var anyo by remember(filmId) { mutableStateOf(film.year.toString()) }
    var url by remember(filmId) { mutableStateOf(film.imdbUrl ?: "") }
    var comentarios by remember(filmId) { mutableStateOf(film.comments ?: "") }
    var imagen by remember(filmId) { mutableIntStateOf(film.imageResId) }

    var expandedGenero by remember { mutableStateOf(false) }
    var expandedFormato by remember { mutableStateOf(false) }

    val context = androidx.compose.ui.platform.LocalContext.current

    val generoList = context.resources
        .getStringArray(R.array.genero_list).toList()

    val formatoList = context.resources
        .getStringArray(R.array.formato_list).toList()

    var genero by remember(filmId) { mutableIntStateOf(film.genre) }
    var formato by remember(filmId) { mutableIntStateOf(film.format) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Editar película") },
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

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(imagen),
                    contentDescription = "Cartel de $titulo",
                    modifier = Modifier
                        .weight(1f)
                        .height(150.dp),
                    contentScale = ContentScale.Fit
                )

                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Button(onClick = {}) {
                        Text("Tomar una fotografía")
                    }

                    Button(onClick = {}) {
                        Text("Seleccionar una imagen")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = titulo,
                onValueChange = { titulo = it },
                label = { Text("Título de la película") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = director,
                onValueChange = { director = it },
                label = { Text("Director") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = anyo,
                onValueChange = { anyo = it.filter { caracter -> caracter.isDigit() } },
                label = { Text("Año de estreno") },
                modifier = Modifier.fillMaxWidth()
            )

            ExposedDropdownMenuBox(
                expanded = expandedGenero,
                onExpandedChange = { expandedGenero = !expandedGenero }
            ) {
                OutlinedTextField(
                    value = generoList[genero],
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Género") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedGenero)
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expandedGenero,
                    onDismissRequest = { expandedGenero = false }
                ) {
                    generoList.forEachIndexed { index, opcion ->
                        DropdownMenuItem(
                            text = { Text(opcion) },
                            onClick = {
                                genero = index
                                expandedGenero = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            ExposedDropdownMenuBox(
                expanded = expandedFormato,
                onExpandedChange = { expandedFormato = !expandedFormato }
            ) {
                OutlinedTextField(
                    value = formatoList[formato],
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Formato") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedFormato)
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expandedFormato,
                    onDismissRequest = { expandedFormato = false }
                ) {
                    formatoList.forEachIndexed { index, opcion ->
                        DropdownMenuItem(
                            text = { Text(opcion) },
                            onClick = {
                                formato = index
                                expandedFormato = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = url,
                onValueChange = { url = it },
                label = { Text("Enlace a IMDb") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = comentarios,
                onValueChange = { comentarios = it },
                label = { Text("Comentarios") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {

                film.title = titulo
                film.director = director
                film.year = anyo.toIntOrNull() ?: film.year
                film.imdbUrl = url
                film.imageResId = imagen
                film.comments = comentarios
                film.genre = genero
                film.format = formato
                Log.i(TAG, "Se han guardado los cambios de la película: $titulo")

                navController.previousBackStackEntry
                    ?.savedStateHandle
                    ?.set("resultado_edicion", Activity.RESULT_OK)

                navController.popBackStack()
            }) {
                Text("Guardar")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(onClick = {
                Log.i(TAG, "Se han descartado los cambios de la película: $titulo")
                navController.previousBackStackEntry
                    ?.savedStateHandle
                    ?.set("resultado_edicion", Activity.RESULT_CANCELED)

                navController.popBackStack()
            }) {
                Text("Cancelar")
            }
        }
    }
}
