package com.example.aplicacionperfilpersonal.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.aplicacionperfilpersonal.viewmodel.PerfilViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetalles(viewModel: PerfilViewModel, navController: NavController) {
    val p = viewModel.datosPerfil

    // Paleta de colores
    val azulPrincipal = Color(0xFF1E88E5)
    val azulFondo = Color(0xFFE3F2FD)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalles e Intereses", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Atrás", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = azulPrincipal,
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(azulFondo)
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp) // Espacio automático entre todas las cajas
        ) {

            // Caja 1: Contacto
            item {
                CajaInformacion(titulo = "Información de Contacto") {
                    Text("Edad: ${p.edad} años", fontSize = 18.sp)
                    Text("Ciudad: ${p.ciudad}", fontSize = 18.sp)
                    Text("Correo: ${p.correo}", fontSize = 18.sp)
                }
            }

            // Caja 2: Hobbies
            item {
                CajaInformacion(titulo = "Mis Hobbies") {
                    p.hobbies.forEach { Text("• $it", fontSize = 18.sp) }
                }
            }

            // Caja 3: Pasatiempos
            item {
                CajaInformacion(titulo = "Pasatiempos") {
                    p.pasatiempos.forEach { Text("• $it", fontSize = 18.sp) }
                }
            }

            // Caja 4: Deportes
            item {
                CajaInformacion(titulo = "Deportes Favoritos") {
                    p.deportes.forEach { Text("• $it", fontSize = 18.sp) }
                }
            }

            // Caja 5: Intereses Adicionales
            item {
                CajaInformacion(titulo = "Intereses Adicionales") {
                    p.intereses.forEach { Text("• $it", fontSize = 18.sp) }
                }
            }
        }
    }
}

// -- FUNCIÓN AUXILIAR PARA CREAR LAS CAJAS --
// Esto evita que repitamos el mismo código 5 veces.
// Recibe un título y el contenido (los textos) que van adentro.
@Composable
fun CajaInformacion(titulo: String, contenido: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            // Título de la caja en azul oscuro
            Text(
                text = titulo,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = Color(0xFF1565C0)
            )
            Divider(modifier = Modifier.padding(vertical = 12.dp), color = Color(0xFFE3F2FD))

            // El contenido (la lista) que le pasamos
            contenido()
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewPantallaDetalles() {
    val navControllerFalso = rememberNavController()
    val viewModelFalso: PerfilViewModel = viewModel()
    PantallaDetalles(viewModel = viewModelFalso, navController = navControllerFalso)
}