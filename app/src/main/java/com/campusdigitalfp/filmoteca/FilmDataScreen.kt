
package com.campusdigitalfp.filmoteca

import android.app.Activity
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilmDataScreen(navController: NavController, filmName: String) {

    var resultado by remember { mutableStateOf("") }

    val backStackEntry by navController.currentBackStackEntryAsState()
    val context = LocalContext.current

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
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            Image(
                painter = painterResource(id = R.drawable.proyecto_salvacion),
                contentDescription = "Cartel de Proyecto Salvación",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("Nombre: Proyecto Salvación")

            Text("Director: Phil Lord y Christopher Miller")

            Text("Año de estreno: 2026")

            Text("Género: Ciencia ficción")

            Text("Formato: Digital")

            Spacer(modifier = Modifier.height(12.dp))

            Text("Notas: Película seleccionada para la práctica.")

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {
                val intent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.imdb.com/title/tt12042730/")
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
