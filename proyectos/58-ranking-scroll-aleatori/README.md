# Ranking con scroll (30 jugadores aleatorios)

**Enunciat:** En obrir l'app es mostra un rànquing de 30 jugadors amb punts aleatoris (0-1000), ordenat de més a menys punts, dins d'una taula amb scroll.

**En el Design:**

- Root: **ScrollView** (si el proyecto trae ConstraintLayout, pega este XML en la pestaña Code).
- Dentro: **TableLayout** con id `tabla` y `stretchColumns` = `*`.
- Dentro: TableRow de cabecera con 3 TextView en negrita (`Pos`, `Jugador`, `Punts`).

**Cómo funciona:**

- Todo pasa en `onCreate` (sin botón): crea la lista, la ordena y pinta las filas.
- Como hay 30 filas y no caben en pantalla, el ScrollView deja hacer scroll.

**Si te piden otra cosa:**

- Más o menos jugadores → cambia `1..30`.
- Nombres reales → `val nombres: Array<String> = arrayOf("Anna", "Marc", ...)` y `Pair(nombres[i - 1], ...)` (con `1..nombres.size`).
- Resaltar el primero → después del `for`, o dentro con `if (posicion == 1) fila.setBackgroundColor(android.graphics.Color.YELLOW)`.
- Ranking fijo (sin aleatorio) → ver ejercicio 55 y mete el TableLayout en un ScrollView.
