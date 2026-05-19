package com.example.examen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.examen.data.Character
import com.example.examen.ui.ViewModel.CharacterUiState
import com.example.examen.ui.ViewModel.CharacterViewModel
import com.example.examen.ui.theme.ExamenTheme

class MainActivity : ComponentActivity() {

    // Vinculamos el ViewModel a la actividad
    private val viewModel: CharacterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ExamenTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Pasamos el estado actual de la UI a nuestra pantalla principal
                    BobsBurgersScreen(state = viewModel.uiState.value)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BobsBurgersScreen(state: CharacterUiState) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Bob's Burgers Characters", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        // Evaluamos en qué estado se encuentra la petición
        when (state) {
            is CharacterUiState.Loading -> {
                // Estado 1: Cargando datos (Muestra un indicador de progreso centrado)
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            is CharacterUiState.Success -> {
                // Estado 2: Éxito (Pinta la lista con un LazyColumn eficiente)
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.characters) { character ->
                        CharacterItem(character = character)
                    }
                }
            }
            is CharacterUiState.Error -> {
                // Estado 3: Error (Muestra el mensaje si falla el internet)
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Error: ${state.message}",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun CharacterItem(character: Character) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // COIL: Carga la imagen desde internet de forma asíncrona
            AsyncImage(
                model = character.image,
                contentDescription = character.name,
                modifier = Modifier
                    .size(90.dp)
                    .padding(end = 12.dp),
                contentScale = ContentScale.Crop
            )

            // Columna con los datos específicos que solicita el examen
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = character.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Sexo: ${character.gender ?: "Desconocido"}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Primer Episodio: ${character.firstEpisode ?: "N/A"}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}