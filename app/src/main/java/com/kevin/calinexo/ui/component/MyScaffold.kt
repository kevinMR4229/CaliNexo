package com.kevin.calinexo.ui.component

import androidx.compose.ui.res.stringResource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.kevin.calinexo.ui.page.ExerciseDetailScreen
import com.kevin.calinexo.ui.theme.CalinexoTheme
import com.kevin.testapplication.R

@Composable
fun MyScaffold(onLoginClick: () -> Unit, screen: @Composable () -> Unit) {
    CalinexoTheme() {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                Box(
                    modifier = Modifier.statusBarsPadding()
                ) {
                    MyTopBar(
                        onClick = onLoginClick,
                        data = MyTopBarData(
                            logo = R.drawable.logo_mejorado,
                            nombre = stringResource(R.string.app_name)
                        )
                    )
                }
            },

            bottomBar = {
                Box(
                    modifier = Modifier.navigationBarsPadding()
                ) {
                    MyBottomBar()
                }
            }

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

@Preview
@Composable
fun MyScaffoldPreview(){
    MyScaffold(
        onLoginClick = {},
        screen = {ExerciseDetailScreen(
            id = "push_up"
        )}
    )
}