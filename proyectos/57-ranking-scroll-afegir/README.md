# Ranking con scroll (añadir jugadores)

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

**Si te piden otra cosa:**

- Orden de menos a más → `sortBy { it.second }`.
- Ordenar por nombre → `sortBy { it.first }`.
- Solo el top 10 → dentro del `for`, `if (posicion > 10) break` al principio.
- Sin ordenar (en orden de llegada) → borra la línea del `sortByDescending`.
- Toast al añadir → `Toast.makeText(this, nom + " afegit", Toast.LENGTH_SHORT).show()` (import `android.widget.Toast`).
- Sin comprobación: si `punts` está vacío la app se cierra.
