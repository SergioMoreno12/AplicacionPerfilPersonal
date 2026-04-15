package com.example.aplicacionperfilpersonal.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.aplicacionperfilpersonal.R
import com.example.aplicacionperfilpersonal.viewmodel.PerfilViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.platform.LocalContext
import coil.request.ImageRequest
import androidx.compose.ui.layout.ContentScale
import androidx.compose.material3.CircularProgressIndicator
import coil.compose.SubcomposeAsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaInicio(viewModel: PerfilViewModel, navController: NavController) {
    val perfil = viewModel.datosPerfil

    // Paleta de colores azules
    val azulPrincipal = Color(0xFF1E88E5)
    val azulOscuro = Color(0xFF1565C0)
    val azulFondo = Color(0xFFE3F2FD)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Mi Perfil Universitario", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = azulPrincipal,
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(azulFondo)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            // Arrangement.SpaceEvenly distribuye el espacio de forma uniforme
            verticalArrangement = Arrangement.SpaceEvenly
        ) {

            SubcomposeAsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data("https://i.pinimg.com/736x/ac/b6/f9/acb6f940c3bdad9bc4f8eab38ab384e3.jpg")
                    .error(R.drawable.broken_link)
                    .crossfade(true)
                    .build(),
                contentDescription = "Foto",

                contentScale = ContentScale.Crop,

                modifier = Modifier
                    .size(180.dp)
                    .clip(CircleShape),

                loading = {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            color = Color(0xFF1E88E5),
                            modifier = Modifier.size(50.dp)
                        )
                    }
                }
            )

            // Textos aumentados
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = perfil.nombre,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = azulOscuro,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "${perfil.programa} \n ${perfil.semestre}",
                    fontSize = 20.sp,
                    color = azulPrincipal,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.SemiBold
                )
            }

            // Caja (Card) para la descripción
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Text(
                    text = perfil.descripcion,
                    modifier = Modifier.padding(20.dp),
                    fontSize = 18.sp,
                    textAlign = TextAlign.Center
                )
            }

            // Botón
            Button(
                onClick = { navController.navigate("detalles") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = azulOscuro),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Ver Información Detallada", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewDeMiPantalla() {
    val viewModelDePrueba: PerfilViewModel = viewModel()
    val navControllerDePrueba = rememberNavController()
    PantallaInicio(viewModel = viewModelDePrueba, navController = navControllerDePrueba)
}