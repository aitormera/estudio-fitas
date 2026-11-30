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

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val numero: Int = editText.text.toString().toInt()
            val mensaje: String
            if (numero % 2 == 0) {
                mensaje = "El " + numero + " és parell"
            } else {
                mensaje = "El " + numero + " és senar"
            }
            AlertDialog.Builder(this)
                .setTitle("Resultat")
                .setMessage(mensaje)
                .setPositiveButton("D'acord", null)
                .show()
        }
    }
}
