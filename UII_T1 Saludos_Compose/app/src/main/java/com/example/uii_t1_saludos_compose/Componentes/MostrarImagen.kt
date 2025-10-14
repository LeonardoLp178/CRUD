package com.example.uii_t1_saludos_compose.ui.theme.Componentes

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

@Composable
fun MostrarImagen(imagen: Int, desc: String){
    Image(
        painter = painterResource(id = imagen),
        contentDescription = desc,
        alignment = Alignment.Center,
        contentScale = ContentScale.Fit
    )
}