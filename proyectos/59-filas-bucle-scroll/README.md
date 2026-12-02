# Filas con bucle + scroll ("Fila 1" ... "Fila 50")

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

**Si te piden otra cosa:**

- Otro texto → cambia `"Fila " + i` por el texto EXACTO del enunciado.
- Otro número de filas → cambia `50`. Empezar en 0 → `0..49`.
- Recorrer una lista de nombres → `val nombres: Array<String> = arrayOf("Anna", "Marc")` y `for (nombre in nombres) { ... celda.text = nombre ... }`.
- Dos columnas (número + texto) → otro `TextView(this)` y otro `fila.addView(...)`.
- Al pulsar un botón → root LinearLayout vertical con un Button arriba y el ScrollView debajo (como el ejercicio 57); el `for` va dentro del `setOnClickListener`.
- Imports: `TableLayout`, `TableRow`, `TextView`.
