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
        val colores: Array<String> = arrayOf("Vermell", "Verd", "Blau")

        button.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Tria un color")
                .setItems(colores) { _, posicion ->
                    Toast.makeText(this, "Has triat " + colores[posicion], Toast.LENGTH_SHORT).show()
                }
                .show()
        }
    }
}
