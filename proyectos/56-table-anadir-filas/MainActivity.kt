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

        val editNom: EditText = findViewById(R.id.editNom)
        val editEdat: EditText = findViewById(R.id.editEdat)
        val button: Button = findViewById(R.id.button)
        val tabla: TableLayout = findViewById(R.id.tabla)

        button.setOnClickListener {
            val fila: TableRow = TableRow(this)

            val celdaNom: TextView = TextView(this)
            celdaNom.text = editNom.text.toString()
            celdaNom.textSize = 18f

            val celdaEdat: TextView = TextView(this)
            celdaEdat.text = editEdat.text.toString()
            celdaEdat.textSize = 18f

            fila.addView(celdaNom)
            fila.addView(celdaEdat)
            tabla.addView(fila)

            editNom.setText("")
            editEdat.setText("")
        }
    }
}
