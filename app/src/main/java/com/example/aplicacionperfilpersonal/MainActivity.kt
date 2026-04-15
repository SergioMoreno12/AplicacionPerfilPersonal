package com.example.aplicacionperfilpersonal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aplicacionperfilpersonal.screen.PantallaDetalles
import com.example.aplicacionperfilpersonal.screen.PantallaInicio
import com.example.aplicacionperfilpersonal.viewmodel.PerfilViewModel

class MainActivity : ComponentActivity() {
    val viewModel: PerfilViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "inicio") {
                composable("inicio") { PantallaInicio(viewModel, navController) }
                composable("detalles") { PantallaDetalles(viewModel, navController) }
            }
        }
    }
}