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

