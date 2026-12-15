# Implementation Plan: Lectura de archivos

**Branch**: `001-lectura-archivos` | **Date**: 2026-12-15 | **Spec**: [spec.md](./spec.md)

**Input**: Especificación de funcionalidad y decisiones técnicas proporcionadas para implementar lectores de archivos de consola.

## Summary

Implementar lectura de archivos TXT, CSV y JSON mediante el patrón Strategy. `FileReaderContext` seleccionará una estrategia registrada por extensión y delegará la lectura; `Main` presentará el recorrido de muestra en el orden de la especificación, informará los errores esperados y continuará. La solución usa Java 17+, la biblioteca estándar, UTF-8 y no incorpora dependencias ni herramientas de build.

## Technical Context

**Language/Version**: Java 17 o superior, sin declaración `package`.

**Primary Dependencies**: JDK únicamente; `java.nio.file.Files`, `Path`, `IOException` y APIs estándar de texto y colecciones.

**Storage**: Archivos existentes bajo `data/`, solo lectura; no se crean ni modifican archivos de muestra.

**Testing**: Sin pruebas automatizadas. Verificación manual compilando con `javac` y ejecutando `Main` desde la raíz.

**Target Platform**: Entorno local con JDK 17+; ejecución desde la raíz del proyecto.

**Project Type**: Programa de consola (CLI).

**Performance Goals**: No se establecen objetivos de rendimiento; la demostración procesa los archivos pequeños existentes. El procesamiento de archivos grandes está fuera de alcance.

**Constraints**: Strategy es el único patrón protagonista. Estrategias independientes por archivo, seleccionadas mediante `Map<String, FileReadStrategy>`. Contenido leído como UTF-8; CSV separado por coma y presentado con ` | `. Solo `Main` captura excepciones; manejo específico, sin capturas genéricas ni trazas. Sin dependencias externas, paquetes, frameworks, APIs, interfaz gráfica ni escritura de archivos.

**Scale/Scope**: Seis clases Java: interfaz Strategy, tres estrategias concretas, Context y cliente `Main`; tres extensiones iniciales y cinco rutas de muestra procesadas en orden fijo.

## Constitution Check

**Gate previo a investigación: PASS**

| Principio | Estado | Aplicación al plan |
|-----------|--------|--------------------|
| I. Simplicidad primero | PASS | Se limitan las clases y responsabilidades a las seis definidas para la solución. |
| II. Restricciones de alcance | PASS | Aplicación exclusivamente de consola; no hay endpoints, interfaz gráfica ni base de datos. |
| III. Un solo patrón protagonista | PASS | Strategy es el único patrón; `Main` configura las estrategias solicitadas. |
| IV. Lenguaje y herramientas | PASS | Java 17+, JDK estándar, `javac`/`java`, sin paquetes ni dependencias externas. |
| V. Anti-sobrediseño | PASS | No se agregan capas, bibliotecas ni configuración ajenas al caso. |
| VI. Sin tests automatizados | PASS | La verificación se hará compilando y ejecutando el escenario por consola. |
| VII. Idioma y nombres | PASS | Documentación y comentarios en español; clases y miembros en inglés. |
| VIII. Manejo de errores | PASS | Las estrategias y el Context propagan errores; solo `Main` captura excepciones específicas. |
| IX. Roles visibles | PASS | Los nombres de las clases reflejan sus roles; cada clase llevará un comentario breve en español. |
| X. Demostración observable | PASS | `Main` procesa la secuencia completa e imprime contenidos y errores de forma visible. |

No se detectan conflictos con la Constitución ni se requieren excepciones.

## Project Structure

### Documentation (this feature)

```text
specs/001-lectura-archivos/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
└── contracts/
    └── consola.md
```

### Source Code (repository root)

```text
src/
├── Main.java
├── FileReadStrategy.java
├── TxtReadStrategy.java
├── CsvReadStrategy.java
├── JsonReadStrategy.java
└── FileReaderContext.java

data/                         # existente; solo lectura, sin cambios
```

**Structure Decision**: Proyecto Java de consola de una sola raíz de fuentes. Cada estrategia concreta está en su propio archivo; el Context se limita al registro, extracción de extensión y delegación. Los datos de muestra existentes permanecen fuera del código fuente y no se modifican.

## Diseño técnico

- **Strategy**: `FileReadStrategy` declara únicamente `String read(Path path) throws IOException`. `TxtReadStrategy`, `CsvReadStrategy` y `JsonReadStrategy` devuelven contenido listo para imprimir y no capturan excepciones.
- **Lectores**: TXT lee líneas UTF-8 y las devuelve línea por línea; CSV divide cada línea por coma y une sus columnas con ` | `, sin parser externo; JSON devuelve el texto UTF-8 tal cual, sin parsearlo.
- **Context**: `FileReaderContext` guarda estrategias en un `Map<String, FileReadStrategy>`. `register(String extension, FileReadStrategy strategy)` registra sufijos normalizados sin punto inicial. `read(Path path)` obtiene el sufijo en minúsculas (vacío cuando no hay extensión), consulta el mapa y delega. La única decisión de despacho es comprobar si existe una estrategia; si no, lanza `IllegalArgumentException` cuyo mensaje identifica la extensión. Las `IOException` se propagan.
- **Cliente**: `Main` registra `txt`, `csv` y `json`, y recorre las cinco rutas definidas en la especificación. Es el único lugar con `try/catch`: primero `NoSuchFileException`, luego `IllegalArgumentException` y `IOException`. Cada fallo identifica la ruta y el motivo; después se procesa el siguiente archivo.
- **Extensión futura**: para añadir un formato bastará una clase nueva que implemente `FileReadStrategy` y una llamada nueva a `register` en `Main`; no se modifica el Context ni los lectores existentes.

### Gate posterior al diseño: PASS

El diseño mantiene los diez principios de la Constitución. La selección de estrategia es extensible sin ramificaciones por formato; el manejo de errores queda centralizado en `Main`; no se introducen pruebas automatizadas, dependencias, clases de excepción propias ni archivos de datos nuevos.
