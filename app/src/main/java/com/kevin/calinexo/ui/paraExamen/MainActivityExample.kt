package com.kevin.calinexo.ui.paraExamen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController

/*
 * Activity de ejemplo.
 * No hace falta registrarla para estudiar el código.
 * Para probar el mini proyecto dentro de CaliNexo puedes llamar a ParaExamenApp()
 * desde el setContent de tu MainActivity real.
 */
class MainActivityExample : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val myNavGraphController = rememberNavController()

            ScaffoldExample(
                onFabClick = {
                    myNavGraphController.navigate(FormPathExample)
                },
                screen = {
                    NavGraphExample(myNavGraphController)
                }
            )
        }
    }
}

/*
 * Entrada cómoda para probar la carpeta SIN tocar el AndroidManifest.
 * Desde tu MainActivity real:
 *
 * setContent {
 *     ParaExamenApp()
 * }
 */
@Composable
fun ParaExamenApp() {
    val myNavGraphController = rememberNavController()

    ScaffoldExample(
        onFabClick = {
            myNavGraphController.navigate(FormPathExample)
        },
        screen = {
            NavGraphExample(myNavGraphController)
        }
    )
}
