package com.kevin.calinexo.ui.paraExamen

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
object EmptyPathExample

@Serializable
object FormPathExample

@Composable
fun NavGraphExample(nav: NavHostController) {

    NavHost(
        navController = nav,
        startDestination = EmptyPathExample
    ) {

        // Destino inicial: no pinta ninguna pantalla.
        composable<EmptyPathExample> {
        }

        // El FAB del Scaffold navega hasta este formulario.
        composable<FormPathExample> {

            FormExampleScreen(
                onModelCreated = {
                    nav.popBackStack()
                }
            )
        }
    }
}
