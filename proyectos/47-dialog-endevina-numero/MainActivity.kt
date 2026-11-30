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
        var numeroSecreto: Int = Random.nextInt(1, 101)
        var intentos: Int = 0

        button.setOnClickListener {
            val numero: Int = editText.text.toString().toInt()
            intentos++
            if (numero < numeroSecreto) {
                Toast.makeText(this, "És més gran", Toast.LENGTH_SHORT).show()
            } else if (numero > numeroSecreto) {
                Toast.makeText(this, "És més petit", Toast.LENGTH_SHORT).show()
            } else {
                AlertDialog.Builder(this)
                    .setTitle("Felicitats!")
                    .setMessage("Has encertat en " + intentos + " intents!")
                    .setCancelable(false)
                    .setPositiveButton("Tornar a jugar") { _, _ ->
                        numeroSecreto = Random.nextInt(1, 101)
                        intentos = 0
                        editText.setText("")
                    }
                    .setNegativeButton("Sortir") { _, _ ->
                        finish()
                    }
                    .show()
            }
        }
    }
}
