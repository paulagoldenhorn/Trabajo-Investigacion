---
description: "Tareas de implementación para la lectura de archivos"
---

# Tareas: Lectura de archivos

**Input**: Documentos de diseño en `specs/001-lectura-archivos/`

**Prerequisitos**: `plan.md`, `spec.md`, `research.md`, `data-model.md` y `contracts/consola.md`

**Alcance**: No se incluyen tareas de pruebas automatizadas ni de documentación externa. La compilación y ejecución manual final sí se incluye, según el plan. Cada clase debe llevar un comentario breve en español que identifique su rol.

**Formato**: Todas las tareas usan `- [ ] Tnnn [P?] [USn?] Descripción con ruta de archivo`.

## Fase 1: Setup

**Propósito**: Preparar la estructura fuente indicada por el plan.

- [X] T001 Crear el directorio fuente `src/` para las seis clases Java previstas en el plan.

---

## Fase 2: Fundamentos

**Propósito**: Crear la interfaz y el Context compartidos por las historias.

- [X] T002 Crear `src/FileReadStrategy.java` con el único método `String read(Path path) throws IOException` y un comentario breve en español que identifique su rol Strategy.
- [X] T003 Crear `src/FileReaderContext.java` con `Map<String, FileReadStrategy>`, `register(String extension, FileReadStrategy strategy)` y `read(Path path) throws IOException`; obtener la extensión en minúsculas (vacía si no existe), delegar al lector registrado y lanzar `IllegalArgumentException` con la extensión si falta un lector. La única condición permitida es comprobar que exista una estrategia para la extensión; no usar `if`/`else`/`switch` por tipo ni capturar excepciones. Añadir comentario breve en español sobre el rol Context. Requiere T002.

---

## Fase 3: User Story 1 - Mostrar contenido compatible (Priority: P1) 🎯 MVP

**Goal**: Leer y mostrar TXT, CSV y JSON con su contenido identificado en consola.

**Criterio de aceptación independiente**: En la versión de esta historia, ejecutar `Main` con las tres rutas compatibles y confirmar que identifica cada archivo, presenta TXT por líneas, CSV con columnas separadas por ` | ` y JSON sin parsear.

### Implementación

- [X] T004 [P] [US1] Crear `src/TxtReadStrategy.java` para leer líneas UTF-8 con `Files` y devolverlas en orden, sin capturar excepciones; añadir comentario breve en español que identifique su rol.
- [X] T005 [P] [US1] Crear `src/CsvReadStrategy.java` para leer líneas UTF-8, separar cada fila por coma (preservando columnas vacías finales) y unir los valores con ` | `, sin librerías ni captura de excepciones; añadir comentario breve en español que identifique su rol.
- [X] T006 [P] [US1] Crear `src/JsonReadStrategy.java` para leer el texto UTF-8 con `Files` y devolverlo sin parsear ni capturar excepciones; añadir comentario breve en español que identifique su rol.
- [X] T007 [US1] Crear `src/Main.java` como cliente Strategy: crear el Context, registrar `txt`, `csv` y `json`, procesar inicialmente solo `data/ejemplo.txt`, `data/ejemplo.csv` y `data/ejemplo.json` en ese orden e imprimir el nombre antes del contenido; añadir comentario breve en español que identifique su rol. Requiere T003-T006.

---

## Fase 4: User Story 2 - Informar errores y continuar (Priority: P1)

**Goal**: Recorrer la secuencia completa, informar extensión no soportada o archivo ausente y continuar.

**Criterio de aceptación independiente**: Ejecutar `Main` y confirmar, en este orden, TXT, error claro para `data/ejemplo.xyz`, CSV, error claro para `data/inexistente.txt` y JSON; la ausencia de archivo no debe interrumpir el recorrido.

### Implementación

- [X] T008 [US2] Actualizar `src/Main.java` para procesar, en orden, `data/ejemplo.txt`, `data/ejemplo.xyz`, `data/ejemplo.csv`, `data/inexistente.txt` y `data/ejemplo.json`; capturar específicamente `NoSuchFileException` antes que `IOException` y capturar también `IllegalArgumentException`; cada mensaje debe identificar ruta y motivo, no mostrar stack traces y continuar con la siguiente ruta. Requiere T007.

---

## Fase 5: User Story 3 - Incorporar formatos nuevos (Priority: P2)

**Goal**: Hacer visible en el código que un formato nuevo se agrega sin cambiar los lectores actuales ni el Context.

**Criterio de aceptación independiente**: Inspeccionar la extensión definida por `FileReaderContext` y confirmar que basta con una implementación nueva de `FileReadStrategy` y un registro en `Main`, sin ramas por tipo ni cambios en los lectores existentes.

### Implementación

- [X] T009 [P] [US3] Completar el comentario breve de rol en `src/FileReaderContext.java` para indicar que un formato nuevo se incorpora con una implementación de `FileReadStrategy` y una llamada a `register` en `Main`, sin modificar los lectores existentes. Requiere T003.

---

## Fase 6: Pulido y verificación manual

**Propósito**: Confirmar que la implementación integrada compila y demuestra el recorrido requerido.

- [X] T010 Compilar y ejecutar desde la raíz con `mkdir -p out && javac -encoding UTF-8 -d out src/*.java && java -cp out Main`; comprobar la salida definida para las cinco rutas y que `data/inexistente.txt` siga ausente, sin modificar archivos bajo `data/`.

---

## Dependencias y orden de ejecución

### Dependencias entre fases

- **Setup (Fase 1)**: T001 prepara `src/`.
- **Fundamentos (Fase 2)**: T002 depende de T001; T003 depende de T002 y bloquea la integración de las historias.
- **US1 (Fase 3)**: T004-T006 dependen de T002 y pueden hacerse en paralelo; T007 requiere el Context y las tres estrategias.
- **US2 (Fase 4)**: T008 depende de T007 porque amplía el recorrido y el manejo de errores de `Main`.
- **US3 (Fase 5)**: T009 depende de T003; no depende de US1 ni US2 y puede realizarse en paralelo con ellas una vez creado el Context.
- **Pulido (Fase 6)**: T010 depende de T007-T009 y verifica el resultado integrado.

### Dependencias entre historias

- **User Story 1 (P1)**: Requiere los fundamentos; produce la primera versión ejecutable para los tres formatos compatibles.
- **User Story 2 (P1)**: Se implementa después de US1 porque modifica `Main`; completa los dos casos de error y el orden total.
- **User Story 3 (P2)**: Requiere el Context genérico de los fundamentos, pero es independiente de US1 y US2.

## Oportunidades de paralelismo

- T004, T005 y T006 trabajan en archivos distintos y pueden desarrollarse en paralelo una vez creada `FileReadStrategy`.
- T009 puede ejecutarse en paralelo con las estrategias de US1 o con el cambio de `Main` de US2, una vez que T003 esté terminado.
- T007, T008 y T010 son secuenciales por sus dependencias sobre `Main` y la solución integrada.

### Ejemplo paralelo: User Story 1

```text
T004 — implementar TxtReadStrategy en src/TxtReadStrategy.java
T005 — implementar CsvReadStrategy en src/CsvReadStrategy.java
T006 — implementar JsonReadStrategy en src/JsonReadStrategy.java
```

### Ejemplo paralelo: User Story 2

No hay tareas paralelizables dentro de esta historia: T008 modifica el mismo `src/Main.java` creado por T007.

### Ejemplo paralelo: User Story 3

La historia contiene una sola tarea, T009; puede paralelizarse con US1 o US2 después de T003.

## Estrategia de implementación

### MVP

Completar T001-T007 para entregar lectura de los tres formatos compatibles. El criterio de aceptación de US1 se puede comprobar antes de ampliar el recorrido.

### Entrega incremental

1. Completar fundamentos y US1 para mostrar TXT, CSV y JSON.
2. Completar US2 para ejecutar el recorrido completo y continuar después de errores.
3. Completar US3 para dejar explícita en el código la vía de extensión.
4. Ejecutar la compilación y demostración manual de T010.

## Notas

- `[P]` indica tareas en archivos distintos sin dependencia pendiente.
- `[USn]` vincula cada tarea con la historia correspondiente de `spec.md`.
- No se agregan archivos de muestra, pruebas automatizadas, dependencias, README ni guías.
