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

        button.setOnClickListener {
            AlertDialog.Builder(this)
                .setMessage("T'agrada Android?")
                .setPositiveButton("Sí") { _, _ ->
                    Toast.makeText(this, "Sí", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("No") { _, _ ->
                    Toast.makeText(this, "No", Toast.LENGTH_SHORT).show()
                }
                .setNeutralButton("Potser") { _, _ ->
                    Toast.makeText(this, "Potser", Toast.LENGTH_SHORT).show()
                }
                .show()
        }
    }
}
