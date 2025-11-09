package com.java.CarlosForero.calculadoraimc.ui


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.java.CarlosForero.calculadoraimc.viewmodel.ImcViewModel

@Composable
fun ImcScreen(viewModel: ImcViewModel = viewModel()) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("CALCULADORA DE IMC", style = MaterialTheme.typography.h6)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = viewModel.peso.value,
            onValueChange = { viewModel.peso.value = it },
            label = { Text("Peso (kg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = viewModel.altura.value,
            onValueChange = { viewModel.altura.value = it },
            label = { Text("Altura (cm)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { viewModel.calcularImc() }) {
                Text("Calcular")
            }
            Button(onClick = { viewModel.limpiarCampos() }) {
                Text("Limpiar")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (viewModel.mensaje.value.isNotEmpty()) {
            Text(
                text = viewModel.mensaje.value,
                color = Color.Red
            )
        }

        val result = viewModel.result.value
        if (result.imc > 0) {
            Spacer(modifier = Modifier.height(16.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(result.color))
                    .padding(16.dp)
            ) {
                Column {
                    Text("Tu IMC es: ${result.imc}")
                    Text("Clasificación: ${result.clasificacion}")
                }
            }
        }
    }
}
