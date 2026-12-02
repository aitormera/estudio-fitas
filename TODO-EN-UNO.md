# TODO EN UNO (usa Ctrl+F)

# 00 · Setup del examen (hazlo en este orden)

## 1. Antes del examen (en casa): bajar el repo a la VM

En la terminal de la VM de IsardVDI:

```bash
cd ~
git clone https://github.com/aitormera/estudio-fitas
```

Si no hay git: Firefox dentro de la VM → github.com/aitormera/estudio-fitas → **Code → Download ZIP** → descomprimir en `~`.

Para actualizar después: `cd ~/estudio-fitas && git pull`

Abre los `.md` con el editor de texto (o arrastra los `.kt`/`.xml` a Android Studio).

---

## 2. Arrancar Appium (lo pide el enunciado)

Abre una terminal y deja Appium corriendo en segundo plano:

```bash
appium &
```

No cierres esa terminal.

---

## 3. Crear el proyecto

1. Android Studio → **New Project** → **Empty Views Activity** (la de Views, NO "Empty Activity", que es Compose).
2. Rellena:
   - **Name:** lo que quieras (p. ej. `FitaTest`)
   - **Package name:** el ID del enunciado, p. ej. `com.ieti.fitatest` ⚠️ (bórralo y escríbelo entero; Android Studio lo autogenera a partir del Name)
   - **Language:** Kotlin
   - **Minimum SDK:** el que venga por defecto
3. **Finish** y espera a que acabe el Gradle Sync (barra de abajo).

### Comprobar el ID

Abre `app/build.gradle.kts` (o `build.gradle`) y mira que ponga:

```kotlin
namespace = "com.ieti.fitatest"
...
applicationId = "com.ieti.fitatest"
```

Si te equivocaste en el Package name, cambia **las dos** líneas aquí y la primera línea (`package ...`) de `MainActivity.kt`, y luego **File → Sync Project with Gradle Files**. Más fácil: borrar el proyecto y crearlo otra vez (1 min).

---

## 4. Pegar el código (2 archivos)

| Archivo | Dónde está |
|---|---|
| `activity_main.xml` | `app/res/layout/activity_main.xml` → pestaña **Code** (arriba a la derecha) |
| `MainActivity.kt` | `app/kotlin+java/com.ieti.fitatest/MainActivity.kt` |

- **XML:** selecciona todo (Ctrl+A) y pega el del ejercicio.
- **Kotlin:** selecciona todo y pega. La primera línea `package com.ieti.fitatest` tiene que ser el ID del enunciado. Si es otro ID, cambia solo esa línea.

---

## 5. Ejecutar y pasar el test

1. Elige el emulador arriba y pulsa ▶ **Run**.
2. Prueba a mano que hace lo que pide el enunciado.
3. Lanza el IOC Tester como os haya dicho el profe.

---

## 6. Checklist final (30 segundos)

- [ ] ID correcto (`applicationId` y `package`)
- [ ] Textos EXACTOS del enunciado (botón, Toast): mayúsculas, espacios, acentos, signos
- [ ] NADA que no pida el enunciado (ni botones, ni TextView, ni hints)
- [ ] Appium encendido
- [ ] La app compila y se abre


# 01 · Piezas sueltas (para montar cualquier ejercicio)

## Plantilla base de MainActivity.kt

Pega esto y rellena el hueco. Los imports que no uses solo salen en gris, no pasa nada.

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1) findViewById de cada elemento
        // 2) setOnClickListener de cada botón
    }

    // funciones auxiliares aquí (opcional)
}
```

## Plantilla base de activity_main.xml

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp">

    <!-- pega aquí los elementos, se ponen uno debajo de otro -->

</LinearLayout>
```

Uno al lado del otro → `android:orientation="horizontal"`.

---

## Elementos del XML

```xml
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
        android:text="Toast" />

    <TextView
        android:id="@+id/textView"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:textSize="18sp"
        android:text="" />
```

- `android:textAllCaps="false"` → el botón muestra "Toast" y no "TOAST". Déjalo siempre.
- `android:hint="Escriu aquí"` → texto gris de ayuda. **No lo pongas si no lo piden** (el tester podría leerlo como texto).

### inputType (tipo de teclado del EditText)

| Quieres | inputType |
|---|---|
| Texto normal | `text` |
| Nombre | `textPersonName` |
| Contraseña (puntitos) | `textPassword` |
| Email | `textEmailAddress` |
| Entero positivo | `number` |
| Entero con negativos | `numberSigned` |
| Decimal | `numberDecimal` |
| Decimal con negativos | `numberDecimal\|numberSigned` (en el XML sin la `\`) |

---

## Kotlin: lo que vas a usar siempre

```kotlin
// Conectar con el XML (el id tiene que coincidir con @+id/...)
val editText: EditText = findViewById(R.id.editText)
val button: Button = findViewById(R.id.button)
val textView: TextView = findViewById(R.id.textView)

// Al pulsar el botón
button.setOnClickListener {
    // código
}

// Leer el EditText
val texto: String = editText.text.toString()

// Toast
Toast.makeText(this, "Mensaje", Toast.LENGTH_SHORT).show()
Toast.makeText(this, "Has escrit " + texto, Toast.LENGTH_LONG).show()

// Escribir en un TextView / EditText / Button
textView.text = "Hola"
editText.setText("")           // vaciar
button.text = "Nuevo texto"

// Número desde el EditText
val numero: Int? = editText.text.toString().toIntOrNull()       // null si no es número
val decimal: Double? = editText.text.toString().toDoubleOrNull()
val numeroO0: Int = editText.text.toString().toIntOrNull() ?: 0  // 0 si no es número

// Número → texto
textView.text = numero.toString()
```

## Concatenar (lo que más falla)

```kotlin
"Tienes " + edad + " años"        // ✅ empieza por String
edad.toString() + " años"         // ✅
edad + " años"                    // ❌ NO compila (empieza por Int)
"Total: " + (a + b)               // ✅ suma y luego concatena
"Total: " + a + b                 // ❌ da "Total: 23"
"Tienes $edad años"               // ✅ plantilla Kotlin, lo mismo
"Total: ${a + b}"                 // ✅
```

## Condiciones

```kotlin
if (x > 0) { ... } else if (x < 0) { ... } else { ... }

==  !=  >  <  >=  <=        &&  (y)    ||  (o)    !  (no)

numero in 1..10             // entre 1 y 10 (incluidos)
texto == "hola"             // comparar Strings
texto.isBlank()             // vacío o solo espacios
```

`when` (como un switch):

```kotlin
val mensaje: String = when (numero) {
    1 -> "Un"
    2 -> "Dos"
    in 3..9 -> "Entre 3 i 9"
    else -> "Un altre"
}
```

## Bucles

```kotlin
for (i in 1..10) { }            // 1 a 10
for (i in 1 until 10) { }       // 1 a 9
for (i in 10 downTo 1) { }      // cuenta atrás
for (i in 0..20 step 2) { }     // de 2 en 2
for (c in texto) { }            // cada letra (Char)
```

## Funciones de String útiles

| Quiero | Código |
|---|---|
| Mayúsculas / minúsculas | `texto.uppercase()` / `texto.lowercase()` |
| Longitud | `texto.length` |
| Al revés | `texto.reversed()` |
| Quitar espacios extremos | `texto.trim()` |
| Contiene | `texto.contains("x")` |
| Empieza / acaba | `texto.startsWith("x")` / `texto.endsWith("x")` |
| Reemplazar | `texto.replace("a", "b")` |
| Primera letra | `texto[0]` (peta si está vacío) |
| Repetir | `texto.repeat(3)` |
| Igual sin mirar mayúsculas | `texto.equals("Hola", ignoreCase = true)` |

## Números útiles

```kotlin
a % b               // resto (par: numero % 2 == 0)
maxOf(a, b)  minOf(a, b)
Math.abs(x)         // valor absoluto
Math.sqrt(x)        // raíz (Double)
Math.pow(x, 2.0)    // potencia (Double)
Random.nextInt(1, 101)          // 1..100
String.format("%.2f", x)        // 2 decimales
```

## Variable que se mantiene entre clics

Declárala con `var` **fuera** del `setOnClickListener`:

```kotlin
var contador: Int = 0
button.setOnClickListener {
    contador++
}
```

---

## Tabla rápida: "si piden X → cambia Y"

| Piden | Cambia |
|---|---|
| Otro ID de app | Package name al crear el proyecto + 1ª línea `package` del .kt |
| Otro texto en el botón | `android:text` del `<Button>` |
| Otro mensaje del Toast | El String dentro de `Toast.makeText(this, AQUÍ, ...)` |
| Resultado en pantalla y no en Toast | Añade `<TextView>` y `textView.text = ...` |
| Que el Toast dure más | `Toast.LENGTH_LONG` |
| Solo números en el campo | `android:inputType="number"` |
| Vaciar el campo después | `editText.setText("")` al final del listener |
| Otro botón | `<Button>` con otro id + `findViewById` + `setOnClickListener` |
| Validar vacío | `if (texto.isBlank()) { Toast error } else { ... }` |
| Validar número | `toIntOrNull()` y `if (numero == null)` |


# Ejercicios con TEXTO (EditText + Toast)

Cada ejercicio: enunciado inventado, XML, Kotlin y qué cambiar si piden otra cosa.

---

## 01. Fita 0: Toast "Has escrit ..." (EL EXAMEN REAL)

**Enunciat:** Crea un botó amb text "Toast" i un EditText. Quan cliquem el botó apareixerà un Toast amb el text "Has escrit <contingut del EditText>".

Carpeta: `proyectos/01-fita0-toast-has-escrit/`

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
        android:text="Toast" />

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

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val texto: String = editText.text.toString()
            Toast.makeText(this, "Has escrit " + texto, Toast.LENGTH_SHORT).show()
        }
    }
}
```

**Si te piden otra cosa:**

- Otro texto del botón → cambia `android:text="Toast"` en el XML.
- Otro mensaje → cambia `"Has escrit " + texto`. Respeta EXACTAMENTE espacios, mayúsculas y signos del enunciado (el test compara el texto).
- Toast más largo en pantalla → `Toast.LENGTH_LONG`.
- Si el orden en el enunciado es primero EditText y luego botón, cambia el orden en el XML (normalmente da igual para el test, pero mejor igual que el enunciado).

---

## 02. Toast con texto fijo (sin EditText)

**Enunciat:** Crea un botó amb text "Saluda". Quan el cliquem ha de sortir un Toast amb el text "Hola món".

Carpeta: `proyectos/02-toast-texto-fijo/`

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
        android:text="Saluda" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            Toast.makeText(this, "Hola món", Toast.LENGTH_SHORT).show()
        }
    }
}
```

**Si te piden otra cosa:**

- Si no hay EditText, NO lo pongas en el XML (el enunciado dice que no pongas nada más).
- Cambia `"Hola món"` por el texto que pidan.

---

## 03. Avisar si el EditText está vacío

**Enunciat:** Botó "Enviar" i un EditText. Si el camp és buit, Toast "El camp està buit". Si no, Toast "Has escrit <text>".

Carpeta: `proyectos/03-campo-vacio/`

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
        android:text="Enviar" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val texto: String = editText.text.toString()
            if (texto.isBlank()) {
                Toast.makeText(this, "El camp està buit", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Has escrit " + texto, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
```

**Si te piden otra cosa:**

- `isBlank()` = vacío o solo espacios. `isEmpty()` = vacío de verdad ("   " NO cuenta como vacío).
- Para marcar error en el propio campo en vez de Toast: `editText.error = "Camp obligatori"`.

---

## 04. Toast en MAYÚSCULAS / minúsculas

**Enunciat:** EditText i botó "Majúscules". En clicar, Toast amb el text escrit en majúscules.

Carpeta: `proyectos/04-mayusculas-minusculas/`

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
        android:text="Majúscules" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val texto: String = editText.text.toString()
            Toast.makeText(this, texto.uppercase(), Toast.LENGTH_SHORT).show()
        }
    }
}
```

**Si te piden otra cosa:**

- Minúsculas → `texto.lowercase()`.
- Primera letra en mayúscula → `texto.replaceFirstChar { it.uppercase() }`.
- Con prefijo → `"Has escrit " + texto.uppercase()`.

---

## 05. Contar caracteres

**Enunciat:** EditText i botó "Comptar". Toast: "El text té N caràcters".

Carpeta: `proyectos/05-longitud-texto/`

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
        android:text="Comptar" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val texto: String = editText.text.toString()
            val longitud: Int = texto.length
            Toast.makeText(this, "El text té " + longitud + " caràcters", Toast.LENGTH_SHORT).show()
        }
    }
}
```

**Si te piden otra cosa:**

- Sin contar espacios → `texto.replace(" ", "").length`.
- Si piden "llarg"/"curt": `if (longitud > 10) "Text llarg" else "Text curt"`.
- OJO: `"texto " + numero` funciona; `numero + " texto"` NO compila. Empieza siempre por un String.

---

## 06. Texto al revés

**Enunciat:** EditText i botó "Invertir". Toast amb el text del revés (hola → aloh).

Carpeta: `proyectos/06-texto-al-reves/`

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
        android:text="Invertir" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val texto: String = editText.text.toString()
            Toast.makeText(this, texto.reversed(), Toast.LENGTH_SHORT).show()
        }
    }
}
```

**Si te piden otra cosa:**

- Al revés y en mayúsculas → `texto.reversed().uppercase()`.

---

## 07. Saludo con el nombre

**Enunciat:** EditText per al nom i botó "Saludar". Toast: "Hola, <nom>!".

Carpeta: `proyectos/07-saludo-nombre/`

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

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Saludar" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editNom: EditText = findViewById(R.id.editNom)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val nom: String = editNom.text.toString()
            Toast.makeText(this, "Hola, " + nom + "!", Toast.LENGTH_SHORT).show()
        }
    }
}
```

**Si te piden otra cosa:**

- Si cambias el id en el XML (`@+id/editNom`) cambia también `R.id.editNom` en el Kotlin. Tienen que coincidir.
- Equivalente con plantilla: `"Hola, $nom!"` (hace lo mismo que con +).

---

## 08. Toast y vaciar el EditText

**Enunciat:** EditText i botó "Enviar". Mostra Toast "Has escrit <text>" i després buida el camp.

Carpeta: `proyectos/08-borrar-tras-pulsar/`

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
        android:text="Enviar" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val texto: String = editText.text.toString()
            Toast.makeText(this, "Has escrit " + texto, Toast.LENGTH_SHORT).show()
            editText.setText("")
        }
    }
}
```

**Si te piden otra cosa:**

- Importante: lee el texto ANTES de borrarlo.
- Poner un texto por defecto → `editText.setText("Escriu aquí")`.

---

## 09. Mostrar en un TextView (en vez de Toast)

**Enunciat:** EditText, botó "Mostrar" i un TextView. En clicar, el TextView mostra "Has escrit <text>".

Carpeta: `proyectos/09-mostrar-en-textview/`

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
        android:text="Mostrar" />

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

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)
        val textView: TextView = findViewById(R.id.textView)

        button.setOnClickListener {
            val texto: String = editText.text.toString()
            textView.text = "Has escrit " + texto
        }
    }
}
```

**Si te piden otra cosa:**

- Toast Y TextView a la vez → añade la línea del Toast debajo.
- Añadir en vez de sustituir (historial) → `textView.text = textView.text.toString() + texto + "\n"`.
- Texto inicial del TextView → `android:text="..."` en el XML.

---

## 10. Dos EditText: nombre y apellido

**Enunciat:** Dos EditText (nom i cognom) i botó "Unir". Toast: "<nom> <cognom>".

Carpeta: `proyectos/10-nombre-y-apellido/`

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
        android:id="@+id/editCognom"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="textPersonName" />

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Unir" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editNom: EditText = findViewById(R.id.editNom)
        val editCognom: EditText = findViewById(R.id.editCognom)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val nom: String = editNom.text.toString()
            val cognom: String = editCognom.text.toString()
            Toast.makeText(this, nom + " " + cognom, Toast.LENGTH_SHORT).show()
        }
    }
}
```

**Si te piden otra cosa:**

- Si alguno vacío → `if (nom.isBlank() || cognom.isBlank()) { Toast "Omple tots els camps" }`.
- Comparar si son iguales → `if (nom == cognom)` (en Kotlin `==` compara el contenido de Strings).

---

## 11. Comprobar contraseña

**Enunciat:** EditText (contrasenya) i botó "Entrar". Si és "1234" → Toast "Correcte", si no → "Incorrecte".

Carpeta: `proyectos/11-contrasena/`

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
        android:inputType="textPassword" />

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Entrar" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val texto: String = editText.text.toString()
            if (texto == "1234") {
                Toast.makeText(this, "Correcte", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Incorrecte", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
```

**Si te piden otra cosa:**

- `inputType="textPassword"` hace que salgan puntitos. Si no lo piden, usa `text`.
- Ignorando mayúsculas → `texto.equals("admin", ignoreCase = true)`.
- Usuario + contraseña → dos EditText y `if (usuari == "admin" && pass == "1234")`.

---

## 12. Contiene / empieza por / acaba en

**Enunciat:** EditText i botó "Comprovar". Si el text conté "hola" → Toast "Conté hola", si no → "No conté hola".

Carpeta: `proyectos/12-contiene-palabra/`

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
        android:text="Comprovar" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val texto: String = editText.text.toString()
            if (texto.contains("hola", ignoreCase = true)) {
                Toast.makeText(this, "Conté hola", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "No conté hola", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
```

**Si te piden otra cosa:**

- Empieza por → `texto.startsWith("A")`. Acaba en → `texto.endsWith(".")`.
- Email válido (básico) → `texto.contains("@") && texto.contains(".")`.
- Quita `ignoreCase = true` si debe distinguir mayúsculas.

---

## 13. Contar vocales

**Enunciat:** EditText i botó "Vocals". Toast: "Té N vocals".

Carpeta: `proyectos/13-contar-vocales/`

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
        android:text="Vocals" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val texto: String = editText.text.toString().lowercase()
            var vocales: Int = 0
            for (c in texto) {
                if ("aeiouàèéíòóúï".contains(c)) {
                    vocales++
                }
            }
            Toast.makeText(this, "Té " + vocales + " vocals", Toast.LENGTH_SHORT).show()
        }
    }
}
```

**Si te piden otra cosa:**

- Contar una letra concreta → `if (c == 'a')` (comillas simples = Char).
- Consonantes → `if (c.isLetter() && !"aeiou...".contains(c))`.
- Contar espacios → `if (c == ' ')`.

---

## 14. ¿Es palíndromo?

**Enunciat:** EditText i botó "Comprovar". Toast "És palíndrom" o "No és palíndrom".

Carpeta: `proyectos/14-palindromo/`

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
        android:text="Comprovar" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val texto: String = editText.text.toString().lowercase().replace(" ", "")
            if (texto == texto.reversed()) {
                Toast.makeText(this, "És palíndrom", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "No és palíndrom", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
```

**Si te piden otra cosa:**

- `replace(" ", "")` quita espacios para que "anul la luna" funcione.

---

## 15. Contar palabras

**Enunciat:** EditText i botó "Paraules". Toast: "Hi ha N paraules".

Carpeta: `proyectos/15-contar-palabras/`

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
        android:text="Paraules" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val texto: String = editText.text.toString().trim()
            var palabras: Int = 0
            if (texto.isNotEmpty()) {
                palabras = texto.split(Regex("\\s+")).size
            }
            Toast.makeText(this, "Hi ha " + palabras + " paraules", Toast.LENGTH_SHORT).show()
        }
    }
}
```

**Si te piden otra cosa:**

- Primera palabra → `texto.split(" ")[0]`.
- `trim()` quita espacios del principio y final.

---



# Ejercicios con NÚMEROS

Cada ejercicio: enunciado inventado, XML, Kotlin y qué cambiar si piden otra cosa.

---

## 16. Par o impar

**Enunciat:** EditText numèric i botó "Comprovar". Toast "<n> és parell" o "<n> és senar".

Carpeta: `proyectos/16-par-impar/`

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
        android:inputType="numberSigned" />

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

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val numero: Int? = editText.text.toString().toIntOrNull()
            if (numero == null) {
                Toast.makeText(this, "Introdueix un número", Toast.LENGTH_SHORT).show()
            } else if (numero % 2 == 0) {
                Toast.makeText(this, "El " + numero + " és parell", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "El " + numero + " és senar", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
```

**Si te piden otra cosa:**

- Catalán: par = **parell**, impar = **senar**. Castellano: par / impar.
- Múltiplo de 3 → `numero % 3 == 0`. Múltiplo de 5 → `% 5`.
- `toIntOrNull()` devuelve null si no es número (no peta). `toInt()` peta si está vacío.
- Solo positivos → `inputType="number"`; con negativos → `numberSigned`.

---

## 17. Positivo, negativo o cero

**Enunciat:** EditText numèric i botó. Toast "Positiu", "Negatiu" o "Zero".

Carpeta: `proyectos/17-positivo-negativo-cero/`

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
        android:inputType="numberSigned" />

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

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val numero: Int? = editText.text.toString().toIntOrNull()
            val mensaje: String
            if (numero == null) {
                mensaje = "Introdueix un número"
            } else if (numero > 0) {
                mensaje = "Positiu"
            } else if (numero < 0) {
                mensaje = "Negatiu"
            } else {
                mensaje = "Zero"
            }
            Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
        }
    }
}
```

**Si te piden otra cosa:**

- Truco: guardar el texto en `mensaje` y hacer un solo Toast al final. Sirve para cualquier ejercicio con varios casos.
- Hace falta `inputType="numberSigned"` para poder escribir el signo menos.

---

## 18. Sumar dos números

**Enunciat:** Dos EditText numèrics i botó "Sumar". Toast: "La suma és <resultat>".

Carpeta: `proyectos/18-suma-dos-numeros/`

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
        android:id="@+id/editNum1"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="numberSigned" />

    <EditText
        android:id="@+id/editNum2"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="numberSigned" />

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Sumar" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editNum1: EditText = findViewById(R.id.editNum1)
        val editNum2: EditText = findViewById(R.id.editNum2)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val num1: Int? = editNum1.text.toString().toIntOrNull()
            val num2: Int? = editNum2.text.toString().toIntOrNull()
            if (num1 == null || num2 == null) {
                Toast.makeText(this, "Introdueix dos números", Toast.LENGTH_SHORT).show()
            } else {
                val suma: Int = num1 + num2
                Toast.makeText(this, "La suma és " + suma, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
```

**Si te piden otra cosa:**

- Resta `num1 - num2`, multiplicación `num1 * num2`, resto `num1 % num2`.
- Decimales → cambia `Int?` por `Double?`, `toIntOrNull()` por `toDoubleOrNull()` y `inputType="numberDecimal|numberSigned"`.
- OJO: si no conviertes a número, `"2" + "3"` da "23" (concatena).

---

## 19. Calculadora con 4 botones

**Enunciat:** Dos EditText, botons "+", "-", "*", "/" i un TextView amb el resultat. Si es divideix per 0, Toast "No es pot dividir per 0".

Carpeta: `proyectos/19-calculadora/`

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
        android:id="@+id/editNum1"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="numberDecimal|numberSigned" />

    <EditText
        android:id="@+id/editNum2"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="numberDecimal|numberSigned" />

    <Button
        android:id="@+id/buttonSumar"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="+" />

    <Button
        android:id="@+id/buttonRestar"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="-" />

    <Button
        android:id="@+id/buttonMultiplicar"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="*" />

    <Button
        android:id="@+id/buttonDividir"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="/" />

    <TextView
        android:id="@+id/textResultat"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:textSize="18sp"
        android:text="" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editNum1: EditText = findViewById(R.id.editNum1)
        val editNum2: EditText = findViewById(R.id.editNum2)
        val buttonSumar: Button = findViewById(R.id.buttonSumar)
        val buttonRestar: Button = findViewById(R.id.buttonRestar)
        val buttonMultiplicar: Button = findViewById(R.id.buttonMultiplicar)
        val buttonDividir: Button = findViewById(R.id.buttonDividir)
        val textResultat: TextView = findViewById(R.id.textResultat)

        buttonSumar.setOnClickListener {
            val num1: Double = editNum1.text.toString().toDoubleOrNull() ?: 0.0
            val num2: Double = editNum2.text.toString().toDoubleOrNull() ?: 0.0
            textResultat.text = "Resultat: " + (num1 + num2)
        }

        buttonRestar.setOnClickListener {
            val num1: Double = editNum1.text.toString().toDoubleOrNull() ?: 0.0
            val num2: Double = editNum2.text.toString().toDoubleOrNull() ?: 0.0
            textResultat.text = "Resultat: " + (num1 - num2)
        }

        buttonMultiplicar.setOnClickListener {
            val num1: Double = editNum1.text.toString().toDoubleOrNull() ?: 0.0
            val num2: Double = editNum2.text.toString().toDoubleOrNull() ?: 0.0
            textResultat.text = "Resultat: " + (num1 * num2)
        }

        buttonDividir.setOnClickListener {
            val num1: Double = editNum1.text.toString().toDoubleOrNull() ?: 0.0
            val num2: Double = editNum2.text.toString().toDoubleOrNull() ?: 0.0
            if (num2 == 0.0) {
                Toast.makeText(this, "No es pot dividir per 0", Toast.LENGTH_SHORT).show()
            } else {
                textResultat.text = "Resultat: " + (num1 / num2)
            }
        }
    }
}
```

**Si te piden otra cosa:**

- `?: 0.0` = si no es número, usa 0.
- Con enteros → `Int`, `toIntOrNull() ?: 0` y `if (num2 == 0)`. OJO: `7 / 2` con Int da 3.
- Resultado con 2 decimales → `String.format("%.2f", num1 / num2)`.
- Resultado en Toast → cambia `textResultat.text = ...` por el Toast (y borra el TextView del XML).
- Pon el resultado entre paréntesis: `"Resultat: " + (num1 + num2)`. Sin paréntesis concatena: "Resultat: 23".

---

## 20. Doble / cuadrado de un número

**Enunciat:** EditText numèric i botó "Calcular". Toast: "El doble és X i el quadrat és Y".

Carpeta: `proyectos/20-doble-y-cuadrado/`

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
        android:inputType="numberSigned" />

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Calcular" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val numero: Int? = editText.text.toString().toIntOrNull()
            if (numero == null) {
                Toast.makeText(this, "Introdueix un número", Toast.LENGTH_SHORT).show()
            } else {
                val doble: Int = numero * 2
                val cuadrado: Int = numero * numero
                Toast.makeText(this, "El doble és " + doble + " i el quadrat és " + cuadrado, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
```

**Si te piden otra cosa:**

- Triple → `numero * 3`. Mitad → `numero / 2.0` (con .0 para que dé decimales).
- Cubo → `numero * numero * numero`.

---

## 21. Mayor de edad

**Enunciat:** EditText (edat) i botó "Comprovar". Si ≥ 18 → "Ets major d'edat", si no → "Ets menor d'edat".

Carpeta: `proyectos/21-mayor-de-edad/`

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
        android:id="@+id/editEdat"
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

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editEdat: EditText = findViewById(R.id.editEdat)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val edat: Int? = editEdat.text.toString().toIntOrNull()
            if (edat == null) {
                Toast.makeText(this, "Introdueix l'edat", Toast.LENGTH_SHORT).show()
            } else if (edat >= 18) {
                Toast.makeText(this, "Ets major d'edat", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Ets menor d'edat", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
```

**Si te piden otra cosa:**

- El apóstrofo dentro de comillas dobles va tal cual: `"major d'edat"`.
- Jubilado → añade `else if (edat >= 65)` ANTES del `>= 18`.

---

## 22. El mayor de dos números

**Enunciat:** Dos EditText i botó "Comparar". Toast: "El més gran és X" o "Són iguals".

Carpeta: `proyectos/22-mayor-de-dos/`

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
        android:id="@+id/editNum1"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="numberSigned" />

    <EditText
        android:id="@+id/editNum2"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="numberSigned" />

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Comparar" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editNum1: EditText = findViewById(R.id.editNum1)
        val editNum2: EditText = findViewById(R.id.editNum2)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val num1: Int? = editNum1.text.toString().toIntOrNull()
            val num2: Int? = editNum2.text.toString().toIntOrNull()
            if (num1 == null || num2 == null) {
                Toast.makeText(this, "Introdueix dos números", Toast.LENGTH_SHORT).show()
            } else if (num1 > num2) {
                Toast.makeText(this, "El més gran és " + num1, Toast.LENGTH_SHORT).show()
            } else if (num2 > num1) {
                Toast.makeText(this, "El més gran és " + num2, Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Són iguals", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
```

**Si te piden otra cosa:**

- El menor → cambia `>` por `<` y "més gran" por "més petit".
- Atajo: `maxOf(num1, num2)` / `minOf(num1, num2)`.

---

## 23. Número dentro de un rango

**Enunciat:** EditText i botó. Si el número és entre 1 i 10 → "Dins del rang", si no → "Fora del rang".

Carpeta: `proyectos/23-rango-1-10/`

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
        android:inputType="numberSigned" />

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

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val numero: Int? = editText.text.toString().toIntOrNull()
            if (numero == null) {
                Toast.makeText(this, "Introdueix un número", Toast.LENGTH_SHORT).show()
            } else if (numero >= 1 && numero <= 10) {
                Toast.makeText(this, "Dins del rang", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Fora del rang", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
```

**Si te piden otra cosa:**

- Equivalente Kotlin: `numero in 1..10`.
- Cambia 1 y 10 por los límites que pidan.

---

## 24. Nota → Suspès / Aprovat / Notable / Excel·lent

**Enunciat:** EditText (nota 0-10) i botó. Toast: <5 Suspès, <7 Aprovat, <9 Notable, si no Excel·lent.

Carpeta: `proyectos/24-nota-calificacion/`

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
        android:id="@+id/editNota"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="numberDecimal" />

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Avaluar" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editNota: EditText = findViewById(R.id.editNota)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val nota: Double? = editNota.text.toString().toDoubleOrNull()
            val mensaje: String
            if (nota == null || nota < 0 || nota > 10) {
                mensaje = "Nota no vàlida"
            } else if (nota < 5) {
                mensaje = "Suspès"
            } else if (nota < 7) {
                mensaje = "Aprovat"
            } else if (nota < 9) {
                mensaje = "Notable"
            } else {
                mensaje = "Excel·lent"
            }
            Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
        }
    }
}
```

**Si te piden otra cosa:**

- Si solo piden aprobado/suspenso, deja solo `if (nota < 5) ... else ...`.
- Nota entera → `Int?` y `toIntOrNull()`.

---

## 25. ¿Es múltiplo?

**Enunciat:** Dos EditText (A i B) i botó. Toast "A és múltiple de B" o "A no és múltiple de B".

Carpeta: `proyectos/25-multiplo/`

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
        android:id="@+id/editNum1"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="number" />

    <EditText
        android:id="@+id/editNum2"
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

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editNum1: EditText = findViewById(R.id.editNum1)
        val editNum2: EditText = findViewById(R.id.editNum2)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val num1: Int? = editNum1.text.toString().toIntOrNull()
            val num2: Int? = editNum2.text.toString().toIntOrNull()
            if (num1 == null || num2 == null || num2 == 0) {
                Toast.makeText(this, "Números no vàlids", Toast.LENGTH_SHORT).show()
            } else if (num1 % num2 == 0) {
                Toast.makeText(this, num1.toString() + " és múltiple de " + num2, Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, num1.toString() + " no és múltiple de " + num2, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
```

**Si te piden otra cosa:**

- Si el mensaje EMPIEZA por un número, pon `.toString()`: `num1.toString() + " és..."`.
- Divisible = múltiplo, misma condición.

---

## 26. Tabla de multiplicar en un TextView

**Enunciat:** EditText numèric, botó "Taula" i TextView. Mostra la taula del número (1 a 10).

Carpeta: `proyectos/26-tabla-multiplicar/`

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
        android:text="Taula" />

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

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)
        val textView: TextView = findViewById(R.id.textView)

        button.setOnClickListener {
            val numero: Int = editText.text.toString().toIntOrNull() ?: 0
            var resultado: String = ""
            for (i in 1..10) {
                resultado = resultado + numero + " x " + i + " = " + (numero * i) + "\n"
            }
            textView.text = resultado
        }
    }
}
```

**Si te piden otra cosa:**

- `1..10` incluye el 10. `1 until 10` NO incluye el 10.
- Contar del 1 al N → `for (i in 1..numero) { resultado = resultado + i + "\n" }`.
- Cuenta atrás → `for (i in numero downTo 1)`. De 2 en 2 → `for (i in 0..20 step 2)`.
- `\n` = salto de línea.

---

## 27. Adivina el número (aleatorio)

**Enunciat:** EditText i botó "Provar". L'app genera un número de 1 a 100. Toast "És més gran", "És més petit" o "Has encertat!".

Carpeta: `proyectos/27-endevina-numero/`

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

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)
        var numeroSecreto: Int = Random.nextInt(1, 101)

        button.setOnClickListener {
            val numero: Int? = editText.text.toString().toIntOrNull()
            if (numero == null) {
                Toast.makeText(this, "Introdueix un número", Toast.LENGTH_SHORT).show()
            } else if (numero < numeroSecreto) {
                Toast.makeText(this, "És més gran", Toast.LENGTH_SHORT).show()
            } else if (numero > numeroSecreto) {
                Toast.makeText(this, "És més petit", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Has encertat!", Toast.LENGTH_SHORT).show()
                numeroSecreto = Random.nextInt(1, 101)
            }
        }
    }
}
```

**Si te piden otra cosa:**

- `Random.nextInt(1, 101)` = de 1 a 100 (el segundo número NO entra).
- Contar intentos → `var intentos: Int = 0` fuera del listener, `intentos++` dentro y `"Has encertat en " + intentos + " intents"`.

---

## 28. Conversor (ºC → ºF, € → $...)

**Enunciat:** EditText (graus Celsius) i botó "Convertir". Toast: "X ºC són Y ºF".

Carpeta: `proyectos/28-celsius-fahrenheit/`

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
        android:inputType="numberDecimal|numberSigned" />

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Convertir" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val celsius: Double? = editText.text.toString().toDoubleOrNull()
            if (celsius == null) {
                Toast.makeText(this, "Introdueix un número", Toast.LENGTH_SHORT).show()
            } else {
                val fahrenheit: Double = celsius * 9 / 5 + 32
                Toast.makeText(this, celsius.toString() + " ºC són " + String.format("%.2f", fahrenheit) + " ºF", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
```

**Si te piden otra cosa:**

- ºF → ºC: `(f - 32) * 5 / 9`.
- € → $: `euros * 1.08` (o el valor que den). Km → millas: `km * 0.621371`.
- `String.format("%.2f", x)` = 2 decimales. Ojo: en el emulador en catalán/español puede salir con coma.

---

## 29. ¿Es primo?

**Enunciat:** EditText numèric i botó. Toast "És primer" o "No és primer".

Carpeta: `proyectos/29-numero-primo/`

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

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val numero: Int? = editText.text.toString().toIntOrNull()
            if (numero == null) {
                Toast.makeText(this, "Introdueix un número", Toast.LENGTH_SHORT).show()
            } else if (esPrimo(numero)) {
                Toast.makeText(this, "És primer", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "No és primer", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun esPrimo(n: Int): Boolean {
        if (n < 2) {
            return false
        }
        for (i in 2 until n) {
            if (n % i == 0) {
                return false
            }
        }
        return true
    }
}
```

**Si te piden otra cosa:**

- La función `esPrimo` va FUERA de `onCreate` pero DENTRO de la clase (antes de la última `}`).
- Así puedes crear cualquier función auxiliar: `private fun nombre(param: Tipo): TipoRetorno { ... }`.

---

## 30. Factorial

**Enunciat:** EditText numèric i botó. Toast: "El factorial de N és X".

Carpeta: `proyectos/30-factorial/`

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
        android:text="Calcular" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val numero: Int? = editText.text.toString().toIntOrNull()
            if (numero == null || numero < 0) {
                Toast.makeText(this, "Número no vàlid", Toast.LENGTH_SHORT).show()
            } else {
                var factorial: Long = 1
                for (i in 1..numero) {
                    factorial = factorial * i
                }
                Toast.makeText(this, "El factorial de " + numero + " és " + factorial, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
```

**Si te piden otra cosa:**

- Suma del 1 a N → `var suma: Int = 0` y `suma = suma + i`.
- `Long` aguanta números más grandes que `Int` (hasta 20!).

---

## 31. Año bisiesto

**Enunciat:** EditText (any) i botó. Toast "És de traspàs" o "No és de traspàs".

Carpeta: `proyectos/31-any-traspas/`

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

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val any: Int? = editText.text.toString().toIntOrNull()
            if (any == null) {
                Toast.makeText(this, "Introdueix un any", Toast.LENGTH_SHORT).show()
            } else if ((any % 4 == 0 && any % 100 != 0) || any % 400 == 0) {
                Toast.makeText(this, "És de traspàs", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "No és de traspàs", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
```

**Si te piden otra cosa:**

- `&&` = y, `||` = o, `!=` = distinto.

---



# Ejercicios con BOTONES / contadores

Cada ejercicio: enunciado inventado, XML, Kotlin y qué cambiar si piden otra cosa.

---

## 32. Contador de clics

**Enunciat:** Un botó "Clica". Cada clic mostra Toast "Has clicat N vegades".

Carpeta: `proyectos/32-contador-clics/`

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
        android:text="Clica" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val button: Button = findViewById(R.id.button)
        var contador: Int = 0

        button.setOnClickListener {
            contador++
            Toast.makeText(this, "Has clicat " + contador + " vegades", Toast.LENGTH_SHORT).show()
        }
    }
}
```

**Si te piden otra cosa:**

- La variable `contador` va FUERA del `setOnClickListener` (si no, vuelve a 0 en cada clic).
- Mostrarlo en el propio botón → `button.text = "Clics: " + contador`.
- Cada 5 clics algo especial → `if (contador % 5 == 0)`.

---

## 33. Botones + y − con un TextView

**Enunciat:** TextView amb "0", botó "+" i botó "-". Cada botó suma o resta 1 al número del TextView.

Carpeta: `proyectos/33-sumar-restar-textview/`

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
        android:text="0" />

    <Button
        android:id="@+id/buttonMas"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="+" />

    <Button
        android:id="@+id/buttonMenos"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="-" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textView: TextView = findViewById(R.id.textView)
        val buttonMas: Button = findViewById(R.id.buttonMas)
        val buttonMenos: Button = findViewById(R.id.buttonMenos)
        var contador: Int = 0

        buttonMas.setOnClickListener {
            contador++
            textView.text = contador.toString()
        }

        buttonMenos.setOnClickListener {
            contador--
            textView.text = contador.toString()
        }
    }
}
```

**Si te piden otra cosa:**

- `textView.text = contador` NO compila: hay que poner `contador.toString()`.
- Que no baje de 0 → `if (contador > 0) { contador-- }`.
- Botón Reset → otro botón con `contador = 0` y `textView.text = "0"`.

---

## 34. Dos botones: Mostrar y Borrar

**Enunciat:** EditText, botó "Mostrar" (Toast amb el text) i botó "Esborrar" (buida el camp i mostra Toast "Esborrat").

Carpeta: `proyectos/34-dos-botones-mostrar-borrar/`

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
        android:id="@+id/buttonMostrar"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Mostrar" />

    <Button
        android:id="@+id/buttonEsborrar"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Esborrar" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText: EditText = findViewById(R.id.editText)
        val buttonMostrar: Button = findViewById(R.id.buttonMostrar)
        val buttonEsborrar: Button = findViewById(R.id.buttonEsborrar)

        buttonMostrar.setOnClickListener {
            val texto: String = editText.text.toString()
            Toast.makeText(this, texto, Toast.LENGTH_SHORT).show()
        }

        buttonEsborrar.setOnClickListener {
            editText.setText("")
            Toast.makeText(this, "Esborrat", Toast.LENGTH_SHORT).show()
        }
    }
}
```

**Si te piden otra cosa:**

- Cada botón: su `<Button>` en el XML con id distinto + su `findViewById` + su `setOnClickListener`.
- Desactivar un botón → `button.isEnabled = false`.

---

## 35. Cambiar el texto del botón / alternar

**Enunciat:** Botó "ON". Cada cop que el cliques canvia entre "ON" i "OFF" i mostra Toast amb l'estat.

Carpeta: `proyectos/35-cambiar-texto-boton/`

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
        android:text="ON" />

</LinearLayout>
```

**MainActivity.kt**

```kotlin
package com.ieti.fitatest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            if (button.text.toString() == "ON") {
                button.text = "OFF"
            } else {
                button.text = "ON"
            }
            Toast.makeText(this, "Estat: " + button.text, Toast.LENGTH_SHORT).show()
        }
    }
}
```

**Si te piden otra cosa:**

- Poner en el botón lo que escribe el usuario → `button.text = editText.text.toString()`.

---



# 05 · Errores típicos y cómo arreglarlos rápido

| Síntoma | Causa | Arreglo |
|---|---|---|
| `R` en rojo / `Unresolved reference: R` | La línea `package` no coincide con el namespace, o falta sincronizar | Revisa la 1ª línea del .kt = `namespace` del build.gradle. Luego **Build → Rebuild Project** |
| `Unresolved reference: editText` (en `R.id.editText`) | El id del XML es otro | Haz que `@+id/xxx` del XML y `R.id.xxx` del Kotlin sean iguales |
| Una clase en rojo (Toast, Button...) | Falta el import | Cursor encima → **Alt + Enter** → Import |
| `None of the following functions can be called...` en un `+` | Empiezas a concatenar por un número | `"texto " + numero` o `numero.toString() + "..."` |
| `Type mismatch: inferred type is Int but CharSequence` | `textView.text = numero` | `textView.text = numero.toString()` |
| La app se cierra al pulsar el botón | `toInt()` con el campo vacío o con letras | Usa `toIntOrNull()` y comprueba `null` |
| La app se cierra al abrirse | `findViewById` de un id que no existe en el XML | Revisa ids |
| `Val cannot be reassigned` | Has usado `val` y la cambias | Cámbiala a `var` |
| El botón sale en MAYÚSCULAS | Tema Material | `android:textAllCaps="false"` |
| `7 / 2` da 3 | División de enteros | Usa `Double` o `7 / 2.0` |
| El test falla pero la app funciona | Texto no idéntico o algo de más | Compara letra a letra con el enunciado (espacios, acentos, `:`) y quita lo que sobre |
| El test no conecta | Appium no está corriendo | Terminal: `appium &` |
| Gradle tarda/se queda colgado | Primer sync | Espera; si no, **File → Invalidate Caches / Restart** |
| He roto el archivo | — | Clic derecho → **Local History → Show History** → Revert. O Ctrl+Z |

## Atajos de Android Studio (Linux)

| Acción | Atajo |
|---|---|
| Importar / arreglo rápido | Alt + Enter |
| Formatear código | Ctrl + Alt + L |
| Buscar en el archivo | Ctrl + F |
| Ejecutar | Shift + F10 |
| Deshacer | Ctrl + Z |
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

# 08 · TableLayout (formularios y rejillas en tabla)

## Qué es

Un **TableLayout** coloca los elementos en **filas y columnas**, como una tabla de Excel:

- Cada fila es un **TableRow**.
- Cada elemento dentro de un TableRow es una **celda** (columna 0, 1, 2...).
- El número de columnas lo marca la fila que más elementos tiene.
- Un elemento puesto **directo** en el TableLayout (sin TableRow) ocupa toda la fila.
- Dentro de un TableRow no hace falta `layout_width` ni `layout_height` (los pone solo).

```xml
<TableLayout
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:stretchColumns="1">

    <TableRow>
        <TextView android:text="Nom:" />       <!-- columna 0 -->
        <EditText android:id="@+id/editNom" />  <!-- columna 1 -->
    </TableRow>

</TableLayout>
```

## Atributos clave

| Atributo | Dónde | Qué hace |
|---|---|---|
| `android:stretchColumns="1"` | TableLayout | La columna 1 se estira para ocupar el ancho sobrante |
| `android:stretchColumns="*"` | TableLayout | Todas las columnas se reparten el ancho |
| `android:shrinkColumns="0"` | TableLayout | La columna 0 se encoge si no cabe |
| `android:layout_span="2"` | Celda | La celda ocupa 2 columnas |
| `android:layout_column="1"` | Celda | Pone la celda en la columna 1 (deja la 0 vacía) |
| `android:gravity="center"` | Celda / TableRow | Centra el contenido |

Las columnas se cuentan **desde 0**.

## En el Design visual

1. En el XML, si el root es un ConstraintLayout, lo más fácil es cambiarlo: pestaña **Code** → pega la plantilla de abajo → vuelve a **Design**.
2. O arrastra Palette → **Layouts → TableLayout** a la pantalla.
3. Palette → **Layouts → TableRow** y suéltalo **dentro** del TableLayout (míralo en el **Component Tree**, abajo a la izquierda: tiene que quedar colgando del TableLayout).
4. Arrastra Button / Plain Text / TextView **dentro** de cada TableRow (otra vez, compruébalo en el Component Tree).
5. Selecciona el TableLayout → Attributes → busca `stretchColumns` y pon `1` o `*`.
6. Para que una celda ocupe varias columnas: selecciónala → Attributes → `layout_span`.

Si algo cae en el sitio equivocado, en el Component Tree puedes arrastrarlo dentro del TableRow correcto.

## Plantilla de activity_main.xml

```xml
<?xml version="1.0" encoding="utf-8"?>
<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:padding="16dp"
    android:stretchColumns="1">

    <TableRow>
        <!-- celdas aquí -->
    </TableRow>

</TableLayout>
```

El Kotlin **no cambia** por usar TableLayout: los `findViewById` y `setOnClickListener` son iguales que siempre. Solo usas `TableLayout` / `TableRow` en Kotlin si creas filas desde código (ejercicio 56).

---

## 50. Formulario en tabla (etiqueta + campo)

**Enunciat:** Fes un TableLayout amb dues files: "Nom:" + EditText i "Edat:" + EditText. A sota, un botó "Enviar" que mostra un Toast "Nom: <nom>, Edat: <edat>".

Carpeta: `proyectos/50-table-formulario/`

**En el Design:**

- Arrastra un **TableLayout** (Palette → Layouts). En Attributes pon `stretchColumns` = `1`.
- Dentro, arrastra un **TableRow** por cada fila.
- En cada TableRow: un **TextView** (text `Nom:`) y un **Plain Text** (id `editNom`). Igual para Edat con **Number** (id `editEdat`).
- Última TableRow: un **Button** (id `button`, text `Enviar`, `layout_span` = `2`, `textAllCaps` = false).

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:padding="16dp"
    android:stretchColumns="1">

    <TableRow>
        <TextView
            android:textSize="18sp"
            android:padding="8dp"
            android:text="Nom:" />
        <EditText
            android:id="@+id/editNom"
            android:inputType="textPersonName" />
    </TableRow>

    <TableRow>
        <TextView
            android:textSize="18sp"
            android:padding="8dp"
            android:text="Edat:" />
        <EditText
            android:id="@+id/editEdat"
            android:inputType="number" />
    </TableRow>

    <TableRow>
        <Button
            android:id="@+id/button"
            android:layout_span="2"
            android:textAllCaps="false"
            android:text="Enviar" />
    </TableRow>

</TableLayout>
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
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editNom: EditText = findViewById(R.id.editNom)
        val editEdat: EditText = findViewById(R.id.editEdat)
        val button: Button = findViewById(R.id.button)

        button.setOnClickListener {
            val nom: String = editNom.text.toString()
            val edat: String = editEdat.text.toString()
            Toast.makeText(this, "Nom: " + nom + ", Edat: " + edat, Toast.LENGTH_SHORT).show()
        }
    }
}
```

**Si te piden otra cosa:**

- Más campos → copia una `<TableRow>` entera y cambia texto e id.
- `stretchColumns="1"` = la columna 1 (la de los EditText, se cuenta desde 0) ocupa todo el ancho sobrante.
- `layout_span="2"` = el botón ocupa 2 columnas.

---

## 51. Login en tabla

**Enunciat:** TableLayout amb "Usuari:" + EditText i "Contrasenya:" + EditText (punts). Botó "Entrar": si és admin / 1234 → Toast "Correcte", si no → "Incorrecte".

Carpeta: `proyectos/51-table-login/`

**En el Design:**

- Igual que el 50. Para la contraseña usa Palette → Text → **Password** (o inputType `textPassword`).

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:padding="16dp"
    android:stretchColumns="1">

    <TableRow>
        <TextView
            android:textSize="18sp"
            android:padding="8dp"
            android:text="Usuari:" />
        <EditText
            android:id="@+id/editUsuari"
            android:inputType="text" />
    </TableRow>

    <TableRow>
        <TextView
            android:textSize="18sp"
            android:padding="8dp"
            android:text="Contrasenya:" />
        <EditText
            android:id="@+id/editPass"
            android:inputType="textPassword" />
    </TableRow>

    <TableRow>
        <Button
            android:id="@+id/button"
            android:layout_span="2"
            android:textAllCaps="false"
            android:text="Entrar" />
    </TableRow>

</TableLayout>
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
```

**Si te piden otra cosa:**

- Mostrar en TextView en vez de Toast → añade otra TableRow con un TextView y `textView.text = ...`.

---

## 52. Calculadora en tabla

**Enunciat:** TableLayout: fila "Número 1:" + EditText, fila "Número 2:" + EditText, fila amb 4 botons (+ - * /) i fila "Resultat:" + TextView.

Carpeta: `proyectos/52-table-calculadora/`

**En el Design:**

- TableLayout con `stretchColumns` = `*` (todas las columnas se reparten el ancho).
- Fila de botones: una TableRow con 4 **Button** (ids `buttonSumar`, `buttonRestar`, `buttonMultiplicar`, `buttonDividir`).
- Los EditText de las filas 1 y 2 quedan en la columna 1; si quieres que ocupen todo el ancho ponles `layout_span` = `3`.
- Última fila: TextView `Resultat:` + TextView vacío con id `textResultat`.

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:padding="16dp"
    android:stretchColumns="*">

    <TableRow>
        <TextView
            android:textSize="18sp"
            android:padding="8dp"
            android:text="Número 1:" />
        <EditText
            android:id="@+id/editNum1"
            android:inputType="numberDecimal|numberSigned" />
    </TableRow>

    <TableRow>
        <TextView
            android:textSize="18sp"
            android:padding="8dp"
            android:text="Número 2:" />
        <EditText
            android:id="@+id/editNum2"
            android:inputType="numberDecimal|numberSigned" />
    </TableRow>

    <TableRow>
        <Button
            android:id="@+id/buttonSumar"
            android:textAllCaps="false"
            android:text="+" />
        <Button
            android:id="@+id/buttonRestar"
            android:textAllCaps="false"
            android:text="-" />
        <Button
            android:id="@+id/buttonMultiplicar"
            android:textAllCaps="false"
            android:text="*" />
        <Button
            android:id="@+id/buttonDividir"
            android:textAllCaps="false"
            android:text="/" />
    </TableRow>

    <TableRow>
        <TextView
            android:textSize="18sp"
            android:padding="8dp"
            android:text="Resultat:" />
        <TextView
            android:id="@+id/textResultat"
            android:textSize="18sp"
            android:padding="8dp"
            android:text="" />
    </TableRow>

</TableLayout>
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
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editNum1: EditText = findViewById(R.id.editNum1)
        val editNum2: EditText = findViewById(R.id.editNum2)
        val buttonSumar: Button = findViewById(R.id.buttonSumar)
        val buttonRestar: Button = findViewById(R.id.buttonRestar)
        val buttonMultiplicar: Button = findViewById(R.id.buttonMultiplicar)
        val buttonDividir: Button = findViewById(R.id.buttonDividir)
        val textResultat: TextView = findViewById(R.id.textResultat)

        buttonSumar.setOnClickListener {
            val num1: Double = editNum1.text.toString().toDouble()
            val num2: Double = editNum2.text.toString().toDouble()
            textResultat.text = (num1 + num2).toString()
        }

        buttonRestar.setOnClickListener {
            val num1: Double = editNum1.text.toString().toDouble()
            val num2: Double = editNum2.text.toString().toDouble()
            textResultat.text = (num1 - num2).toString()
        }

        buttonMultiplicar.setOnClickListener {
            val num1: Double = editNum1.text.toString().toDouble()
            val num2: Double = editNum2.text.toString().toDouble()
            textResultat.text = (num1 * num2).toString()
        }

        buttonDividir.setOnClickListener {
            val num1: Double = editNum1.text.toString().toDouble()
            val num2: Double = editNum2.text.toString().toDouble()
            if (num2 == 0.0) {
                Toast.makeText(this, "No es pot dividir per 0", Toast.LENGTH_SHORT).show()
            } else {
                textResultat.text = (num1 / num2).toString()
            }
        }
    }
}
```

**Si te piden otra cosa:**

- Sin comprobación (como pediste): con un campo vacío la app se cierra.
- Con enteros → `Int` y `toInt()`.

---

## 53. Teclado numérico (rejilla de botones)

**Enunciat:** TextView a dalt i una graella de botons 1-9, 0 i C. Cada número s'afegeix al TextView; C l'esborra.

Carpeta: `proyectos/53-table-teclado-numerico/`

**En el Design:**

- El TextView va DIRECTO dentro del TableLayout (sin TableRow): así ocupa todo el ancho.
- Debajo, 4 TableRow con 3 botones cada una. Ids `b1`...`b9`, `b0`, `bC`.
- El botón 0 con `layout_span` = `2`.
- TableLayout con `stretchColumns` = `*`.

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:padding="16dp"
    android:stretchColumns="*">

    <TextView
        android:id="@+id/textView"
        android:textSize="28sp"
        android:padding="8dp"
        android:text="" />

    <TableRow>
        <Button
            android:id="@+id/b1"
            android:textAllCaps="false"
            android:text="1" />
        <Button
            android:id="@+id/b2"
            android:textAllCaps="false"
            android:text="2" />
        <Button
            android:id="@+id/b3"
            android:textAllCaps="false"
            android:text="3" />
    </TableRow>

    <TableRow>
        <Button
            android:id="@+id/b4"
            android:textAllCaps="false"
            android:text="4" />
        <Button
            android:id="@+id/b5"
            android:textAllCaps="false"
            android:text="5" />
        <Button
            android:id="@+id/b6"
            android:textAllCaps="false"
            android:text="6" />
    </TableRow>

    <TableRow>
        <Button
            android:id="@+id/b7"
            android:textAllCaps="false"
            android:text="7" />
        <Button
            android:id="@+id/b8"
            android:textAllCaps="false"
            android:text="8" />
        <Button
            android:id="@+id/b9"
            android:textAllCaps="false"
            android:text="9" />
    </TableRow>

    <TableRow>
        <Button
            android:id="@+id/b0"
            android:layout_span="2"
            android:textAllCaps="false"
            android:text="0" />
        <Button
            android:id="@+id/bC"
            android:textAllCaps="false"
            android:text="C" />
    </TableRow>

</TableLayout>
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
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textView: TextView = findViewById(R.id.textView)
        val bC: Button = findViewById(R.id.bC)
        val botones: Array<Button> = arrayOf<Button>(
            findViewById(R.id.b0), findViewById(R.id.b1), findViewById(R.id.b2),
            findViewById(R.id.b3), findViewById(R.id.b4), findViewById(R.id.b5),
            findViewById(R.id.b6), findViewById(R.id.b7), findViewById(R.id.b8),
            findViewById(R.id.b9)
        )

        for (b in botones) {
            b.setOnClickListener {
                textView.text = textView.text.toString() + b.text
            }
        }

        bC.setOnClickListener {
            textView.text = ""
        }
    }
}
```

**Si te piden otra cosa:**

- El `for (b in botones)` evita escribir 10 `setOnClickListener` iguales.
- Botón "OK" que muestre Toast con lo escrito → `Toast.makeText(this, textView.text, ...)`.

---

## 54. Tres en raya (3x3 botones)

**Enunciat:** Graella de 3x3 botons buits. Cada clic posa X o O alternant (si la casella està buida). Botó "Reiniciar" que les buida.

Carpeta: `proyectos/54-table-tres-en-raya/`

**En el Design:**

- 3 TableRow con 3 **Button** cada una (ids `b1`...`b9`, text vacío).
- Última TableRow: **Button** `Reiniciar` con `layout_span` = `3`.
- TableLayout con `stretchColumns` = `*`.

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:padding="16dp"
    android:stretchColumns="*">

    <TableRow>
        <Button
            android:id="@+id/b1"
            android:textAllCaps="false"
            android:text="" />
        <Button
            android:id="@+id/b2"
            android:textAllCaps="false"
            android:text="" />
        <Button
            android:id="@+id/b3"
            android:textAllCaps="false"
            android:text="" />
    </TableRow>

    <TableRow>
        <Button
            android:id="@+id/b4"
            android:textAllCaps="false"
            android:text="" />
        <Button
            android:id="@+id/b5"
            android:textAllCaps="false"
            android:text="" />
        <Button
            android:id="@+id/b6"
            android:textAllCaps="false"
            android:text="" />
    </TableRow>

    <TableRow>
        <Button
            android:id="@+id/b7"
            android:textAllCaps="false"
            android:text="" />
        <Button
            android:id="@+id/b8"
            android:textAllCaps="false"
            android:text="" />
        <Button
            android:id="@+id/b9"
            android:textAllCaps="false"
            android:text="" />
    </TableRow>

    <TableRow>
        <Button
            android:id="@+id/buttonReiniciar"
            android:layout_span="3"
            android:textAllCaps="false"
            android:text="Reiniciar" />
    </TableRow>

</TableLayout>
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
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttonReiniciar: Button = findViewById(R.id.buttonReiniciar)
        val casillas: Array<Button> = arrayOf<Button>(
            findViewById(R.id.b1), findViewById(R.id.b2), findViewById(R.id.b3),
            findViewById(R.id.b4), findViewById(R.id.b5), findViewById(R.id.b6),
            findViewById(R.id.b7), findViewById(R.id.b8), findViewById(R.id.b9)
        )
        var turno: String = "X"

        for (b in casillas) {
            b.setOnClickListener {
                if (b.text.toString() == "") {
                    b.text = turno
                    if (turno == "X") {
                        turno = "O"
                    } else {
                        turno = "X"
                    }
                }
            }
        }

        buttonReiniciar.setOnClickListener {
            for (b in casillas) {
                b.text = ""
            }
            turno = "X"
        }
    }
}
```

**Si te piden otra cosa:**

- Toast con el turno → dentro del `if`: `Toast.makeText(this, "Torn de " + turno, ...)`.

---

## 55. Tabla de datos (solo mostrar)

**Enunciat:** Mostra una taula amb capçalera en negreta (Nom | Edat | Ciutat) i 3 files de dades.

Carpeta: `proyectos/55-table-datos-fija/`

**En el Design:**

- Cada fila = TableRow con 3 **TextView**.
- Cabecera en negrita → en Attributes, `textStyle` = `bold`.
- TableLayout con `stretchColumns` = `*` para repartir el ancho.

**activity_main.xml**

```xml
<?xml version="1.0" encoding="utf-8"?>
<TableLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:padding="16dp"
    android:stretchColumns="*">

    <TableRow>
        <TextView
            android:textStyle="bold"
            android:textSize="18sp"
            android:padding="8dp"
            android:text="Nom" />
        <TextView
            android:textStyle="bold"
            android:textSize="18sp"
            android:padding="8dp"
            android:text="Edat" />
        <TextView
            android:textStyle="bold"
            android:textSize="18sp"
            android:padding="8dp"
            android:text="Ciutat" />
    </TableRow>

    <TableRow>
        <TextView
            android:textSize="18sp"
            android:padding="8dp"
            android:text="Anna" />
        <TextView
            android:textSize="18sp"
            android:padding="8dp"
            android:text="20" />
        <TextView
            android:textSize="18sp"
            android:padding="8dp"
            android:text="Barcelona" />
    </TableRow>

    <TableRow>
        <TextView
            android:textSize="18sp"
            android:padding="8dp"
            android:text="Marc" />
        <TextView
            android:textSize="18sp"
            android:padding="8dp"
            android:text="22" />
        <TextView
            android:textSize="18sp"
            android:padding="8dp"
            android:text="Girona" />
    </TableRow>

    <TableRow>
        <TextView
            android:textSize="18sp"
            android:padding="8dp"
            android:text="Laia" />
        <TextView
            android:textSize="18sp"
            android:padding="8dp"
            android:text="19" />
        <TextView
            android:textSize="18sp"
            android:padding="8dp"
            android:text="Lleida" />
    </TableRow>

</TableLayout>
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
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Aquest exercici no necessita codi: tot està al XML.
    }
}
```

**Si te piden otra cosa:**

- Que la tabla haga scroll si es larga → mete el TableLayout dentro de un ScrollView (ver chuleta 06).
- Línea separadora → `<View android:layout_height="1dp" android:background="#000000" />` entre filas (directo en el TableLayout).

---

## 56. Añadir filas a la tabla desde código

**Enunciat:** EditText (nom), EditText (edat) i botó "Afegir". Cada clic afegeix una fila nova a una taula amb el nom i l'edat.

Carpeta: `proyectos/56-table-anadir-filas/`

**En el Design:**

- Root: LinearLayout vertical (los dos EditText y el botón uno debajo de otro).
- Debajo, un **TableLayout** con id `tabla` y `stretchColumns` = `*`.
- Dentro, una TableRow de cabecera con 2 TextView en negrita (`Nom`, `Edat`).
- Las filas nuevas NO se ponen en el Design: las crea el Kotlin.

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
        android:id="@+id/editEdat"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:inputType="number" />

    <Button
        android:id="@+id/button"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAllCaps="false"
        android:text="Afegir" />

    <TableLayout
        android:id="@+id/tabla"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:stretchColumns="*">

        <TableRow>
            <TextView
                android:textStyle="bold"
                android:textSize="18sp"
                android:text="Nom" />
            <TextView
                android:textStyle="bold"
                android:textSize="18sp"
                android:text="Edat" />
        </TableRow>

    </TableLayout>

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
```

**Si te piden otra cosa:**

- Una columna más → otro `TextView(this)` y otro `fila.addView(...)`.
- Borrar todas las filas menos la cabecera → `tabla.removeViews(1, tabla.childCount - 1)`.
- `18f` = 18 con decimales (textSize pide Float).

---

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

