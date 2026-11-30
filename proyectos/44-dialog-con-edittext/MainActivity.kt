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
        val textView: TextView = findViewById(R.id.textView)

        button.setOnClickListener {
            val input: EditText = EditText(this)
            AlertDialog.Builder(this)
                .setTitle("Com et dius?")
                .setView(input)
                .setPositiveButton("D'acord") { _, _ ->
                    val nom: String = input.text.toString()
                    textView.text = "Hola, " + nom
                }
                .setNegativeButton("Cancel·lar", null)
                .show()
        }
    }
}
