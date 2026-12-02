package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val jugadores: ArrayList<Pair<String, Int>> = ArrayList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editNom: EditText = findViewById(R.id.editNom)
        val editPunts: EditText = findViewById(R.id.editPunts)
        val button: Button = findViewById(R.id.button)
        val tabla: TableLayout = findViewById(R.id.tabla)

        button.setOnClickListener {
            val nom: String = editNom.text.toString()
            val punts: Int = editPunts.text.toString().toInt()
            jugadores.add(Pair(nom, punts))

            // Ordenar de más puntos a menos
            jugadores.sortByDescending { it.second }

            // Borrar todas las filas menos la cabecera (la 0) y volver a pintarlas
            tabla.removeViews(1, tabla.childCount - 1)
            var posicion: Int = 1
            for (jugador in jugadores) {
                val fila: TableRow = TableRow(this)
                fila.addView(crearCelda(posicion.toString()))
                fila.addView(crearCelda(jugador.first))
                fila.addView(crearCelda(jugador.second.toString()))
                tabla.addView(fila)
                posicion++
            }

            editNom.setText("")
            editPunts.setText("")
        }
    }

    private fun crearCelda(texto: String): TextView {
        val celda: TextView = TextView(this)
        celda.text = texto
        celda.textSize = 18f
        celda.setPadding(16, 16, 16, 16)
        return celda
    }
}
