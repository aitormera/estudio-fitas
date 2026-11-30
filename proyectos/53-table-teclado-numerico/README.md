# Teclado numérico (rejilla de botones)

**Enunciat:** TextView a dalt i una graella de botons 1-9, 0 i C. Cada número s'afegeix al TextView; C l'esborra.

**En el Design:**

- El TextView va DIRECTO dentro del TableLayout (sin TableRow): así ocupa todo el ancho.
- Debajo, 4 TableRow con 3 botones cada una. Ids `b1`...`b9`, `b0`, `bC`.
- El botón 0 con `layout_span` = `2`.
- TableLayout con `stretchColumns` = `*`.

**Si te piden otra cosa:**

- El `for (b in botones)` evita escribir 10 `setOnClickListener` iguales.
- Botón "OK" que muestre Toast con lo escrito → `Toast.makeText(this, textView.text, ...)`.
