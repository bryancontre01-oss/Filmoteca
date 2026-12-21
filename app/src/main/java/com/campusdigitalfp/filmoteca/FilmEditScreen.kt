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
import android.app.Activity

@Composable
fun FilmEditScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Editando película")

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = {
            navController.previousBackStackEntry
                ?.savedStateHandle
                ?.set("resultado_edicion", Activity.RESULT_OK)

            navController.popBackStack()
        }) {
            Text("Guardar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            navController.previousBackStackEntry
                ?.savedStateHandle
                ?.set("resultado_edicion", Activity.RESULT_CANCELED)

            navController.popBackStack()
        }) {
            Text("Cancelar")
        }
    }
}