package com.example.aplicacionperfilpersonal.viewmodel

import androidx.lifecycle.ViewModel
import com.example.aplicacionperfilpersonal.model.Perfil

class PerfilViewModel : ViewModel() {
    val datosPerfil = Perfil(
        nombre = "Sergio Steeven Moreno Forero",
        programa = "Ingeniería de Sistemas",
        semestre = "Quinto Semestre",
        descripcion = "Estudiante de la Universidad de Cundinamarca interesado en arquitectura de computadores y desarrollo móvil.",
        edad = 20,
        ciudad = "Chía, Cundinamarca",
        correo = "sergio@ucundinamarca.edu.co",
        hobbies = listOf("Videos tecnologia", "Circuitos electrónicos"),
        pasatiempos = listOf("Leer sobre tecnología", "Videojuegos"),
        deportes = listOf("Voleibol", "Ciclismo"),
        intereses = listOf("Tecnologia", "Peliculas", "Autos")
    )
}