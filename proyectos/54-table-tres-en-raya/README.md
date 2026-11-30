# Tres en raya (3x3 botones)

**Enunciat:** Graella de 3x3 botons buits. Cada clic posa X o O alternant (si la casella està buida). Botó "Reiniciar" que les buida.

**En el Design:**

- 3 TableRow con 3 **Button** cada una (ids `b1`...`b9`, text vacío).
- Última TableRow: **Button** `Reiniciar` con `layout_span` = `3`.
- TableLayout con `stretchColumns` = `*`.

**Si te piden otra cosa:**

- Toast con el turno → dentro del `if`: `Toast.makeText(this, "Torn de " + turno, ...)`.
