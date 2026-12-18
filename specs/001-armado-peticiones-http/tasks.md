# Tareas: Armado de peticiones HTTP

**Documentos de entrada**: diseño en `specs/001-armado-peticiones-http/`

**Prerequisitos**: `plan.md`, `spec.md`, `research.md`, `data-model.md` y `contracts/consola.md`

**Pruebas automatizadas**: No se incluyen, según el alcance solicitado y la constitución del proyecto. La compilación y ejecución manual final sí se incluye.

**Organización**: tareas agrupadas por historia de usuario; las etiquetas `[USn]` corresponden a las historias de `spec.md`.

**Formato**: `- [ ] Tnnn [P?] [USn?] Descripción con ruta de archivo`

## Fase 1: Preparación

**Objetivo**: preparar la estructura fuente indicada en el plan, sin añadir herramientas de build ni dependencias.

- [ ] T001 Crear el directorio fuente `src/` para las ocho clases Java descritas en `specs/001-armado-peticiones-http/plan.md`.

## Fase 2: Fundamentos compartidos

**Objetivo**: definir los pasos comunes y el tipo de método que necesitan las historias de usuario.

- [ ] T002 [P] Crear la interfaz `Builder` en `src/Builder.java` con `void setUrl(String url)`, `void setMethod(HttpMethod method)`, `void addHeader(String name, String value)` y `void setBody(String body)`; no agregar `getResult()` a la interfaz e incluir un comentario breve en español que identifique su rol.
- [ ] T003 [P] Crear el enum `HttpMethod` en `src/HttpMethod.java` con los valores `GET` y `POST`, sin declaración `package`, e incluir un comentario breve en español que identifique su rol de apoyo.

**Punto de control**: la interfaz común y el enum están definidos; no se han agregado dependencias ni herramientas de build.

## Fase 3: Historia de usuario 1 - Consultar una petición GET (Prioridad: P1)

**Objetivo**: construir y mostrar por consola la petición GET con su URL, encabezado y ausencia de cuerpo.

**Verificación independiente**: compilar las clases implementadas hasta esta fase y ejecutar `Main`; comprobar que se identifica GET, se muestra `https://api.example.com/users`, aparece `Accept: application/json` y el cuerpo se presenta como `sin cuerpo`.

### Implementación

- [ ] T004 [P] [US1] Crear el producto `HttpRequest` en `src/HttpRequest.java` con campos `final` `url`, `method`, `headers` y `body`, constructor de cuatro valores, copia no modificable de `headers`, sin métodos de mutación, `toString()` con método/URL, `Headers: ` y `Body: ` en líneas separadas, y `sin cuerpo` para cuerpo `null`; incluir un comentario breve en español sobre el rol del producto.
- [ ] T005 [P] [US1] Crear `HttpRequestBuilder` en `src/HttpRequestBuilder.java` implementando `Builder`; acumular URL, método, cuerpo y encabezados en un `HashMap<String, String>`, guardar en `addHeader` nombre y valor, e implementar `HttpRequest getResult()`; incluir un comentario breve en español sobre el rol del builder.
- [ ] T006 [P] [US1] Crear `Director` en `src/Director.java` con `void constructGETRequest(Builder builder)`; definir en orden la URL `https://api.example.com/users`, método `GET` y encabezado `Accept: application/json`, sin llamar a `setBody`; incluir un comentario breve en español sobre el rol del Director.
- [ ] T007 [US1] Crear `Main` en `src/Main.java` para instanciar el Director y un `HttpRequestBuilder` nuevo, construir GET y mostrar con `System.out.println` un título que lo identifique seguido por la petición; incluir un comentario breve en español sobre el rol del cliente.

**Punto de control**: GET se puede construir y mostrar independientemente, sin conexión de red.

## Fase 4: Historia de usuario 2 - Consultar una petición POST (Prioridad: P1)

**Objetivo**: agregar la construcción y presentación de POST después de GET, con el encabezado y cuerpo especificados.

**Verificación independiente**: compilar y ejecutar `Main`; comprobar que GET sigue primero y POST muestra `Content-Type: application/json` y el cuerpo con `Camila`, `24` y `Mar del Plata`.

### Implementación

- [ ] T008 [US2] Agregar a `src/Director.java` `void constructPOSTRequest(Builder builder)` con URL `https://api.example.com/users`, método `POST`, encabezado `Content-Type: application/json` y cuerpo `{"name": "Camila", "age": 24, "city": "Mar del Plata"}`; mantener el método GET separado y no inspeccionar el tipo concreto de builder.
- [ ] T009 [US2] Actualizar `src/Main.java` para crear un `HttpRequestBuilder` nuevo para POST, llamar `constructPOSTRequest`, obtener el producto y mostrar título y petición después de la sección GET, sin reutilizar el builder GET.

**Punto de control**: GET y POST se muestran en ese orden, cada uno con su propio estado de construcción.

## Fase 5: Historia de usuario 3 - Consultar la documentación JSON (Prioridad: P1)

**Objetivo**: generar y mostrar documentación JSON válida para ambas peticiones usando los mismos pasos de armado.

**Verificación independiente**: compilar y ejecutar el programa; interpretar cada documento mostrado como JSON y comprobar los campos `endpoint`, `method`, `requiredHeaders` y `bodyExample`; GET debe tener `null` y POST debe conservar el cuerpo original al interpretar su cadena.

### Implementación

- [ ] T010 [US3] Crear el producto `ApiDocEntry` en `src/ApiDocEntry.java` con campos `final` `endpoint`, `method`, `requiredHeaders` y `bodyExample`, constructor de cuatro valores, copia no modificable de la lista, sin métodos de mutación y `toString()` que concatene JSON con esos campos; representar encabezados como arreglo de nombres, el cuerpo ausente como `null` sin comillas y las cadenas con escape JSON para comillas, barras inversas y caracteres de control; incluir un comentario breve en español sobre el rol del producto.
- [ ] T011 [US3] Crear `ApiDocBuilder` en `src/ApiDocBuilder.java` implementando `Builder`; acumular la URL como endpoint, el método, solo el nombre de cada encabezado en una lista y el cuerpo opcional; implementar `ApiDocEntry getResult()` e incluir un comentario breve en español sobre el rol del builder.
- [ ] T012 [US3] Actualizar `src/Main.java` para construir también la documentación GET y POST con instancias nuevas de `ApiDocBuilder`, pasando cada builder al mismo método GET o POST del Director usado para su petición; imprimir para cada tipo título, `HttpRequest` y `ApiDocEntry` en ese orden, sin reutilizar builders.

**Punto de control**: los dos documentos son JSON válidos y corresponden a los mismos datos usados para construir sus respectivas peticiones.

## Fase 6: Historia de usuario 4 - Ampliar los tipos de petición (Prioridad: P2)

**Objetivo**: dejar explícito en el código el punto de extensión para agregar tipos sin alterar las definiciones GET y POST.

**Verificación independiente**: revisar `src/Builder.java`, `src/HttpMethod.java` y `src/Director.java`; confirmar que los pasos comunes reciben solo la interfaz, que cada tipo puede añadirse con un valor de enum y un método nuevo del Director, y que no hay condiciones por tipo concreto ni cambios necesarios en los métodos existentes. No agregar PUT o DELETE en esta versión.

### Implementación

- [ ] T013 [US4] Refinar el comentario de rol en `src/Director.java` para explicar en español que el Director depende solo de `Builder` y que un tipo futuro se incorpora con un método de construcción nuevo, manteniendo GET y POST separados y sin `instanceof` ni condicionales por builder.

**Punto de control**: la extensión futura no requiere cambiar los pasos comunes ni el código de los tipos ya definidos.

## Fase 7: Historia de usuario 5 - Ampliar las representaciones del resultado (Prioridad: P2)

**Objetivo**: dejar claro en el contrato de construcción que cada representación puede producir su propio producto sin cambiar el armado común.

**Verificación independiente**: revisar `src/Builder.java`, `src/ApiDocBuilder.java` y `src/ApiDocEntry.java`; confirmar que `Builder` no declara `getResult()`, y que una representación adicional puede implementar los mismos pasos y obtener su producto desde su builder concreto.

### Implementación

- [ ] T014 [US5] Refinar el comentario de rol en `src/Builder.java` para aclarar en español que cada builder concreto puede producir un producto distinto y que la obtención de resultado pertenece al builder concreto, sin agregar `getResult()` a la interfaz ni modificar los pasos comunes.

**Punto de control**: la representación JSON y cualquier representación futura quedan desacopladas del proceso de armado.

## Fase 8: Verificación final

**Objetivo**: compilar y ejecutar el escenario completo según lo solicitado, sin añadir pruebas automatizadas.

- [ ] T015 Compilar y ejecutar `src/Main.java` junto con las otras siete clases desde la raíz usando `javac` y `java`, siguiendo los comandos de `specs/001-armado-peticiones-http/quickstart.md`; confirmar visualmente orden, datos, JSON válido y ausencia de envío de solicitudes.

## Dependencias y orden de ejecución

### Dependencias entre fases

- **Preparación**: no tiene prerequisitos.
- **Fundamentos compartidos**: depende de T001 y bloquea las historias.
- **US1**: depende de T001-T003.
- **US2**: depende de US1 porque extiende los mismos archivos `Director.java` y `Main.java`.
- **US3**: depende de US1 y US2 para generar las dos documentaciones y conservar el orden final de salida.
- **US4**: depende de los fundamentos y de los métodos GET/POST ya definidos; es una ampliación de comentarios/estructura, no agrega métodos fuera de alcance.
- **US5**: depende de la interfaz y del producto JSON implementado en US3.
- **Verificación final**: depende de todas las historias.

### Grafo de historias

```text
Preparación
  └── Fundamentos
       └── US1 (GET)
            └── US2 (POST)
                 └── US3 (documentación JSON)
                      ├── US4 (extensión de tipos) ─────────┐
                      └── US5 (extensión de representaciones) ─┴── Verificación final
```

US4 y US5 no cambian el comportamiento de ejecución ya implementado. Sus tareas de comentarios afectan archivos distintos y pueden realizarse en paralelo una vez completada US3.

### Oportunidades de paralelización

- **Fundamentos**: T002 y T003 son independientes y modifican archivos distintos.
- **US1**: después de T002-T004, T005 y T006 pueden implementarse en paralelo; T007 espera a que ambos estén completos.
- **US2**: T008 y T009 son secuenciales porque `Main` invoca el método POST del Director.
- **US3**: T010, T011 y T012 son secuenciales porque el builder depende del producto y `Main` depende de ambos.
- **US4 / US5**: T013 y T014 pueden ejecutarse en paralelo; modifican `Director.java` y `Builder.java`, respectivamente.

## Ejemplos de ejecución en paralelo

```text
US1, después de T002-T004:
  T005 -> src/HttpRequestBuilder.java
  T006 -> src/Director.java

US2:
  Sin paralelismo seguro dentro de la historia: T009 depende de T008.

US3:
  Sin paralelismo seguro dentro de la historia: T011 depende de T010 y T012 depende de ambos.

US4 y US5, después de US3:
  T013 -> src/Director.java
  T014 -> src/Builder.java
```

## Estrategia de implementación

### MVP

1. Completar preparación y fundamentos compartidos.
2. Completar US1 y ejecutar el ejemplo GET para revisar URL, encabezado y ausencia de cuerpo.
3. US1 es el incremento MVP solicitado; no requiere endpoints, red, dependencias ni tests automatizados.

### Entrega incremental

1. US1 entrega GET.
2. US2 incorpora POST y mantiene GET primero.
3. US3 añade documentación JSON de ambas peticiones y completa el resultado funcional.
4. US4 y US5 dejan visibles los puntos de extensión mediante la estructura y comentarios de código, sin implementar métodos o formatos fuera del alcance.
5. Completar T015 para compilar y mostrar el escenario entero.

## Notas

- `[P]` indica tareas independientes en archivos distintos y sin dependencias pendientes.
- `[USn]` enlaza cada tarea de historia con la historia correspondiente de `spec.md`.
- No se incluyen tareas de tests automatizados ni de actualización de README, guías u otra documentación externa.
- Cada clase Java debe llevar el comentario breve en español que identifica su rol, según la constitución.
