# Plan de implementación: Armado de peticiones HTTP

**Rama**: `builder` (rama de trabajo actual; no se creó una rama de funcionalidad)

**Fecha**: 2026-12-18

**Especificación**: [spec.md](./spec.md)

**Entrada**: Especificación de funcionalidad en `specs/001-armado-peticiones-http/spec.md`

## Resumen

El programa construirá una petición GET y otra POST, y mostrará para cada una la petición legible por consola y su documentación JSON. El patrón Builder obligatorio empleará una interfaz común para los pasos de construcción, dos builders concretos para producir productos diferentes y un Director que solo conoce la interfaz Builder. El cliente usará instancias nuevas de ambos builders para cada método y procesará GET antes que POST. El JSON se generará manualmente, sin dependencias externas, y el programa no enviará solicitudes.

## Contexto técnico

**Lenguaje/versión**: Java 17 o superior, sin declaración `package`.

**Dependencias principales**: Ninguna; solo biblioteca estándar de Java.

**Almacenamiento**: No aplica; todos los datos del ejemplo son constantes.

**Verificación**: Compilación con `javac` y ejecución de `Main` con `java`; sin pruebas automatizadas.

**Plataforma objetivo**: Entorno con JDK 17 o superior y comandos `javac` y `java`, ejecutados desde la raíz del proyecto.

**Tipo de proyecto**: Aplicación de consola de un solo proyecto.

**Objetivos de rendimiento**: No se establece un objetivo de rendimiento; la demostración arma y muestra dos peticiones con datos fijos.

**Restricciones**: Usar el patrón Builder con Director; no usar paquetes, dependencias externas, herramientas de build, acceso a archivos, entrada de usuario ni conexiones de red. La documentación JSON se construye manualmente mediante concatenación de texto. No agregar `try/catch`, porque el caso fijo no tiene operaciones que puedan fallar según el alcance acordado.

**Escala/alcance**: Dos tipos de petición iniciales (GET y POST), dos productos y dos builders concretos; diseño extensible mediante nuevos métodos del Director, valores del enum, productos y builders concretos.

## Verificación de la constitución

**Antes del diseño — APROBADO**

- **Simplicidad primero / anti-sobrediseño**: se limita la solución a los ocho archivos Java indicados, sin utilidades o dependencias ajenas al alcance.
- **Restricciones de alcance**: solo se construyen y muestran valores; no hay servidor, endpoint implementado, interfaz gráfica ni persistencia.
- **Un solo patrón protagonista**: Builder es el patrón protagonista; Director es parte del mismo patrón y `HttpMethod` es un enum de apoyo.
- **Lenguaje y herramientas**: Java 17+, sin paquetes, dependencias, framework ni herramienta de build.
- **Sin tests automatizados**: la verificación será compilar y ejecutar el programa, revisando su salida.
- **Idioma y nombres**: documentos y comentarios de roles en español; clases, métodos y variables en inglés.
- **Manejo de errores**: datos fijos y sin operaciones con errores esperados; no se agrega manejo artificial de excepciones.
- **Demostración observable**: `Main` muestra las dos peticiones y sus documentaciones JSON en consola.

No se detectan violaciones de la constitución que requieran justificación.

## Estructura del proyecto

### Documentación de esta funcionalidad

```text
specs/001-armado-peticiones-http/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
├── contracts/
│   └── consola.md
└── tasks.md
```

`tasks.md` se generará en la fase de tareas, no como parte de este plan.

### Código fuente

```text
src/
├── Main.java
├── Builder.java
├── HttpMethod.java
├── HttpRequest.java
├── ApiDocEntry.java
├── HttpRequestBuilder.java
├── ApiDocBuilder.java
└── Director.java
```

**Decisión de estructura**: se usa exactamente el directorio `src/` y los ocho archivos especificados. Todas las clases están en el paquete predeterminado para compilar y ejecutar desde la raíz sin configurar un build.

## Diseño técnico

### Pasos de construcción y Director

`Builder` declara únicamente `void setUrl(String url)`, `void setMethod(HttpMethod method)`, `void addHeader(String name, String value)` y `void setBody(String body)`. No expone la obtención de un producto. `Director` declara `void constructGETRequest(Builder builder)` y `void constructPOSTRequest(Builder builder)` y ejecuta los pasos en el orden URL, método, encabezado y, solo para POST, cuerpo. El Director no identifica el tipo concreto recibido mediante condicionales o `instanceof`.

### Productos y builders concretos

- `HttpRequestBuilder` acumula URL, método, encabezados con nombre y valor en un `HashMap` y cuerpo opcional; `HttpRequest getResult()` crea un `HttpRequest`.
- `ApiDocBuilder` acumula endpoint, método, solo los nombres de encabezado en una lista y ejemplo de cuerpo; `ApiDocEntry getResult()` crea un `ApiDocEntry`.
- `HttpRequest` y `ApiDocEntry` conservan sus datos en atributos `final`, reciben los cuatro valores mediante constructor y no ofrecen operaciones de mutación. Sus colecciones se copian al crear el producto para que el resultado no comparta el estado mutable del builder.
- `HttpRequest.toString()` presenta método y URL en la primera línea, `Headers: ` en la segunda y `Body: ` en la tercera; para `null` presenta `sin cuerpo`.
- `ApiDocEntry.toString()` genera manualmente el objeto JSON con los campos `endpoint`, `method`, `requiredHeaders` y `bodyExample`. Los valores de texto se escriben como cadenas JSON; los encabezados forman un arreglo de cadenas; el cuerpo ausente se escribe como `null` JSON, sin comillas.
- El armado manual escapa comillas dobles, barras inversas y caracteres de control en valores de cadena para preservar JSON válido. No valida ni transforma el significado de URL o cuerpo.
- `HttpMethod` contiene `GET` y `POST`.

### Cliente y flujo

`Main` crea un `Director`. Para GET crea un `HttpRequestBuilder` y un `ApiDocBuilder` nuevos, invoca el método GET del Director en cada uno, obtiene los dos productos y los muestra con `System.out.println` en el orden título, petición y documentación. Luego repite el flujo para POST con builders nuevos. Los datos de construcción son los definidos en la especificación. No se reutiliza ningún builder ni se contacta con la URL de ejemplo.

Para sumar un tipo de petición se agrega el valor de método, un método de construcción en `Director` y su uso en `Main`, sin cambiar los pasos o definiciones de GET y POST. Para sumar una representación se agrega el producto y su builder concreto; el Director permanece sin cambios.

## Fase 0: investigación

Las decisiones y la verificación normativa de escape JSON se documentan en [research.md](./research.md). No quedan decisiones técnicas pendientes ni marcadores de aclaración.

## Fase 1: diseño y contratos

- El modelo de productos, constructores y relaciones se define en [data-model.md](./data-model.md).
- La salida observable de consola y los dos documentos JSON se define en [contracts/consola.md](./contracts/consola.md).
- La compilación y ejecución manual de aceptación se describe en [quickstart.md](./quickstart.md).

**Verificación de la constitución después del diseño — APROBADO**: el diseño se mantiene en Java estándar, usa solo Builder con Director, limita los comentarios a los requeridos para identificar roles, no agrega pruebas automatizadas ni infraestructura, y conserva la demostración observable y sin red.

## Seguimiento de complejidad

No hay violaciones de la constitución ni complejidad adicional que justificar.
