package com.example.tienda.Pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tienda.R

@Composable
fun Detalles(id: Int, navegaAtras:() -> Unit, navegaAConfirmar:() -> Unit){ //parametros: recibe funciones (en gestion de navegacion),estas se hacen cuando se pulsa el boton
    val nombres=listOf("Fotos","Videos", "Clips")
    val precios = listOf("20€", "50€", "15€")

    val descripciones=listOf(
        "Sesion fotografica profesional, en alta resolucion, ideal para eventos o retratos personales. Pack:20 fotos(editadas) ",
        "Toma y edicion de video cinematofrafico con correcion de color y montaje de audio profesional ",
        "Clips cortos optimizados para redes sociales (Reels, TikTok) con transiciones dinamicas. (30s max)"
    )
    val nombreProducto= nombres.getOrElse(id){"Producto"} //el getOrElse usa el id de la navegacion para bujscar el producto en la lista (la de productos)
    val precioProducto = precios.getOrElse(id) { "0€" }
    val descripcionProducto = descripciones.getOrElse(id) { "Sin descripción disponible." }

    val imagenes= listOf(
        R.drawable.fotos,  // Images a usar
        R.drawable.videos,
        R.drawable.clips
    )
    Scaffold(containerColor = MaterialTheme.colorScheme.background) {paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            // IMAGEN
            Image(
                painter = androidx.compose.ui.res.painterResource(id = imagenes[id]),
                contentDescription = "Imagen de $nombreProducto",
                modifier = Modifier
                    .fillMaxWidth() //abarca todo a lo ancho
                    .height(300.dp), // Altura fija para que no ocupe toda la pantalla
                // Esto hace que la imagen se ajuste bien sin deformarse
                contentScale = androidx.compose.ui.layout.ContentScale.Crop
            )
            //contenedor de informacion
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center, //alinea el contenido en el centro vertical de la pantalla
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween, // Separa los elementos al máximo
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    //contenido del texto
                    Text(
                        text = nombreProducto,
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                    Text(
                        text = precioProducto,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.tertiary // Tu color Morado
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))
                //texto de descripcion
                Text(
                    text = descripcionProducto,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.secondary,
                )
                // Empujamos los botones hacia abajo
                Spacer(modifier = Modifier.weight(1f))

                //botones
                Button(
                    onClick = navegaAConfirmar,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.secondary,
                        contentColor = MaterialTheme.colorScheme.onPrimary //letras sobre el boton
                    )
                ) {
                    Text("Comprar ahora")
                }

                TextButton(
                    onClick = navegaAtras,
                    modifier = Modifier.fillMaxWidth()
                ) {
                 Text("Atrás",color=MaterialTheme.colorScheme.secondary)
                }
            }
        }
    }
}