package com.example.di_ej_app_emociones.ui.theme.ventanas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun IraScreen(onNavigateTo: (String) -> Unit){

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.secondary)
            .padding(24.dp)
    ){

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ){

            Text(
                text ="Ventana de Ira",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary)


            Text(
                text ="Intensidad, pasion, mucha energia.",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.tertiary,
                fontSize = 30.sp

            )

            Button(
                onClick = { onNavigateTo("alegria")},
                modifier = Modifier.align(Alignment.End)

            ) {
                Text("Volvamos a Alegría")
            }
        }
    }

}