package com.example.personajeshistoricosapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.personajeshistoricosapi.ui.theme.PersonajesHistoricosAPITheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PersonajesHistoricosAPITheme {
                var personajeSeleccionado by remember { mutableStateOf<Personaje?>(null) }

                Scaffold(
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = { Text("Personajes Históricos", fontWeight = FontWeight.Bold) },
                            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                                containerColor = Color(0xFF6200EE),
                                titleContentColor = Color.White
                            )
                        )
                    }
                ) { innerPadding ->
                    Box(modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize()
                        .background(Brush.verticalGradient(listOf(Color(0xFFF3E5F5), Color.White)))
                    ) {
                        if (personajeSeleccionado == null) {
                            ListaPersonajes(
                                onPersonajeClick = { personajeSeleccionado = it }
                            )
                        } else {
                            DetallePersonaje(
                                personaje = personajeSeleccionado!!,
                                onBack = { personajeSeleccionado = null }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ListaPersonajes(onPersonajeClick: (Personaje) -> Unit) {
    val personajes = PersonajesRepository.getPersonajes()
    LazyColumn(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        items(personajes, key = { it.id }) { personaje ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .clickable { onPersonajeClick(personaje) },
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(6.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FotoPersonaje(url = personaje.imageUrl, sizeDp = 70.dp)
                    
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(text = personaje.nombre, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF4A148C))
                        Text(text = personaje.epoca, fontSize = 14.sp, color = Color.Gray)
                        Text(text = "${personaje.nacionalidad} | ID: ${personaje.id}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF7B1FA2))
                    }
                }
            }
        }
    }
}

@Composable
fun DetallePersonaje(personaje: Personaje, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(
            onClick = onBack,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6200EE))
        ) { Text("Volver", color = Color.White) }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()), 
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                FotoPersonaje(url = personaje.imageUrl, sizeDp = 180.dp, shape = RoundedCornerShape(16.dp))
                
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = personaje.nombre, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF4A148C))
                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), thickness = 2.dp, color = Color(0xFFE1BEE7))
                
                Column(modifier = Modifier.fillMaxWidth()) {
                    DatoItem("1. ID", personaje.id.toString())
                    DatoItem("2. Nombre Completo", personaje.nombre)
                    DatoItem("3. Fecha de Nacimiento", personaje.fechaNacimiento)
                    DatoItem("4. Fecha de Fallecimiento", personaje.fechaFallecimiento)
                    DatoItem("5. Nacionalidad", personaje.nacionalidad)
                    DatoItem("6. Lugar de Nacimiento", personaje.lugarNacimiento)
                    DatoItem("7. Época Histórica", personaje.epoca)
                    DatoItem("8. Profesión / Ocupación", personaje.profesion)
                    DatoItem("9. Logro Principal", personaje.logroPrincipal)
                    DatoItem("10. Frase Célebre", "\"${personaje.fraseCélebre}\"")
                    DatoItem("11. Biografía Corta", personaje.biografia)
                }
            }
        }
    }
}

@Composable
fun FotoPersonaje(url: String, sizeDp: Dp, shape: Shape = CircleShape) {
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(url)
            .setHeader("User-Agent", "Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/114.0.0.0 Mobile Safari/537.36")
            .crossfade(true)
            .build(),
        contentDescription = null,
        modifier = Modifier
            .size(sizeDp)
            .clip(shape)
            .background(Color(0xFFF0F0F0)),
        contentScale = ContentScale.Crop
    )
}

@Composable
fun DatoItem(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(text = label, fontWeight = FontWeight.Bold, color = Color(0xFF7B1FA2), fontSize = 14.sp)
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFF5F5F5),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(
                text = value, 
                modifier = Modifier.padding(8.dp),
                fontSize = 15.sp, 
                color = Color.DarkGray
            )
        }
    }
}
