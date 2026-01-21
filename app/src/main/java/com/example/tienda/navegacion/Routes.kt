package com.example.tienda.navegacion

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed class Routes: NavKey {
    @Serializable
    data object Home: Routes()

    @Serializable
    data class Detalles(val id: Int) : Routes()

    @Serializable
    data object Confirmacion: Routes()

    @Serializable
    data object Error: Routes()

}