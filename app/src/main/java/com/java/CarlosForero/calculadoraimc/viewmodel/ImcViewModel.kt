package com.java.CarlosForero.calculadoraimc.viewmodel


import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.java.CarlosForero.calculadoraimc.model.ImcResult

class ImcViewModel : ViewModel() {

    var peso = mutableStateOf("")
    var altura = mutableStateOf("")
    var result = mutableStateOf(ImcResult())
    var mensaje = mutableStateOf("")

    fun calcularImc() {
        val pesoVariable = peso.value.toDoubleOrNull()
        val alturaVariable = altura.value.toDoubleOrNull()

        if (pesoVariable == null || alturaVariable == null || pesoVariable <= 0 || alturaVariable <= 0) {
            mensaje.value = "Por favor ingresa valores válidos"
            result.value = ImcResult()
            return
        }

        if(pesoVariable <= 0 || alturaVariable <= 0){
            mensaje.value = "Por favor ingresa datos"
            result.value = ImcResult()
            return
        }

        if(pesoVariable >= 300 || alturaVariable >= 300){
            mensaje.value = "Por favor datos fuera del limite humano"
            result.value = ImcResult()
            return
        }


        val alturaMetros = alturaVariable / 100
        val imc = pesoVariable / (alturaMetros * alturaMetros)
        val imcRedondeado = String.format("%.2f", imc).toDouble()

        val (clasificacion, color) = when {
            imc < 18.5 -> "Bajo peso" to 0xFFBBDEFB
            imc < 25.0 -> "Peso normal" to 0xFFC8E6C9
            imc < 30.0 -> "Sobrepeso" to 0xFFFFF9C4
            else -> "Obesidad" to 0xFFFFCDD2
        }

        mensaje.value = ""
        result.value = ImcResult(imcRedondeado, clasificacion, color)
    }

    fun limpiarCampos() {
        peso.value = ""
        altura.value = ""
        result.value = ImcResult()
        mensaje.value = ""
    }
}
