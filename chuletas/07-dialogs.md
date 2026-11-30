# 07 · Dialogs (AlertDialog, listas, fecha y hora)

## Lo mínimo

```kotlin
import androidx.appcompat.app.AlertDialog

AlertDialog.Builder(this)
    .setTitle("Títol")                       // opcional
    .setMessage("Missatge")
    .setPositiveButton("D'acord", null)      // null = solo cierra
    .show()
```

## Todas las piezas

| Pieza | Para qué |
|---|---|
| `.setTitle("...")` | Título |
| `.setMessage("...")` | Texto del centro |
| `.setPositiveButton("Sí") { _, _ -> ... }` | Botón derecha + qué hace |
| `.setNegativeButton("No") { _, _ -> ... }` | Botón a su izquierda |
| `.setNeutralButton("Potser") { _, _ -> ... }` | Tercer botón (izquierda del todo) |
| `.setItems(array) { _, pos -> ... }` | Lista para tocar (sin `setMessage`) |
| `.setSingleChoiceItems(array, marcada) { _, pos -> ... }` | Opciones tipo radio |
| `.setMultiChoiceItems(array, booleans) { _, pos, marcado -> ... }` | Opciones tipo checkbox |
| `.setView(EditText(this))` | Meter un EditText (u otra vista) |
| `.setCancelable(false)` | No se cierra tocando fuera |
| `.show()` | Mostrarlo (¡siempre al final!) |

**Toast → Dialog en cualquier ejercicio:** cambia

```kotlin
Toast.makeText(this, TEXTO, Toast.LENGTH_SHORT).show()
```

por

```kotlin
AlertDialog.Builder(this).setMessage(TEXTO).setPositiveButton("D'acord", null).show()
```

⚠️ Si el enunciado pide **Toast**, NO uses Dialog: el tester busca el Toast.

---

## 36. Dialog básico: "Has escrit ..." (Fita 0 con Dialog)

**Enunciat:** Botó "Dialog" i un EditText. En clicar, apareix un diàleg amb el missatge "Has escrit <text>" i un botó "D'acord".

Carpeta: `proyectos/36-dialog-basico-has-escrit/`

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp">

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Dialog" />

    <EditText
        android:id="@+id/editText"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="text" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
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

        button.setOnClickListener {
            val texto: String = editText.text.toString()
            AlertDialog.Builder(this)
                .setTitle("Missatge")
                .setMessage("Has escrit " + texto)
                .setPositiveButton("D'acord", null)
                .show()
        }
    }
}
```

**Si te piden otra cosa:**

- Sin título → borra la línea `.setTitle(...)`.
- `null` en el botón = solo cierra el diálogo.
- Toast Y diálogo → pon la línea del Toast antes de `AlertDialog.Builder`.
- Import necesario: `import androidx.appcompat.app.AlertDialog` (ya está en la plantilla).

---

## 37. Dialog Sí / No con Toast según la respuesta

**Enunciat:** Botó "Pregunta". Mostra un diàleg "Vols continuar?" amb botons "Sí" i "No". Segons el que es premi, Toast "Has dit sí" o "Has dit no".

Carpeta: `proyectos/37-dialog-si-no/`

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp">

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Pregunta" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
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
                .setTitle("Confirmació")
                .setMessage("Vols continuar?")
                .setPositiveButton("Sí") { _, _ ->
                    Toast.makeText(this, "Has dit sí", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("No") { _, _ ->
                    Toast.makeText(this, "Has dit no", Toast.LENGTH_SHORT).show()
                }
                .show()
        }
    }
}
```

**Si te piden otra cosa:**

- `{ _, _ -> ... }` = el código que se ejecuta al pulsar ese botón. Los `_` son parámetros que no usamos.
- Positive = botón de la derecha (Sí/Acceptar). Negative = el de su izquierda (No/Cancel·lar).
- Para que "No" solo cierre → `.setNegativeButton("No", null)`.

---

## 38. Dialog con 3 botones (Sí / No / Potser)

**Enunciat:** Botó "Opinió". Diàleg "T'agrada Android?" amb "Sí", "No" i "Potser". Cada botó mostra el Toast corresponent.

Carpeta: `proyectos/38-dialog-tres-botones/`

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp">

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Opinió" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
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
```

**Si te piden otra cosa:**

- Máximo 3 botones: positive, negative y neutral (el neutral sale a la izquierda).

---

## 39. Confirmar antes de borrar

**Enunciat:** EditText i botó "Esborrar". En clicar, diàleg "Segur que vols esborrar?". Si diu "Sí", es buida el camp i Toast "Esborrat".

Carpeta: `proyectos/39-dialog-confirmar-borrar/`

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
        android:id="@+id/editText"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="text" />

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Esborrar" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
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

        button.setOnClickListener {
            AlertDialog.Builder(this)
                .setMessage("Segur que vols esborrar?")
                .setPositiveButton("Sí") { _, _ ->
                    editText.setText("")
                    Toast.makeText(this, "Esborrat", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("No", null)
                .show()
        }
    }
}
```

**Si te piden otra cosa:**

- Confirmar para salir de la app → dentro del Sí pon `finish()`.

---

## 40. Resultado en un Dialog (par / impar)

**Enunciat:** EditText numèric i botó "Comprovar". Mostra en un diàleg si el número és parell o senar.

Carpeta: `proyectos/40-dialog-resultado-par-impar/`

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
        android:id="@+id/editText"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="number" />

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Comprovar" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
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

        button.setOnClickListener {
            val numero: Int = editText.text.toString().toInt()
            val mensaje: String
            if (numero % 2 == 0) {
                mensaje = "El " + numero + " és parell"
            } else {
                mensaje = "El " + numero + " és senar"
            }
            AlertDialog.Builder(this)
                .setTitle("Resultat")
                .setMessage(mensaje)
                .setPositiveButton("D'acord", null)
                .show()
        }
    }
}
```

**Si te piden otra cosa:**

- Truco: calcula el texto en `mensaje` y luego un solo diálogo. Sirve para CUALQUIER ejercicio de las chuletas 02-04: cambia el Toast por este bloque.
- Sin comprobación: si el campo está vacío la app se cierra. Con comprobación → `toIntOrNull()` y `if (numero == null)`.

---

## 41. Dialog con lista de opciones

**Enunciat:** Botó "Escollir color". Diàleg amb la llista Vermell, Verd, Blau. En triar-ne un, Toast "Has triat <color>".

Carpeta: `proyectos/41-dialog-lista-opciones/`

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp">

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Escollir color" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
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
```

**Si te piden otra cosa:**

- `posicion` empieza en 0 (Vermell = 0, Verd = 1, Blau = 2).
- Ojo: con `setItems` NO se puede usar `setMessage` (si pones mensaje, la lista no sale).
- Mostrar la elección en un TextView → `textView.text = colores[posicion]`.

---

## 42. Dialog con una sola opción marcada (radio)

**Enunciat:** Botó "Mida". Diàleg amb opcions Petit, Mitjà, Gran (només una). En prémer "D'acord", Toast amb la mida triada.

Carpeta: `proyectos/42-dialog-radio-single-choice/`

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp">

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Mida" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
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
        val opciones: Array<String> = arrayOf("Petit", "Mitjà", "Gran")
        var elegida: Int = 0

        button.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Tria la mida")
                .setSingleChoiceItems(opciones, elegida) { _, posicion ->
                    elegida = posicion
                }
                .setPositiveButton("D'acord") { _, _ ->
                    Toast.makeText(this, "Mida: " + opciones[elegida], Toast.LENGTH_SHORT).show()
                }
                .show()
        }
    }
}
```

**Si te piden otra cosa:**

- El segundo parámetro (`elegida`) es la opción marcada al abrir. `-1` = ninguna marcada (entonces controla que no sea -1 antes de usarla).
- Cerrar nada más tocar una opción → dentro del `{ dialog, posicion -> ... dialog.dismiss() }` y quita el botón.

---

## 43. Dialog con varias opciones marcables (checkbox)

**Enunciat:** Botó "Ingredients". Diàleg amb Formatge, Pernil, Bolets (múltiples). En "D'acord", Toast amb els ingredients triats.

Carpeta: `proyectos/43-dialog-checkbox-multi-choice/`

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp">

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Ingredients" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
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
        val opciones: Array<String> = arrayOf("Formatge", "Pernil", "Bolets")
        val marcados: BooleanArray = booleanArrayOf(false, false, false)

        button.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Tria ingredients")
                .setMultiChoiceItems(opciones, marcados) { _, posicion, marcado ->
                    marcados[posicion] = marcado
                }
                .setPositiveButton("D'acord") { _, _ ->
                    var resultado: String = ""
                    for (i in opciones.indices) {
                        if (marcados[i]) {
                            resultado = resultado + opciones[i] + " "
                        }
                    }
                    Toast.makeText(this, "Has triat: " + resultado, Toast.LENGTH_SHORT).show()
                }
                .show()
        }
    }
}
```

**Si te piden otra cosa:**

- `booleanArrayOf` tiene que tener tantos valores como opciones.
- Alguno marcado de inicio → pon `true` en su posición.
- `opciones.indices` = 0, 1, 2 (las posiciones del array).

---

## 44. Dialog que pide un texto (EditText dentro)

**Enunciat:** Botó "Nom" i un TextView. En clicar, diàleg que demana el nom. En "D'acord", el TextView mostra "Hola, <nom>".

Carpeta: `proyectos/44-dialog-con-edittext/`

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp">

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Nom" />

    <TextView
        android:id="@+id/textView"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:textSize="18sp"
        android:text="" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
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
```

**Si te piden otra cosa:**

- El EditText se crea en código (`EditText(this)`), NO va en el XML.
- Solo números en ese EditText → `input.inputType = android.text.InputType.TYPE_CLASS_NUMBER` (antes del Builder).
- Resultado en Toast → cambia la línea de `textView.text` por el Toast.

---

## 45. Dialog que no se cierra tocando fuera

**Enunciat:** Botó "Avís". Diàleg "Llegeix això" que només es tanca amb el botó "Entesos".

Carpeta: `proyectos/45-dialog-no-cancelable/`

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp">

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Avís" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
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
                .setTitle("Avís")
                .setMessage("Llegeix això")
                .setCancelable(false)
                .setPositiveButton("Entesos", null)
                .show()
        }
    }
}
```

**Si te piden otra cosa:**

- `setCancelable(false)` = no se cierra al tocar fuera ni con el botón Atrás.

---

## 46. Dialog al abrir la app

**Enunciat:** En obrir l'app apareix un diàleg "Benvingut" amb el botó "Començar".

Carpeta: `proyectos/46-dialog-al-abrir-app/`

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp">

    <TextView
        android:id="@+id/textView"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:textSize="18sp"
        android:text="App de prova" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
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

        AlertDialog.Builder(this)
            .setTitle("Benvingut")
            .setMessage("Benvingut a l'app")
            .setPositiveButton("Començar", null)
            .show()
    }
}
```

**Si te piden otra cosa:**

- Va directamente en `onCreate` (sin botón ni `setOnClickListener`).

---

## 47. Adivina el número con Dialog al acertar

**Enunciat:** EditText i botó "Provar". Toast "És més gran"/"És més petit". En encertar, diàleg "Has encertat en N intents!" amb "Tornar a jugar" (nou número) i "Sortir" (tanca l'app).

Carpeta: `proyectos/47-dialog-endevina-numero/`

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
        android:id="@+id/editText"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="number" />

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Provar" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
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
```

**Si te piden otra cosa:**

- `finish()` cierra la pantalla (la app).
- Sin intentos → borra `intentos` y cambia el mensaje.

---

## 48. Elegir fecha (DatePickerDialog)

**Enunciat:** Botó "Data" i TextView. En clicar s'obre un calendari; la data triada es mostra al TextView (dia/mes/any).

Carpeta: `proyectos/48-dialog-fecha-datepicker/`

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp">

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Data" />

    <TextView
        android:id="@+id/textView"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:textSize="18sp"
        android:text="" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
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
            val calendario: Calendar = Calendar.getInstance()
            DatePickerDialog(this, { _, any, mes, dia ->
                textView.text = dia.toString() + "/" + (mes + 1) + "/" + any
            }, calendario.get(Calendar.YEAR), calendario.get(Calendar.MONTH), calendario.get(Calendar.DAY_OF_MONTH)).show()
        }
    }
}
```

**Si te piden otra cosa:**

- OJO: el mes empieza en 0 (enero = 0), por eso `mes + 1`.
- Los 3 últimos parámetros son la fecha que sale marcada al abrir (hoy).
- Imports: `android.app.DatePickerDialog` y `java.util.Calendar` (ya en la plantilla).

---

## 49. Elegir hora (TimePickerDialog)

**Enunciat:** Botó "Hora" i TextView. En clicar s'obre un rellotge; l'hora triada es mostra al TextView (hh:mm).

Carpeta: `proyectos/49-dialog-hora-timepicker/`

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp">

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Hora" />

    <TextView
        android:id="@+id/textView"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:textSize="18sp"
        android:text="" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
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
            val calendario: Calendar = Calendar.getInstance()
            TimePickerDialog(this, { _, hora, minuto ->
                textView.text = String.format("%02d:%02d", hora, minuto)
            }, calendario.get(Calendar.HOUR_OF_DAY), calendario.get(Calendar.MINUTE), true).show()
        }
    }
}
```

**Si te piden otra cosa:**

- `true` = formato 24 h. `false` = AM/PM.
- `%02d` pone un 0 delante si hace falta (9:5 → 09:05).

---

