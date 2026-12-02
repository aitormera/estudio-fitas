package com.ieti.fitatest

import android.os.Bundle
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tabla: TableLayout = findViewById(R.id.tabla)

        // 1. Crear 30 jugadores con puntos aleatorios
        val jugadores: ArrayList<Pair<String, Int>> = ArrayList()
        for (i in 1..30) {
            jugadores.add(Pair("Jugador " + i, Random.nextInt(0, 1001)))
        }

        // 2. Ordenar de más puntos a menos
        jugadores.sortByDescending { it.second }

        // 3. Pintar una fila por jugador
        var posicion: Int = 1
        for (jugador in jugadores) {
            val fila: TableRow = TableRow(this)
            fila.addView(crearCelda(posicion.toString()))
            fila.addView(crearCelda(jugador.first))
            fila.addView(crearCelda(jugador.second.toString()))
            tabla.addView(fila)
            posicion++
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
