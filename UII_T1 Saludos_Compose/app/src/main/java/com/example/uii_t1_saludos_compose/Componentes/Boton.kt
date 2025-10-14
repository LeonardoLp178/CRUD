package com.example.uii_t1_saludos_compose.ui.theme.Componentes

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color

@Composable
fun Boton(texto:String,varnombre: MutableState<String>,varsaludo: MutableState<String>){
    var varnombre by varnombre
    var varsaludo by varsaludo
    Button(
        onClick = {varsaludo = "ola k ace $varnombre"},
        colors = ButtonDefaults.buttonColors(
            contentColor = Color.Blue
        )
    ) {
    }
}