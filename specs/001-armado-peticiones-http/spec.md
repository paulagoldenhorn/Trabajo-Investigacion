# Especificación de funcionalidad: Armado de peticiones HTTP

**Rama de funcionalidad**: No configurada

**Creada**: 2026-12-18

**Estado**: Borrador

**Entrada**: Solicitud para armar peticiones HTTP GET y POST, mostrarlas por consola y generar su documentación JSON sin enviarlas a servidores.

## Escenarios de usuario y pruebas

### Historia de usuario 1 - Consultar una petición GET (Prioridad: P1)

Como persona que ejecuta el ejemplo, quiero ver una petición GET armada para consultar sus datos sin enviar una solicitud.

**Por qué esta prioridad**: Es el caso más simple y permite comprobar que el módulo representa una petición sin cuerpo.

**Prueba independiente**: Ejecutar el ejemplo y comprobar que la sección GET muestra el método, la URL, el encabezado y la ausencia de cuerpo.

**Escenarios de aceptación**:

1. **Dado** el ejemplo listo para ejecutarse, **cuando** se arma la petición GET, **entonces** se muestra `GET https://api.example.com/users` con `Accept: application/json` y sin cuerpo.
2. **Dada** la petición GET armada, **cuando** se muestra su documentación, **entonces** el ejemplo de cuerpo figura como `null`.

### Historia de usuario 2 - Consultar una petición POST (Prioridad: P1)

Como persona que ejecuta el ejemplo, quiero ver una petición POST armada para consultar sus datos, incluido su cuerpo.

**Por qué esta prioridad**: Completa el ejemplo con una petición que sí tiene cuerpo y comprueba la representación de contenido JSON.

**Prueba independiente**: Ejecutar el ejemplo y comprobar que la sección POST muestra el método, la URL, el encabezado y el cuerpo especificados.

**Escenarios de aceptación**:

1. **Dado** el ejemplo listo para ejecutarse, **cuando** se arma la petición POST, **entonces** se muestra `POST https://api.example.com/users` con `Content-Type: application/json`.
2. **Dada** la petición POST armada, **cuando** se muestra, **entonces** su cuerpo contiene `name` igual a `Camila`, `age` igual a `24` y `city` igual a `Mar del Plata`.

### Historia de usuario 3 - Consultar la documentación JSON (Prioridad: P1)

Como persona que ejecuta el ejemplo, quiero consultar documentación JSON de cada tipo de petición para conocer su endpoint, método, encabezados requeridos y ejemplo de cuerpo.

**Por qué esta prioridad**: La documentación es uno de los resultados principales del ejemplo y debe poder interpretarse como JSON válido.

**Prueba independiente**: Revisar las dos secciones de documentación emitidas por el programa y comprobar su estructura y valores.

**Escenarios de aceptación**:

1. **Dado** el resultado del ejemplo, **cuando** se revisa la documentación GET, **entonces** contiene el endpoint, el método `GET`, el nombre `Accept` y `body_example` con valor `null`.
2. **Dado** el resultado del ejemplo, **cuando** se revisa la documentación POST, **entonces** contiene el endpoint, el método `POST`, el nombre `Content-Type` y el cuerpo de ejemplo indicado.
3. **Dada** cualquiera de las documentaciones, **cuando** se interpreta como JSON, **entonces** es válida y las comillas del cuerpo de ejemplo POST están correctamente representadas.

### Historia de usuario 4 - Ampliar los tipos de petición (Prioridad: P2)

Como persona desarrolladora que mantiene el módulo, quiero agregar tipos de petición sin cambiar los tipos que ya existen.

**Por qué esta prioridad**: Facilita futuras ampliaciones, como PUT o DELETE, sin afectar el comportamiento GET y POST.

**Prueba independiente**: Añadir la definición de un tipo nuevo y comprobar que GET y POST conservan sus salidas y que el nuevo tipo se puede armar con los mismos pasos comunes.

**Escenarios de aceptación**:

1. **Dada** una nueva definición de tipo de petición, **cuando** se incorpora al módulo, **entonces** no es necesario modificar las definiciones GET ni POST.
2. **Dado** que el tipo nuevo utiliza URL, método, encabezados y cuerpo opcional, **cuando** se arma, **entonces** esos datos están disponibles en el resultado de la petición y en su documentación.

### Historia de usuario 5 - Ampliar las representaciones del resultado (Prioridad: P2)

Como persona desarrolladora que mantiene el módulo, quiero sumar representaciones del resultado sin modificar el armado de peticiones ni repetirlo para obtener la documentación.

**Por qué esta prioridad**: Permite mostrar los mismos datos en formatos adicionales y evita que las representaciones diverjan.

**Prueba independiente**: Añadir una representación alternativa y comprobar que puede consumir los datos de las peticiones existentes sin cambiar cómo se arman.

**Escenarios de aceptación**:

1. **Dada** una petición armada, **cuando** se solicita la petición y su documentación, **entonces** ambas representaciones corresponden a los mismos datos y al mismo proceso de armado.
2. **Dada** una nueva representación, **cuando** se incorpora, **entonces** no es necesario cambiar el armado de GET ni POST.

### Casos límite

- Si una petición no tiene cuerpo, la petición mostrada indica que no hay cuerpo y su documentación usa `null`, no una cadena vacía ni un objeto.
- Si el cuerpo de ejemplo contiene comillas, estas se representan de manera que la documentación siga siendo JSON válido y el contenido pueda recuperarse sin alteraciones.
- La ejecución del ejemplo no establece conexiones con `api.example.com` ni con ningún otro servidor.
- Las secciones aparecen en el orden GET y luego POST; dentro de cada sección aparecen el título, la petición armada y la documentación JSON, en ese orden.

## Requisitos

### Requisitos funcionales

- **FR-001**: El ejemplo DEBE armar una petición GET con URL `https://api.example.com/users`, encabezado `Accept: application/json` y sin cuerpo.
- **FR-002**: El ejemplo DEBE armar una petición POST con URL `https://api.example.com/users`, encabezado `Content-Type: application/json` y cuerpo `{"name": "Camila", "age": 24, "city": "Mar del Plata"}`.
- **FR-003**: El programa principal DEBE mostrar primero la petición GET y luego la POST. Para cada petición DEBE mostrar un título que identifique el tipo, la petición armada y su documentación JSON, en ese orden.
- **FR-004**: La petición armada mostrada DEBE identificar el método, la URL, los encabezados y el cuerpo cuando exista; para GET DEBE indicar claramente que no hay cuerpo.
- **FR-005**: La documentación de cada petición DEBE ser un objeto JSON con `endpoint`, `method`, `required_headers` y `body_example`. `required_headers` DEBE contener los nombres de encabezado requeridos, sin exigir que incluya sus valores.
- **FR-006**: La documentación GET DEBE incluir `body_example` con valor JSON `null`. La documentación POST DEBE incluir como ejemplo el cuerpo POST especificado.
- **FR-007**: La documentación DEBE ser JSON válido y conservar el contenido del ejemplo del cuerpo, incluidas sus comillas, al interpretarse.
- **FR-008**: Las peticiones DEBEN limitarse a su construcción y presentación por consola; el programa NO DEBE enviarlas ni conectarse a ningún servidor.
- **FR-009**: La petición armada y su documentación DEBEN derivarse de los mismos datos de petición y del mismo proceso de armado, de modo que ambos resultados sean coherentes y no requieran repetir el armado.
- **FR-010**: Agregar un tipo de petición DEBE poder hacerse sin modificar las definiciones de los tipos ya existentes ni el proceso común de armado.
- **FR-011**: Agregar una representación del resultado DEBE poder hacerse sin modificar el proceso de armado de las peticiones existentes.

### Entidades principales

- **Petición HTTP**: Representa el resultado armado con un tipo o método, una URL, encabezados y un cuerpo opcional.
- **Documentación de petición**: Describe el endpoint, el método, los nombres de los encabezados requeridos y el ejemplo de cuerpo, que puede no existir.
- **Representación del resultado**: Presentación de los datos de una petición para consulta, inicialmente como petición legible por consola y como documentación JSON.

## Criterios de éxito

### Resultados medibles

- **SC-001**: En una ejecución completa se muestran exactamente dos secciones de petición, GET antes de POST, y cada sección presenta título, petición y documentación en el orden requerido.
- **SC-002**: El 100 % de las documentaciones mostradas se interpreta como JSON válido y contiene `endpoint`, `method`, `required_headers` y `body_example`.
- **SC-003**: Los valores de URL, encabezados y cuerpo mostrados coinciden exactamente con los datos especificados; GET documenta cuerpo `null` y POST conserva los tres valores del cuerpo.
- **SC-004**: La ejecución del ejemplo no envía peticiones ni establece conexiones a servidores.
- **SC-005**: Una revisión de un cambio que incorpora un nuevo tipo o una nueva representación confirma que las definiciones existentes y el proceso común de armado no necesitan modificaciones.

## Suposiciones

- La documentación de cada tipo se presenta como un objeto JSON con los nombres de campo `endpoint`, `method`, `required_headers` y `body_example`, ya que no se definió un esquema distinto.
- El cuerpo de ejemplo POST se representa dentro de la documentación como una cadena que contiene el texto JSON del cuerpo; GET usa el valor JSON nulo. Así, las comillas internas del cuerpo quedan escapadas en el documento JSON.
- El título identifica cada sección como GET o POST; no se requiere una redacción literal específica para los títulos.
- Las futuras ampliaciones se describen como objetivo de extensibilidad, pero esta versión incluye únicamente GET y POST.
- No se requieren conexiones, servicios externos ni lectura de datos de archivos o de la persona usuaria.
