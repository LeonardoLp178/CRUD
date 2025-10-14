package com.example.uii_t1_saludos_compose.ui.theme.Componentes

import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.example.uii_t1_saludos_compose.ui.theme.UII_T1_Saludos_ComposeTheme

@Composable
fun TextoEditable(pista:String,variable: MutableState<String>){
    var variable by variable
    //Requiere values y onvalueChange
    TextField(
        value = variable,
        onValueChange = {variable = it},
        placeholder = { Text(text=pista)}
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewTextoEditable(){
    var x = remember { mutableStateOf("") }
    UII_T1_Saludos_ComposeTheme {
        TextoEditable("Ingrese algo", x)
    }
}