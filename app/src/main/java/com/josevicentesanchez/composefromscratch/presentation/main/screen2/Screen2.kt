package com.josevicentesanchez.composefromscratch.presentation.main.screen2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.josevicentesanchez.composefromscratch.domain.model.Animal

@Composable
fun Screen2() {

    val animales = listOf(
        Animal("Perro", 4),
        Animal("Gato", 4),
        Animal("Gallina", 2),
        Animal("Araña", 8),
        Animal("Hormiga", 6),
        Animal("Serpiente", 0),
        Animal("Caballo", 4),
        Animal("Pato", 2)
    )

    AnimalLazyColumn(animales)
}

@Composable
fun AnimalItem(animal: Animal) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.elevatedCardElevation(
            defaultElevation = 8.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = animal.nombre)
            Text(text = "Patas: ${animal.patas}")
        }
    }
}

@Composable
fun AnimalLazyColumn(animales: List<Animal>) {
    LazyColumn {
        items(animales) { animal ->
            AnimalItem(animal)
        }
    }
}