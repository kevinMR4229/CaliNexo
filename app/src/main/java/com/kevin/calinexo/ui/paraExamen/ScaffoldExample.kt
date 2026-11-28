package com.kevin.calinexo.ui.paraExamen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.kevin.calinexo.ui.theme.CalinexoTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldExample(
    onFabClick: () -> Unit,
    screen: @Composable () -> Unit
) {

    val snackbarHostState = remember {
        SnackbarHostState()
    }

    val scope = rememberCoroutineScope()

    var selectedItem by remember {
        mutableIntStateOf(0)
    }

    val bottomItems = listOf(
        "Inicio",
        "Lista",
        "Perfil"
    )

    CalinexoTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),

            // Barra superior estándar de Material 3.
            topBar = {
                TopAppBar(
                    title = {
                        Text("Scaffold de ejemplo")
                    },
                    navigationIcon = {
                        TextButton(
                            onClick = {
                                scope.launch {
                                    snackbarHostState.showSnackbar(
                                        message = "Navigation icon pulsado"
                                    )
                                }
                            }
                        ) {
                            Text("Menú")
                        }
                    },
                    actions = {
                        TextButton(
                            onClick = {
                                scope.launch {
                                    snackbarHostState.showSnackbar(
                                        message = "Acción del TopAppBar"
                                    )
                                }
                            }
                        ) {
                            Text("Acción")
                        }
                    }
                )
            },

            // Barra inferior estándar de Material 3.
            bottomBar = {
                NavigationBar {
                    bottomItems.forEachIndexed { index, item ->
                        NavigationBarItem(
                            selected = selectedItem == index,
                            onClick = {
                                selectedItem = index
                            },
                            icon = {
                                Text((index + 1).toString())
                            },
                            label = {
                                Text(item)
                            }
                        )
                    }
                }
            },

            // Lugar donde se muestran los Snackbars.
            snackbarHost = {
                SnackbarHost(
                    hostState = snackbarHostState
                )
            },

            // Botón flotante. Navega al formulario.
            floatingActionButton = {
                FloatingActionButton(
                    onClick = onFabClick
                ) {
                    Text("+")
                }
            },

            floatingActionButtonPosition = FabPosition.End,

            // Colores generales del Scaffold.
            containerColor = MaterialTheme.colorScheme.background,
            contentColor = MaterialTheme.colorScheme.onBackground,

            // Insets estándar del Scaffold.
            contentWindowInsets = ScaffoldDefaults.contentWindowInsets

        ) { innerPadding ->

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                screen()
            }
        }
    }
}
