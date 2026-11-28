package com.kevin.calinexo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.kevin.calinexo.paraExamen.ParaExamenApp
import com.kevin.calinexo.ui.component.LoginPath
import com.kevin.calinexo.ui.component.MyScaffold
import com.kevin.calinexo.ui.component.NavGraph


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val myNavGraphController = rememberNavController()

            MyScaffold (
                onLoginClick = {myNavGraphController.navigate(LoginPath)},
                screen = {NavGraph(myNavGraphController)}
            )

            //ParaExamenApp()

        }
    }
}

