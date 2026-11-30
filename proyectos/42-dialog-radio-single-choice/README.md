# Dialog con una sola opción marcada (radio)

**Enunciat:** Botó "Mida". Diàleg amb opcions Petit, Mitjà, Gran (només una). En prémer "D'acord", Toast amb la mida triada.

**Si te piden otra cosa:**

- El segundo parámetro (`elegida`) es la opción marcada al abrir. `-1` = ninguna marcada (entonces controla que no sea -1 antes de usarla).
- Cerrar nada más tocar una opción → dentro del `{ dialog, posicion -> ... dialog.dismiss() }` y quita el botón.
