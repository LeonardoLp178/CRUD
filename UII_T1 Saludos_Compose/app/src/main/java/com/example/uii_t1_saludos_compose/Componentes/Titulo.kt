package com.example.uii_t1_saludos_compose.ui.theme.Componentes

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.uii_t1_saludos_compose.ui.theme.UII_T1_Saludos_ComposeTheme

@Composable
fun Titulo(titulo:String){
    //Tipo de componente Texto: requiere la propiedad texto
    Text(
        text = titulo,
        fontSize = 30.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Magenta
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewTitulo(){
    UII_T1_Saludos_ComposeTheme {
        Titulo("Bienvenido a UTEZ")
    }
}