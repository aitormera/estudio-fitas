package com.ieti.fitatest

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val button: Button = findViewById(R.id.button)
        val opciones: Array<String> = arrayOf("Formatge", "Pernil", "Bolets")
        val marcados: BooleanArray = booleanArrayOf(false, false, false)

        button.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Tria ingredients")
                .setMultiChoiceItems(opciones, marcados) { _, posicion, marcado ->
                    marcados[posicion] = marcado
                }
                .setPositiveButton("D'acord") { _, _ ->
                    var resultado: String = ""
                    for (i in opciones.indices) {
                        if (marcados[i]) {
                            resultado = resultado + opciones[i] + " "
                        }
                    }
                    Toast.makeText(this, "Has triat: " + resultado, Toast.LENGTH_SHORT).show()
                }
                .show()
        }
    }
}
