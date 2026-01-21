package com.example.tienda.Pantallas

import androidx.compose.foundation.Image

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tienda.R
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text

@Composable
fun Home(navegaADetalle: (Int) -> Unit) {
    val productos=listOf("Fotos","Videos", "Clips")
    val precios=listOf("20€","50€","15€")
    val imagenes= listOf(
        R.drawable.fotos,  // Images a usar
        R.drawable.videos,
        R.drawable.clips
    )
    //color para el fondo
    Scaffold(containerColor = MaterialTheme.colorScheme.background) { //es una estructura que permite poner barras superiores, botones flotantes...
        paddingValues ->
        LazyColumn (Modifier.padding(paddingValues).padding(16.dp)) { //lista, si hay 1000 productos solo carga los que se puedan  ver en pantalla
            item{
                Text(
                    text = "Catálogo disponible:",
                    style = MaterialTheme.typography.headlineMedium, //Usamos 'tertiary' porque ahí se guardan las 'letras'
                    color = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
            items(productos.size) {index -> //bucle que recorre la lista de productos
                Card( //card crea el efecto visual de tarjetas para cada producto
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondary
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Row( //row es para poner texto a la izquiera y el boton a la derecha
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        //Imagen
                        Image(
                            //R.drawable.nombre_de_tu_archivo (sin la extensión .png)
                        painter = androidx.compose.ui.res.painterResource(id = imagenes[index]), //la lista de imagenes
                        contentDescription = "Descripción de la imagen",
                        modifier = Modifier
                            .size(90.dp)
                            .padding(end = 16.dp)
                        )
                        //texto
                        Column(modifier = Modifier.weight(1f)) { //column para poner el nombre arriba y el precio abajo
                            Text(
                                text = productos[index],
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onPrimary // Color letras
                            )
                            Text(
                                text = precios[index],
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f) // Letras con transparencia

                            )
                        }
                        //boton
                        Button(
                            onClick = { navegaADetalle(index) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary   //letras sobre el boton
                            )
                        ){
                            Text("Ver")
                        }
                    }
                }
            }

        }

    }

}