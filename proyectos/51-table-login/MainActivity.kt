package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editUsuari: EditText = findViewById(R.id.editUsuari)
        val editPass: EditText = findViewById(R.id.editPass)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val usuari: String = editUsuari.text.toString()
            val pass: String = editPass.text.toString()
            if (usuari == "admin" && pass == "1234") {
                Toast.makeText(this, "Correcte", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Incorrecte", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
