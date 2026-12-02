# 09 · Ranking con scroll (ScrollView + TableLayout)

El **ScrollView** envuelve al **TableLayout** (el ScrollView solo admite UN hijo). Si la tabla no cabe en pantalla, se puede hacer scroll. El Kotlin no cambia por tener ScrollView.

---

## 57. Ranking con scroll (añadir jugadores)

Carpeta: `proyectos/57-ranking-scroll-afegir/`

**Enunciat:** Dos EditText (nom i punts) i un botó "Afegir". Cada jugador s'afegeix a una taula de rànquing (Pos | Nom | Punts) ordenada de més a menys punts. Si hi ha molts jugadors, la taula fa scroll.

**En el Design:**

- Root: LinearLayout vertical con 2 EditText (`editNom` Plain Text, `editPunts` Number) y un Button (`button`, text `Afegir`).
- Debajo: Palette → Containers → **ScrollView** (`layout_height` = `match_parent`).
- Dentro del ScrollView (míralo en el Component Tree): un **TableLayout** con id `tabla` y `stretchColumns` = `*`.
- Dentro del TableLayout: una TableRow de cabecera con 3 TextView en negrita: `Pos`, `Nom`, `Punts`.
- Las filas de jugadores NO se ponen en el Design: las crea el Kotlin.

**Cómo funciona:**

- `jugadores` es una lista de parejas (nombre, puntos). Va FUERA de `onCreate` para que no se pierda entre clics.
- `sortByDescending { it.second }` ordena por puntos (`second`) de mayor a menor. `it.first` = nombre.
- `tabla.removeViews(1, tabla.childCount - 1)` borra todas las filas menos la cabecera, y luego se vuelven a pintar ya ordenadas.
- `crearCelda` es una función auxiliar para no repetir 3 veces lo de crear un TextView.

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp">

    <EditText
        android:id="@+id/editNom"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="textPersonName" />

    <EditText
        android:id="@+id/editPunts"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="number" />

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Afegir" />

    <ScrollView
        android:layout_width="match_parent"
        android:layout_height="match_parent">

        <TableLayout
            android:id="@+id/tabla"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:stretchColumns="*">

            <TableRow>
                <TextView
                    android:textStyle="bold"
                    android:textSize="18sp"
                    android:padding="8dp"
                    android:text="Pos" />
                <TextView
                    android:textStyle="bold"
                    android:textSize="18sp"
                    android:padding="8dp"
                    android:text="Nom" />
                <TextView
                    android:textStyle="bold"
                    android:textSize="18sp"
                    android:padding="8dp"
                    android:text="Punts" />
            </TableRow>

        </TableLayout>

    </ScrollView>

</LinearLayout>
```

**MainActivity.kt**

```kotlin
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
```

**Si te piden otra cosa:**

- Orden de menos a más → `sortBy { it.second }`.
- Ordenar por nombre → `sortBy { it.first }`.
- Solo el top 10 → dentro del `for`, `if (posicion > 10) break` al principio.
- Sin ordenar (en orden de llegada) → borra la línea del `sortByDescending`.
- Toast al añadir → `Toast.makeText(this, nom + " afegit", Toast.LENGTH_SHORT).show()` (import `android.widget.Toast`).
- Sin comprobación: si `punts` está vacío la app se cierra.

---

## 58. Ranking con scroll (30 jugadores aleatorios)

Carpeta: `proyectos/58-ranking-scroll-aleatori/`

**Enunciat:** En obrir l'app es mostra un rànquing de 30 jugadors amb punts aleatoris (0-1000), ordenat de més a menys punts, dins d'una taula amb scroll.

**En el Design:**

- Root: **ScrollView** (si el proyecto trae ConstraintLayout, pega este XML en la pestaña Code).
- Dentro: **TableLayout** con id `tabla` y `stretchColumns` = `*`.
- Dentro: TableRow de cabecera con 3 TextView en negrita (`Pos`, `Jugador`, `Punts`).

**Cómo funciona:**

- Todo pasa en `onCreate` (sin botón): crea la lista, la ordena y pinta las filas.
- Como hay 30 filas y no caben en pantalla, el ScrollView deja hacer scroll.

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <TableLayout
        android:id="@+id/tabla"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:padding="16dp"
        android:stretchColumns="*">

        <TableRow>
            <TextView
                android:textStyle="bold"
                android:textSize="18sp"
                android:padding="8dp"
                android:text="Pos" />
            <TextView
                android:textStyle="bold"
                android:textSize="18sp"
                android:padding="8dp"
                android:text="Jugador" />
            <TextView
                android:textStyle="bold"
                android:textSize="18sp"
                android:padding="8dp"
                android:text="Punts" />
        </TableRow>

    </TableLayout>

</ScrollView>
```

**MainActivity.kt**

```kotlin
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
```

**Si te piden otra cosa:**

- Más o menos jugadores → cambia `1..30`.
- Nombres reales → `val nombres: Array<String> = arrayOf("Anna", "Marc", ...)` y `Pair(nombres[i - 1], ...)` (con `1..nombres.size`).
- Resaltar el primero → después del `for`, o dentro con `if (posicion == 1) fila.setBackgroundColor(android.graphics.Color.YELLOW)`.
- Ranking fijo (sin aleatorio) → ver ejercicio 55 y mete el TableLayout en un ScrollView.

---

## 59. Filas con bucle + scroll ("Fila 1" ... "Fila 50")

Carpeta: `proyectos/59-filas-bucle-scroll/`

**Enunciat:** En obrir l'app, afegeix a un TableLayout 50 files amb el text "Fila <número>" (de 1 a 50). La taula ha de fer scroll.

**En el Design:**

- Root: **ScrollView** (si el proyecto trae ConstraintLayout, pega el XML en la pestaña Code).
- Dentro: **TableLayout** vacío con id `tabla` y `stretchColumns` = `*`.
- Las filas NO van en el Design: las crea el `for` del Kotlin.

**Cómo funciona (4 pasos en cada vuelta del for):**

1. `TableRow(this)` → crear la fila.
2. `TextView(this)` + `celda.text = "Fila " + i` → crear la celda con el texto.
3. `fila.addView(celda)` → meter la celda en la fila.
4. `tabla.addView(fila)` → meter la fila en la tabla.

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <TableLayout
        android:id="@+id/tabla"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:padding="16dp"
        android:stretchColumns="*" />

</ScrollView>
```

**MainActivity.kt**

```kotlin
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
```

**Si te piden otra cosa:**

- Otro texto → cambia `"Fila " + i` por el texto EXACTO del enunciado.
- Otro número de filas → cambia `50`. Empezar en 0 → `0..49`.
- Recorrer una lista de nombres → `val nombres: Array<String> = arrayOf("Anna", "Marc")` y `for (nombre in nombres) { ... celda.text = nombre ... }`.
- Dos columnas (número + texto) → otro `TextView(this)` y otro `fila.addView(...)`.
- Al pulsar un botón → root LinearLayout vertical con un Button arriba y el ScrollView debajo (como el ejercicio 57); el `for` va dentro del `setOnClickListener`.
- Imports: `TableLayout`, `TableRow`, `TextView`.

---

