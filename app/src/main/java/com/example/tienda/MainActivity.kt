package com.example.tienda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.tienda.Pantallas.Home
import com.example.tienda.navegacion.GestionNavegacion
import com.example.tienda.ui.theme.TiendaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GestionNavegacion() //Componente que controla que pantalla se ve
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewDeMiTienda() {
    Home (navegaADetalle = {  })
    // Detalles(id = 1, navegaAtras = {}, navegaAConfirmacion = {})
}