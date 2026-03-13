package com.example.personajeshistoricosapi

data class Personaje(
    val id: Int,
    val nombre: String,
    val fechaNacimiento: String,
    val fechaFallecimiento: String,
    val nacionalidad: String,
    val profesion: String,
    val logroPrincipal: String,
    val fraseCélebre: String,
    val epoca: String,
    val lugarNacimiento: String,
    val biografia: String,
    val imageUrl: String
)
