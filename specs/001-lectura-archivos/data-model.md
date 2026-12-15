# Modelo de datos: Lectura de archivos

Los datos son transitorios: el programa lee los archivos existentes y muestra el resultado; no persiste ni modifica entidades.

## Entidades

### Archivo de entrada

- **Representación**: una ruta `Path` que referencia un archivo del proyecto.
- **Atributos relevantes**: ruta/nombre, sufijo de extensión y contenido legible como texto UTF-8.
- **Relación**: su extensión normalizada determina qué tipo de lector registrado puede procesarlo.
- **Reglas**:
  - El programa de ejemplo procesa las cinco rutas en el orden fijado en la especificación.
  - Si no existe un lector para el sufijo, la lectura se rechaza como extensión no soportada.
  - Si el archivo no existe, la operación de lectura propaga `NoSuchFileException`.
  - El contenido no se valida ni se modifica; las rutas externas al proyecto no se incluyen en el recorrido.

### Tipo de archivo soportado

- **Representación**: un sufijo normalizado asociado a una implementación de lectura.
- **Atributos relevantes**: sufijo en minúsculas y estrategia de lectura correspondiente.
- **Relación**: el registro del Context vincula el sufijo con una estrategia; el archivo se delega a esa estrategia.
- **Valores iniciales**: `txt`, `csv` y `json`.
- **Reglas de presentación**:
  - TXT conserva la división por líneas.
  - CSV divide cada línea por coma y separa los valores mostrados con ` | `.
  - JSON se muestra como texto sin parseo.

### Recorrido de demostración

- **Representación**: secuencia ordenada de rutas usada por `Main`.
- **Atributos relevantes**: rutas y posición en la secuencia.
- **Relación**: cada ruta se presenta y se entrega al Context; si una falla, se informa el motivo y el recorrido avanza.
- **Secuencia**: `data/ejemplo.txt`, `data/ejemplo.xyz`, `data/ejemplo.csv`, `data/inexistente.txt`, `data/ejemplo.json`.
- **Regla**: `data/inexistente.txt` permanece ausente y todos los datos de muestra son de solo lectura.

## Estados observables

- **Compatible y legible**: se muestra el contenido formateado por la estrategia.
- **Extensión no registrada**: se informa el archivo y la extensión no soportada; no se intenta leer su contenido.
- **Archivo inexistente**: se informa el archivo y la ausencia; se continúa con la siguiente ruta.
- **Otro error de lectura**: se informa el archivo y el motivo de la `IOException`; se continúa con la siguiente ruta.
