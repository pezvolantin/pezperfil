package com.example.pezperfil

import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.NumberPicker
import android.widget.Spinner
import android.widget.TextView
import android.app.AlertDialog
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val editNombre = findViewById<EditText>(R.id.editNombre)
        val editEdad = findViewById<EditText>(R.id.editEdad)
        val spinnerHobby = findViewById<Spinner>(R.id.spinnerHobby)
        val botonPerfil = findViewById<Button>(R.id.botonPerfil)
        val textResultado = findViewById<TextView>(R.id.textResultado)

        editEdad.inputType = InputType.TYPE_NULL
        editEdad.isFocusable = false
        editEdad.setOnClickListener {
            mostrarSelectorEdad(editEdad)
        }

        botonPerfil.setOnClickListener {
            editNombre.error = null
            editEdad.error = null

            val nombre = editNombre.text?.toString()?.trim().orEmpty()
            if (nombre.isBlank()) {
                editNombre.error = "Escribe tu nombre"
                textResultado.text = "Completa tu nombre para generar la frase."
                return@setOnClickListener
            }

            val edadTexto = editEdad.text?.toString()?.trim().orEmpty()
            val edad = edadTexto.toIntOrNull()
            if (edad == null || edad !in 1..120) {
                editEdad.error = "Selecciona una edad válida"
                textResultado.text = "Selecciona tu edad para generar la frase."
                return@setOnClickListener
            }

            val hobby = spinnerHobby.selectedItem?.toString()?.trim().orEmpty().ifBlank { "Tu hobby" }

            val primerNombre = nombre.split(Regex("\\s+")).firstOrNull().orEmpty().ifBlank { nombre }
            val esFemenino = primerNombre.trim().lowercase().endsWith("a")

            val (rolMasc, rolFem) = when (hobby.lowercase()) {
                "nadar" -> "nadador" to "nadadora"
                "correr" -> "corredor" to "corredora"
                "tejer" -> "tejedor" to "tejedora"
                "bordar" -> "bordador" to "bordadora"
                else -> "crack" to "crack"
            }
            val rol = if (esFemenino) rolFem else rolMasc

            val fraseEdad = when (edad) {
                in 1..12 -> "¡Sigue explorando y divirtiéndote!"
                in 13..17 -> "¡Tienes un montón de potencial, no pares!"
                in 18..29 -> "¡Estás en un momento perfecto para brillar!"
                else -> "¡Tu experiencia vale oro, sigue con todo!"
            }

            // Frase final (ejemplo: "Hola Pez Valentina, eres una gran nadadora")
            val articulo = if (esFemenino) "una" else "un"
            val gran = if (esFemenino) "gran" else "gran"

            textResultado.text = "Hola Pez $primerNombre, eres $articulo $gran $rol. $fraseEdad"
        }
    }

    private fun mostrarSelectorEdad(editEdad: EditText) {
        val picker = NumberPicker(this).apply {
            minValue = 1
            maxValue = 120
            wrapSelectorWheel = false
            val actual = editEdad.text?.toString()?.toIntOrNull()
            if (actual != null && actual in minValue..maxValue) {
                value = actual
            } else {
                value = 18
            }
        }

        AlertDialog.Builder(this)
            .setTitle("Selecciona tu edad")
            .setView(picker)
            .setPositiveButton("Aceptar") { _, _ ->
                editEdad.setText(picker.value.toString())
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}