# Investigación: Lectura de archivos

## Decisiones

### Lectura de archivos con APIs estándar

- **Decisión**: Usar `java.nio.file.Files` con codificación UTF-8. Leer TXT y CSV como líneas; leer JSON como texto completo.
- **Justificación**: Java 17 incluye las operaciones requeridas, evita dependencias externas y satisface el requisito de conservar JSON sin parsearlo.
- **Alternativas consideradas**: Agregar bibliotecas de lectura o parseo; descartadas por la restricción de no incorporar dependencias y porque la validación y el parseo JSON están fuera de alcance.

### Selección mediante Strategy y registro por extensión

- **Decisión**: Registrar las estrategias concretas por sufijo normalizado en `FileReaderContext`; delegar la lectura a la estrategia seleccionada. No incluir decisiones `if`/`switch` por formato.
- **Justificación**: Cumple el patrón obligatorio y permite añadir un formato con una clase nueva y un registro nuevo, dejando intactos los lectores existentes.
- **Alternativas consideradas**: Condicionales por extensión dentro del Context o lógica común en `Main`; descartadas porque obligarían a modificar la selección central cada vez que se agrega un formato.

### Presentación CSV

- **Decisión**: Separar cada fila por coma y unir sus columnas con ` | `; no usar bibliotecas externas ni añadir un parser de reglas de escape.
- **Justificación**: La representación coincide con el requisito de salida y con el CSV de muestra, y mantiene pequeña la implementación.
- **Alternativas consideradas**: Parser CSV con soporte completo de comillas y escapes; descartado por no estar solicitado y por la prohibición de dependencias externas.
- **Suposición**: Los datos de demostración usan comas como separadores y no requieren interpretar comas escapadas o entrecomilladas dentro de un valor.

### Gestión de errores

- **Decisión**: Las estrategias y el Context propagan `IOException`; el Context lanza `IllegalArgumentException` si no existe un lector registrado. `Main` captura `NoSuchFileException` antes que `IOException`, además de `IllegalArgumentException`, e informa y continúa.
- **Justificación**: Conserva una única frontera de manejo de errores y distingue los dos casos de error esperados sin stack traces ni capturas genéricas.
- **Alternativas consideradas**: Capturar excepciones en cada estrategia o convertirlas en resultados vacíos; descartadas por ocultar fallos y contrariar la Constitución.

### Ámbito de ejecución

- **Decisión**: Mantener seis archivos fuente bajo `src/`, sin `package`, y compilar/ejecutar desde la raíz con `javac` y `java`.
- **Justificación**: Es la estructura y el flujo de ejecución especificados; no requiere framework ni herramienta de build.
- **Alternativas consideradas**: Añadir paquetes, Maven o Gradle; descartadas por las restricciones explícitas.

## Incertidumbres

No quedan decisiones bloqueantes ni dudas pendientes. La compatibilidad con CSV entrecomillado no es requisito; el comportamiento se limita a separar las columnas simples de la muestra por coma.
