# Patrón *Strategy*
![Static Badge](https://img.shields.io/badge/Categor%C3%ADa-Comportamiento-orange) 

## 1. Descripción del caso de uso

**Problema:** Se desea crear un módulo capaz de leer diferentes tipos de archivos y mostrar su contenido por consola. Inicialmente, se necesitan leer archivos TXT, CSV y JSON, pero se planea incluir más tipos en el futuro.

**Solución:** Con el patrón `Strategy`, se puede definir una interfaz común para leer un archivo, encapsular cada forma distinta de hacerlo según el archivo de entrada en clases concretas, y acceder a estas a través de un contexto que resuelve y delega la tarea de lectura en la estrategia correspondiente según la extensión.

**Supuestos:** En el proyecto debe existir una carpeta `/data` con cuatro archivos de ejemplo: `ejemplo.txt`, `ejemplo.csv`, `ejemplo.json` y `ejemplo.xyz` (este último con una extensión no soportada a propósito). Asimismo, no debe existir el archivo `inexistente.txt`, con el fin de validar el manejo de errores de lectura.

## 2. Registro de ejecución

| Fase SDD | Modelo de lenguaje | Tiempo de ejecución | Créditos consumidos
| :--- | :--- | :--- | :--- |
| **Specify** | Copilot Fusion (gpt-6-luna) | 01m 23s | 1,6 
| **Plan** | Copilot Fusion (gpt-6-luna) | 01m 39s | 1,6
| **Tasks** | Copilot Fusion (gpt-6-luna) | 01m 36s | 1,6
| **Implement** | Copilot Fusion (mai-code-2-flash) | 01m 18s | 2,5
| **Total** | - | **05m 56s** | **7,3**

### Prompt `Specify`

```text
/speckit-specify Quiero un módulo que permita leer archivos de diferentes tipos que existen dentro del proyecto y mostrar su contenido por consola.

Tipos de archivo soportados inicialmente: TXT, CSV y JSON. Se espera que en el futuro se agreguen más tipos (por ejemplo XML o Markdown), por lo que agregar un tipo nuevo no debe obligar a modificar la lógica de lectura de los tipos existentes.

Usuarios:
- Persona que ejecuta el programa de ejemplo: quiere ver por consola el contenido de los archivos.
- Persona desarrolladora que mantiene el módulo: quiere poder sumar nuevos tipos de archivo.

Historias de usuario:
1. Como persona que ejecuta el ejemplo, quiero leer un archivo TXT y ver su contenido línea por línea en la consola.
2. Como persona que ejecuta el ejemplo, quiero leer un archivo CSV y ver sus filas con las columnas claramente separadas en la consola.
3. Como persona que ejecuta el ejemplo, quiero leer un archivo JSON y ver su contenido en la consola.
4. Como persona desarrolladora que mantiene el módulo, quiero poder sumar el soporte de un nuevo tipo de archivo sin tocar el código de los tipos ya soportados.
5. Como persona que ejecuta el ejemplo, quiero recibir un mensaje claro si intento leer un archivo con una extensión no soportada o que no existe.

Contexto: el proyecto ya cuenta con una carpeta "data" con cuatro archivos de ejemplo (ejemplo.txt, ejemplo.csv, ejemplo.json y ejemplo.xyz, este último con una extensión no soportada a propósito), que sirven solo para demostrar el módulo y no forman parte de él. El archivo data/inexistente.txt no existe a propósito y no debe crearse.

El programa principal recorre en este orden los archivos data/ejemplo.txt, data/ejemplo.xyz, data/ejemplo.csv, data/inexistente.txt y data/ejemplo.json. Para cada uno muestra por consola el nombre del archivo y su contenido. Si un archivo tiene una extensión no soportada o no existe, muestra un mensaje claro que indica el archivo y el motivo, y continúa con el siguiente sin interrumpirse.

Fuera de alcance: endpoints, APIs, interfaz gráfica, escritura o modificación de archivos, validación del contenido, archivos grandes, lectura de archivos fuera del proyecto, tests automatizados.

Criterios de éxito:
- Al ejecutar el programa se ven en consola los contenidos de los tres archivos, correctamente identificados.
- Un archivo con extensión no soportada o que no existe produce un mensaje claro que indica el archivo y el motivo, y el programa no se rompe.
- Sumar un tipo nuevo requiere solo agregar código nuevo para ese tipo, sin cambiar los lectores existentes.

No dejes marcas [NEEDS CLARIFICATION]: si algo no está definido, asume la opción más simple y documenta la suposición.
```

### Prompt `Plan`

```text
/speckit-plan Stack técnico: Java 17+, sin paquetes (sin declaración package), sin dependencias externas ni herramientas de build. Se compila con javac y se ejecuta con java desde la raíz del proyecto. Lectura de archivos con java.nio.file (Files), usando UTF-8.

Patrón de diseño obligatorio: Strategy. Roles:
- Strategy (interfaz): FileReadStrategy, con un único método "String read(Path path) throws IOException" que devuelve el contenido ya formateado para mostrar.
- Estrategias concretas, cada una en su propio archivo: TxtReadStrategy (devuelve las líneas del texto), CsvReadStrategy (separa las columnas por coma, sin librerías, y muestra cada fila con " | " entre columnas), JsonReadStrategy (lee el contenido como texto y lo devuelve tal cual, sin parsear). Ninguna captura excepciones.
- Context: FileReaderContext, con un Map<String, FileReadStrategy>, un método "register(String extension, FileReadStrategy strategy)" y un método "String read(Path path) throws IOException" que obtiene la extensión en minúsculas (vacía si el archivo no tiene), selecciona la estrategia en el mapa y delega la lectura. No contiene if/else ni switch por tipo de archivo: la única condición permitida es comprobar que existe una estrategia para la extensión y, si no existe, lanzar IllegalArgumentException con un mensaje que incluya la extensión. No captura excepciones: la IOException de una estrategia (por ejemplo, archivo inexistente) se propaga.
- Cliente: Main, que crea el Context, registra las tres estrategias con register y recorre los archivos indicados en la spec. Es el único lugar con try/catch: captura de forma específica IllegalArgumentException y IOException (NoSuchFileException antes que IOException), muestra un mensaje que indica el archivo y el motivo, y continúa con el siguiente.

Estructura de archivos:
- data/ ya existe con los archivos de ejemplo de la spec: no se modifica ni se agregan archivos nuevos en ella.
- src/Main.java, src/FileReadStrategy.java, src/TxtReadStrategy.java, src/CsvReadStrategy.java, src/JsonReadStrategy.java, src/FileReaderContext.java

Para agregar un tipo nuevo solo debe hacer falta una clase nueva que implemente FileReadStrategy y una línea de registro en Main.

Al finalizar la implementación, compilar y ejecutar Main para comprobar que funciona.
```

### Prompt `Tasks`

```text
/speckit-tasks Generá la lista de tareas para implementar el plan completo. No incluyas tareas de tests ni de documentación externa (README, guías); los comentarios en el código sí se incluyen, según la constitution.
```

### Prompt `Implement`
```text
/speckit-implement Implementá todas las tareas de tasks.md.
```


## 3. Puntos de verificación 
Se verificó que el código generado cumpla con los siguientes criterios:
* [X]	**Polimorfismo:** el contexto no contiene condicionales por tipo para elegir el algoritmo; resuelve y delega en la estrategia correspondiente a partir de un criterio de selección (en este caso, la extensión del archivo).
* [X]	**Contrato y encapsulación:** existe una interfaz común con la operación principal (en este caso, la lectura del archivo) y cada estrategia concreta se encapsula en su propia clase.
* [X]	**Acoplamiento a la abstracción:** el contexto solo referencia la interfaz de estrategia (nunca clases concretas), y la creación y registro de estrategias se realizan en el cliente.
* [X]	**Extensibilidad:** agregar un nuevo comportamiento requiere crear una nueva clase de estrategia y registrarla en el cliente, sin alterar la lógica central del contexto.
* [X]	**Comportamiento esperado:** la ejecución del cliente produce el resultado esperado para los casos válidos y maneja de forma controlada y legible los casos inválidos o ausentes (en este caso, salida coherente para el contenido de los archivos `ejemplo.txt`, `ejemplo.csv`, `ejemplo.json` y mensajes claros ante una extensión no soportada como `ejemplo.xyz` o ante archivo inexistente como `inexistente.txt`).


## 4. Salida por consola
Resultado de ejecutar `java -cp out Main`:
```bash
Archivo: data/ejemplo.txt
Hola, este es un archivo de texto.
Tiene tres líneas.
Fin del archivo.

Archivo: data/ejemplo.xyz
Motivo: Extensión no soportada: xyz.

Archivo: data/ejemplo.csv
nombre | edad | ciudad
Gonzalo | 28 | Buenos Aires
Valeria | 35 | Córdoba
Marcos | 42 | Rosario

Archivo: data/inexistente.txt
Motivo: el archivo no existe.

Archivo: data/ejemplo.json
{
  "nombre": "Gonzalo",
  "edad": 28,
  "ciudad": "Buenos Aires"
}
```

## 4. Diagrama UML

![Diagrama UML Strategy](./docs/uml-strategy.png)
