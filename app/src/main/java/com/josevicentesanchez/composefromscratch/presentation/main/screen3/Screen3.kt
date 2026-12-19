package com.josevicentesanchez.composefromscratch.presentation.main.screen3

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Slider
import com.josevicentesanchez.composefromscratch.R

@Composable
fun Screen3() {

    var marcado by remember { mutableStateOf(false) }
    var nombre by remember { mutableStateOf("") }
    var valorSlider by remember { mutableStateOf(50f) }

    Column (
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ){
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = marcado,
                onCheckedChange = { marcado = it }
            )

            Text(text = "Marcame si puedes ver dos gatos.")
        }

        Image(
            painter = painterResource(R.drawable.wazyevan),
            contentDescription = "Foto de mis gatos",
            modifier = Modifier.size(200.dp)
        )

        TextField(
            value = nombre,
            onValueChange = { nombre = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = { Text(text = "Adivina el nombre de los gatos") }
        )

        Slider(
            value = valorSlider,
            onValueChange = { valorSlider = it },
            valueRange = 0f..100f
        )

        Text(text = "Puntúa a los gatos: ${valorSlider.toInt()}")
    }
}