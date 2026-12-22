
package com.campusdigitalfp.filmoteca

import android.os.Bundle
import android.content.Context
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.campusdigitalfp.filmoteca.ui.theme.FilmotecaTheme
import androidx.compose.ui.res.stringResource
import android.content.Intent
import android.net.Uri
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.compose.material3.Scaffold
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.foundation.clickable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FilmotecaTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = Routes.FILM_LIST
                ) {
                    composable(Routes.FILM_LIST) {
                        FilmListScreen(navController)
                    }

                    composable(
                        route = Routes.FILM_DATA_WITH_ARGUMENT,
                        arguments = listOf(
                            navArgument("filmId") {
                                type = NavType.IntType
                            }
                        )
                    ) { backStackEntry ->

                        val filmId = backStackEntry.arguments?.getInt("filmId") ?: 0

                        FilmDataScreen(
                            navController = navController,
                            filmId = filmId
                        )
                    }

                    composable(
                        route = Routes.FILM_EDIT_WITH_ARGUMENT,
                        arguments = listOf(
                            navArgument("filmId") {
                                type = NavType.IntType
                            }
                        )
                    ) { backStackEntry ->

                        val filmId = backStackEntry.arguments?.getInt("filmId") ?: 0

                        FilmEditScreen(
                            navController = navController,
                            filmId = filmId
                        )
                    }

                    composable(Routes.ABOUT) {
                        AboutScreen(navController)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavController) {
    val context = LocalContext.current
    val mensajeToast = stringResource(R.string.toast_unimplemented)
    val asuntoEmail = stringResource(R.string.incidencia_con_filmoteca)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Acerca de")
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
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(R.string.about_author),
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(24.dp))

            Image(
                painter = painterResource(id = R.drawable.filmoteca),
                contentDescription = stringResource(R.string.logo_description),
                modifier = Modifier.size(180.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = {
                abrirPaginaWeb("https://www.google.es", context)
            }) {
                Text(stringResource(R.string.button_website))
            }

            Button(onClick = {
                mandarEmail(
                    context,
                    "eagullof@campusdigitalfp.es",
                    asuntoEmail
                )
            }) {
                Text(stringResource(R.string.button_support))
            }

            Button(onClick = {
                navController.popBackStack()
            }) {
                Text(stringResource(R.string.button_back))
            }
        }
    }
}

    fun showToast(context: Context, message: String) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }

    fun abrirPaginaWeb(url: String, context: Context) {
        val intent = Intent(Intent.ACTION_VIEW).apply {
            data = Uri.parse(url)
        }
        context.startActivity(intent)
    }

    fun mandarEmail(context: Context, email: String, asunto: String) {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:$email")
            putExtra(Intent.EXTRA_SUBJECT, asunto)
        }
        context.startActivity(intent)
    }