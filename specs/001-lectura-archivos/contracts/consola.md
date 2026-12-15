# Contrato de consola

## Ejecución

- El punto de entrada es `Main`, ejecutado desde la raíz del proyecto.
- No se requieren argumentos ni interacción de entrada.
- Se procesa una ruta por vez en este orden:
  1. `data/ejemplo.txt`
  2. `data/ejemplo.xyz`
  3. `data/ejemplo.csv`
  4. `data/inexistente.txt`
  5. `data/ejemplo.json`

## Salida

- Antes de cada contenido o error se identifica la ruta procesada.
- TXT se muestra línea por línea.
- CSV se muestra fila por fila, separando las columnas con ` | `.
- JSON se muestra como el texto del archivo, sin parseo.
- Un archivo no soportado genera un mensaje que identifica la ruta y su extensión no soportada.
- Un archivo ausente genera un mensaje que identifica la ruta y que no existe.
- Otro fallo de lectura identifica la ruta y comunica el motivo disponible.
- Después de cualquiera de estos errores se procesa la ruta siguiente; no se muestran stack traces.

## Resultado esperado para la secuencia de muestra

La ejecución muestra el contenido de TXT, informa el error de extensión para `.xyz`, muestra CSV, informa que `data/inexistente.txt` no existe y finalmente muestra JSON. El texto exacto de los mensajes puede variar, pero debe preservar la ruta y el motivo.
