# Añadir filas a la tabla desde código

**Enunciat:** EditText (nom), EditText (edat) i botó "Afegir". Cada clic afegeix una fila nova a una taula amb el nom i l'edat.

**En el Design:**

- Root: LinearLayout vertical (los dos EditText y el botón uno debajo de otro).
- Debajo, un **TableLayout** con id `tabla` y `stretchColumns` = `*`.
- Dentro, una TableRow de cabecera con 2 TextView en negrita (`Nom`, `Edat`).
- Las filas nuevas NO se ponen en el Design: las crea el Kotlin.

**Si te piden otra cosa:**

- Una columna más → otro `TextView(this)` y otro `fila.addView(...)`.
- Borrar todas las filas menos la cabecera → `tabla.removeViews(1, tabla.childCount - 1)`.
- `18f` = 18 con decimales (textSize pide Float).
