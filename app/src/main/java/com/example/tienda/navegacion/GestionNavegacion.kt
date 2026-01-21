package com.example.tienda.navegacion


import androidx.compose.material3.Text
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.tienda.Pantallas.Home
import com.example.tienda.Pantallas.Detalles
import com.example.tienda.Pantallas.Confirmacion




@Composable
fun GestionNavegacion() {
    //pila `para la navegacion, inicia en el home
    val navegacionPila = rememberNavBackStack(Routes.Home)

    NavDisplay(
        backStack = navegacionPila,
        onBack = {navegacionPila.removeLastOrNull()}, //cuando se va hacia atras
        entryProvider = {key ->
            when(key){
                is Routes.Home -> NavEntry(key){
                    Home(
                        navegaADetalle = {
                                id -> navegacionPila.add(Routes.Detalles(id))
                        })
                }
                is Routes.Detalles -> NavEntry(key){
                    Detalles(
                        id=key.id,
                        navegaAtras = { navegacionPila.removeLastOrNull()}, //volver a home para seguir viendo los catalogos
                        navegaAConfirmar ={navegacionPila.add(Routes.Confirmacion)} //Para confirmar la compra
                        )
                }
                is Routes.Confirmacion -> NavEntry(key){
                    Confirmacion (
                        onVolver = {
                            // Limpiar la pila hasta que solo quede el Home
                            navegacionPila.removeLastOrNull() //quita confirmacion
                            navegacionPila.removeLastOrNull()//quita detalles

                        }
                    )
                }
                else -> NavEntry(Routes.Error){
                    Text("Error")
                }
            }

        }
    )
}

