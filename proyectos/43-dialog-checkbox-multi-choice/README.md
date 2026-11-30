# Dialog con varias opciones marcables (checkbox)

**Enunciat:** Botó "Ingredients". Diàleg amb Formatge, Pernil, Bolets (múltiples). En "D'acord", Toast amb els ingredients triats.

**Si te piden otra cosa:**

- `booleanArrayOf` tiene que tener tantos valores como opciones.
- Alguno marcado de inicio → pon `true` en su posición.
- `opciones.indices` = 0, 1, 2 (las posiciones del array).
