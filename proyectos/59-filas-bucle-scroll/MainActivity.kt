package com.ieti.fitatest

import android.os.Bundle
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tabla: TableLayout = findViewById(R.id.tabla)

        for (i in 1..50) {
            val fila: TableRow = TableRow(this)

            val celda: TextView = TextView(this)
            celda.text = "Fila " + i
            celda.textSize = 18f
            celda.setPadding(16, 16, 16, 16)

            fila.addView(celda)
            tabla.addView(fila)
        }
    }
}
