# Feature Specification: Lectura de archivos

**Feature Branch**: `No especificada`

**Created**: 2026-12-15

**Status**: Draft

**Input**: User description: módulo de consola para leer archivos TXT, CSV y JSON del proyecto, informar errores de lectura y permitir incorporar formatos nuevos.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Mostrar contenido de archivos compatibles (Priority: P1)

Como persona que ejecuta el programa de ejemplo, quiero ver el contenido de los archivos TXT, CSV y JSON de muestra identificado por su nombre, para consultar los datos directamente en la consola.

**Why this priority**: Leer los formatos iniciales es el propósito principal del módulo y entrega el valor central de la demostración.

**Independent Test**: Ejecutar el ejemplo con los tres archivos compatibles y comprobar que cada nombre aparece junto a su contenido presentado en el formato esperado.

**Acceptance Scenarios**:

1. **Given** `data/ejemplo.txt` contiene varias líneas, **When** el programa procesa ese archivo, **Then** muestra su nombre y cada línea de contenido en la consola.
2. **Given** `data/ejemplo.csv` contiene una cabecera y filas con columnas, **When** el programa procesa ese archivo, **Then** muestra su nombre y las filas con los valores de cada columna claramente separados y en su orden original.
3. **Given** `data/ejemplo.json` contiene un documento JSON, **When** el programa procesa ese archivo, **Then** muestra su nombre y el contenido del documento en la consola.
4. **Given** están disponibles los tres archivos compatibles, **When** el programa de ejemplo se ejecuta, **Then** procesa TXT, CSV y JSON en el orden establecido para el recorrido completo.

### User Story 2 - Informar errores y continuar (Priority: P1)

Como persona que ejecuta el programa de ejemplo, quiero saber por qué un archivo no se pudo leer y que el programa continúe, para obtener también los resultados de los archivos siguientes.

**Why this priority**: Los fallos previstos forman parte del recorrido de demostración; deben ser entendibles y no impedir que se muestren los archivos válidos.

**Independent Test**: Ejecutar el recorrido con el archivo `.xyz` no soportado y con `data/inexistente.txt` ausente; comprobar que cada caso identifica archivo y motivo, y que el JSON posterior todavía se muestra.

**Acceptance Scenarios**:

1. **Given** `data/ejemplo.xyz` existe pero su extensión no está soportada, **When** el programa intenta procesarlo, **Then** muestra el nombre del archivo y que su extensión no está soportada, y continúa con `data/ejemplo.csv`.
2. **Given** `data/inexistente.txt` no existe, **When** el programa intenta procesarlo, **Then** muestra el nombre del archivo y que no existe, y continúa con `data/ejemplo.json`.
3. **Given** el recorrido incluye archivos válidos y casos de error, **When** se ejecuta completo, **Then** un error de archivo no interrumpe el procesamiento de los archivos posteriores.

### User Story 3 - Incorporar formatos de archivo nuevos (Priority: P2)

Como persona desarrolladora que mantiene el módulo, quiero agregar soporte para otro formato sin modificar el comportamiento ni la lógica de lectura de los formatos ya soportados, para extender el módulo de forma acotada.

**Why this priority**: La ampliación futura está prevista, pero depende de que el valor principal de lectura de formatos iniciales ya exista.

**Independent Test**: Incorporar soporte para un formato nuevo mediante código específico para ese formato y comprobar que TXT, CSV y JSON siguen produciendo los resultados definidos.

**Acceptance Scenarios**:

1. **Given** se incorpora un tipo de archivo nuevo, **When** se agrega su soporte, **Then** no es necesario modificar el código de lectura de TXT, CSV ni JSON.
2. **Given** se agrega un formato nuevo, **When** se procesan archivos de los formatos iniciales, **Then** estos conservan su salida y manejo de errores definidos.

### Edge Cases

- Si el archivo existe pero su extensión no está soportada, se informa que el formato no está soportado; no se intenta mostrar contenido como si fuera un formato conocido.
- Si el archivo esperado no existe, se informa la ausencia y se continúa con el siguiente elemento del recorrido.
- Si un error ocurre en un elemento intermedio, el programa sigue recorriendo la lista en el orden especificado hasta procesar el archivo JSON final.
- El archivo `data/inexistente.txt` es un caso de demostración intencional y debe permanecer ausente.
- Las rutas fuera del proyecto y la validación del contenido no forman parte del comportamiento requerido.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: El módulo MUST permitir leer archivos del proyecto con extensiones TXT, CSV y JSON.
- **FR-002**: Para un archivo TXT, el programa MUST mostrar el nombre del archivo y su contenido línea por línea en la consola.
- **FR-003**: Para un archivo CSV, el programa MUST mostrar el nombre del archivo y presentar sus filas con los valores de las columnas claramente separados y en orden.
- **FR-004**: Para un archivo JSON, el programa MUST mostrar el nombre del archivo y su contenido en la consola.
- **FR-005**: El programa de ejemplo MUST procesar, en este orden, `data/ejemplo.txt`, `data/ejemplo.xyz`, `data/ejemplo.csv`, `data/inexistente.txt` y `data/ejemplo.json`.
- **FR-006**: Si la extensión de un archivo no está soportada, el programa MUST mostrar un mensaje que identifique el archivo y explique que la extensión no está soportada.
- **FR-007**: Si un archivo no existe, el programa MUST mostrar un mensaje que identifique el archivo y explique que no existe.
- **FR-008**: Después de informar un error de archivo, el programa MUST continuar con el siguiente archivo del recorrido.
- **FR-009**: El soporte de un nuevo tipo de archivo MUST poder agregarse sin modificar la lógica de lectura ni alterar el comportamiento de los tipos ya soportados.
- **FR-010**: El programa MUST tratar los archivos de muestra como datos de demostración, sin crear `data/inexistente.txt`.

### Key Entities

- **Archivo de entrada**: Archivo del proyecto que se intenta leer; se identifica por su nombre o ruta, extensión, existencia y contenido.
- **Tipo de archivo soportado**: Formato reconocido para presentar el contenido; inicialmente TXT, CSV o JSON.
- **Recorrido de demostración**: Secuencia fija de archivos que el programa principal procesa y presenta en consola.

## Fuera de alcance

- Endpoints, APIs e interfaces gráficas.
- Escritura o modificación de archivos.
- Validación del contenido de los archivos.
- Procesamiento de archivos grandes.
- Lectura de archivos ubicados fuera del proyecto.
- Pruebas automatizadas.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: En una ejecución completa, el contenido de los 3 archivos compatibles (TXT, CSV y JSON) aparece en la consola, correctamente identificado por nombre.
- **SC-002**: Los 2 casos de error de la demostración (extensión no soportada y archivo inexistente) muestran el nombre del archivo y el motivo; después de cada caso se procesa el siguiente archivo de la secuencia.
- **SC-003**: El recorrido de demostración presenta sus 5 archivos en el orden especificado y termina mostrando el contenido JSON después de los dos casos de error.
- **SC-004**: Al añadir soporte para 1 formato nuevo, el código y los resultados definidos para los 3 formatos iniciales permanecen sin cambios.

## Assumptions

- Los archivos de muestra se localizan mediante rutas relativas al proyecto y el programa solo necesita leer archivos dentro de este.
- Las extensiones reconocidas se comparan sin distinguir mayúsculas de minúsculas; el soporte inicial corresponde únicamente a TXT, CSV y JSON.
- Los datos CSV usan coma para separar columnas, como el archivo de muestra existente.
- El contenido se muestra sin validarlo ni modificar los archivos; para JSON se muestra el contenido existente y para TXT se preservan los saltos de línea.
- Los archivos de ejemplo son datos de demostración y no forman parte del módulo; `data/inexistente.txt` no debe crearse.
- No se requieren pruebas automatizadas; la verificación de esta funcionalidad se realiza observando la ejecución del programa por consola.
- XML, Markdown y otros formatos quedan como posibles ampliaciones futuras, no como soporte inicial.
