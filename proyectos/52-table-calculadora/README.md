# Calculadora en tabla

**Enunciat:** TableLayout: fila "Número 1:" + EditText, fila "Número 2:" + EditText, fila amb 4 botons (+ - * /) i fila "Resultat:" + TextView.

**En el Design:**

- TableLayout con `stretchColumns` = `*` (todas las columnas se reparten el ancho).
- Fila de botones: una TableRow con 4 **Button** (ids `buttonSumar`, `buttonRestar`, `buttonMultiplicar`, `buttonDividir`).
- Los EditText de las filas 1 y 2 quedan en la columna 1; si quieres que ocupen todo el ancho ponles `layout_span` = `3`.
- Última fila: TextView `Resultat:` + TextView vacío con id `textResultat`.

**Si te piden otra cosa:**

- Sin comprobación (como pediste): con un campo vacío la app se cierra.
- Con enteros → `Int` y `toInt()`.
