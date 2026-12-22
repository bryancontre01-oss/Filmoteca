
package com.campusdigitalfp.filmoteca

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.foundation.combinedClickable
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Checkbox
import androidx.compose.runtime.mutableStateListOf

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmListScreen(navController: NavController) {
    var menuExpanded by remember { mutableStateOf(false) }

    var refreshKey by remember { mutableIntStateOf(0) }

    val films = remember(refreshKey) {
        FilmDataSource.films.toList()
    }

    var selectionMode by remember { mutableStateOf(false) }
    val selectedFilms = remember { mutableStateListOf<Film>() }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Filmoteca")
                },
                actions = {
                    if (selectionMode) {
                        IconButton(
                            onClick = {
                                FilmDataSource.deleteFilms(selectedFilms.toList())
                                selectedFilms.clear()
                                selectionMode = false
                                refreshKey++
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Delete,
                                contentDescription = "Borrar películas"
                            )
                        }
                    }
                    IconButton(onClick = {
                        menuExpanded = true
                    }) {
                        Icon(
                            imageVector = Icons.Filled.MoreVert,
                            contentDescription = "Opciones"
                        )
                    }

                    DropdownMenu(
                        expanded = menuExpanded,
                        onDismissRequest = {
                            menuExpanded = false
                        }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Añadir película") },
                            onClick = {
                                FilmDataSource.addDefaultFilm()
                                refreshKey++
                                menuExpanded = false
                            }
                        )

                        DropdownMenuItem(
                            text = { Text("Acerca de") },
                            onClick = {
                                menuExpanded = false
                                navController.navigate(Routes.ABOUT)
                            }
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(12.dp)
        ) {
            items(films) { film ->

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .combinedClickable(
                            onClick = {
                                if (selectionMode) {
                                    if (selectedFilms.contains(film)) {
                                        selectedFilms.remove(film)
                                    } else {
                                        selectedFilms.add(film)
                                    }

                                    if (selectedFilms.isEmpty()) {
                                        selectionMode = false
                                    }
                                } else {
                                    navController.navigate("filmData/${film.id}")
                                }
                            },
                            onLongClick = {
                                selectionMode = true

                                if (!selectedFilms.contains(film)) {
                                    selectedFilms.add(film)
                                }
                            }
                        )
                        .padding(vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (selectionMode) {
                        Checkbox(
                            checked = selectedFilms.contains(film),
                            onCheckedChange = { checked ->
                                if (checked) {
                                    selectedFilms.add(film)
                                } else {
                                    selectedFilms.remove(film)
                                }

                                if (selectedFilms.isEmpty()) {
                                    selectionMode = false
                                }
                            }
                        )
                    }

                    Image(
                        painter = painterResource(id = film.imageResId),
                        contentDescription = film.title,
                        modifier = Modifier.size(70.dp, 90.dp),
                        contentScale = ContentScale.Fit
                    )

                    Column(
                        modifier = Modifier.padding(start = 16.dp),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = film.title ?: "<Sin título>",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(2.dp))

                        Text(
                            text = film.director ?: "",
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}
