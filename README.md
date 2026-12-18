# Patrón *Builder*
![Static Badge](https://img.shields.io/badge/Categor%C3%ADa-Creacionales-blue) 

## 1. Descripción del caso de uso

**Problema:** El fin es crear un módulo capaz de armar peticiones HTTP, las cuales pueden tener diferentes métodos y datos (URL, encabezados y cuerpo) pero que, en esencia, se construyen de la misma manera. Inicialmente se soportan los métodos GET y POST, aunque se planea poder agregar más en el futuro. Además, se debe poder generar una documentación en formato JSON de cada tipo de petición. 

**Solución:** Con el patrón `Builder`, se puede encapsular en una interfaz la definición de los pasos de construcción para que cada constructor concreto los implemente y produzca un resultado distinto (uno la petición HTTP y otro su documentación JSON). Luego, un director ensambla cada tipo de petición invocando esos pasos en el orden correcto, sin conocer qué constructor concreto recibe. Así, el mismo proceso de armado sirve para obtener ambos productos.

## 2. Registro de ejecución

| Fase SDD | Modelo de lenguaje | Tiempo de ejecución | Créditos consumidos
| :--- | :--- | :--- | :--- |
| **Specify** | Copilot Fusion (gpt-6-luna) | 00m 56s | 1,3 
| **Plan** | Copilot Fusion (gpt-6-luna) | 02m 27s | 2,4 
| **Tasks** | Copilot Fusion (gpt-6-luna) | 02m 14s | 2,4 
| **Implement** | Copilot Fusion (mai-code-2-flash) | 01m 31s | 2,0 
| **Total** | - | **07m 08s** | **8,1**

### Prompt `Specify`

```text
/speckit-specify Quiero un módulo que permita armar peticiones HTTP de distintos tipos y generar la documentación en formato JSON de cada tipo de petición. Las peticiones solo se construyen y se muestran por consola: no se envían a ningún servidor.

Tipos de petición soportados inicialmente: GET y POST. Todas las peticiones se arman con los mismos pasos (definir la URL, el método, los encabezados y, si corresponde, el cuerpo), pero cada tipo usa valores distintos. Se espera que en el futuro se agreguen más tipos (por ejemplo PUT o DELETE), por lo que agregar un tipo nuevo no debe obligar a modificar el armado de los tipos existentes.

Usuarios:
- Persona que ejecuta el programa de ejemplo: quiere ver por consola cada petición armada y su documentación JSON.
- Persona desarrolladora que mantiene el módulo: quiere poder sumar nuevos tipos de petición y nuevas representaciones del resultado sin romper lo existente.

Historias de usuario:
1. Como persona que ejecuta el ejemplo, quiero ver por consola una petición GET armada, con su método, URL, encabezados y sin cuerpo.
2. Como persona que ejecuta el ejemplo, quiero ver por consola una petición POST armada, con su método, URL, encabezados y cuerpo.
3. Como persona que ejecuta el ejemplo, quiero ver por consola la documentación en formato JSON de cada tipo de petición, con su endpoint, método, nombres de los encabezados requeridos y un ejemplo de cuerpo (en el JSON, si la petición no tiene cuerpo, el ejemplo de cuerpo es null).
4. Como persona desarrolladora que mantiene el módulo, quiero poder sumar un nuevo tipo de petición, o nuevas representaciones del resultado (por ejemplo, otro formato de documentación), sin modificar el armado de los tipos ya soportados.
5. Como persona desarrolladora que mantiene el módulo, quiero que el mismo proceso de armado sirva tanto para obtener la petición como para obtener su documentación, sin duplicar los pasos de armado.

Datos de los dos tipos de petición:
- GET: URL https://api.example.com/users, encabezado Accept: application/json, sin cuerpo.
- POST: URL https://api.example.com/users, encabezado Content-Type: application/json, cuerpo {"name": "Camila", "age": 24, "city": "Mar del Plata"}.

El programa principal arma primero la petición GET y luego la petición POST. Para cada una muestra por consola un título que identifica el tipo, la petición armada y su documentación JSON, en ese orden. El sitio https://api.example.com es solo texto de ejemplo: no se realiza ninguna conexión.

Fuera de alcance: envío real de peticiones, implementación de endpoints, servidores o APIs reales, interfaz gráfica, validación del contenido de la URL o del cuerpo, métodos distintos de GET y POST, lectura de datos desde archivos o desde el usuario, tests automatizados.

Criterios de éxito:
- Al ejecutar el programa se ven en consola, correctamente identificadas, las dos peticiones armadas y la documentación JSON de cada una.
- La documentación de cada petición tiene formato JSON válido, incluyendo el cuerpo de ejemplo con sus comillas correctamente escapadas.
- Sumar un tipo de petición nuevo requiere solo agregar código nuevo para ese tipo, sin cambiar el armado de los tipos existentes.
- Sumar una nueva representación del resultado requiere solo agregar código nuevo para esa representación, sin cambiar el armado de las peticiones.
- Obtener la petición y obtener su documentación usan el mismo proceso de armado.

No dejes marcas [NEEDS CLARIFICATION]: si algo no está definido, asume la opción más simple y documenta la suposición.
```

### Prompt `Plan`

```text
/speckit-plan Stack técnico: Java 17+, sin paquetes (sin declaración package), sin dependencias externas ni herramientas de build. Se compila con javac y se ejecuta con java desde la raíz del proyecto. El JSON de la documentación se arma a mano con concatenación de texto, sin librerías.

Patrón de diseño obligatorio: Builder, con Director. Roles:
- Builder (interfaz): Builder, con los métodos "void setUrl(String url)", "void setMethod(HttpMethod method)", "void addHeader(String name, String value)" y "void setBody(String body)". No declara un método para obtener el resultado, porque cada builder concreto produce un producto de tipo distinto.
- Producto 1: HttpRequest, con atributos final y sin métodos que los modifiquen, con url, method, headers (Map<String, String>) y body. Se crea con un constructor que recibe los cuatro valores. Su toString devuelve el método y la URL en la primera línea, luego "Headers: " con los encabezados y luego "Body: " con el cuerpo, cada uno en su propia línea. Si el cuerpo es null, la línea Body muestra "sin cuerpo".
- Producto 2: ApiDocEntry, con atributos final y sin métodos que los modifiquen, con endpoint, method, requiredHeaders (List<String> con solo los nombres de los encabezados) y bodyExample. Se crea con un constructor que recibe los cuatro valores. Su toString devuelve un objeto JSON con esos cuatro campos, armado a mano: endpoint, method y bodyExample se escriben como texto entre comillas dobles, y requiredHeaders como arreglo JSON de textos entre comillas dobles. El bodyExample se escribe con las comillas dobles internas escapadas, y si es null se escribe null sin comillas.
- Builders concretos, cada uno en su propio archivo: HttpRequestBuilder (acumula los datos y expone "HttpRequest getResult()") y ApiDocBuilder (acumula los datos y expone "ApiDocEntry getResult()"). El método addHeader de HttpRequestBuilder guarda nombre y valor en un HashMap, y el de ApiDocBuilder guarda solo el nombre. El setUrl de ApiDocBuilder guarda la URL como endpoint y su setBody guarda el cuerpo como bodyExample.
- Director: Director, con los métodos "void constructGETRequest(Builder builder)" y "void constructPOSTRequest(Builder builder)", que llaman a los métodos del Builder en un orden fijo con los datos de la spec. Solo conoce la interfaz Builder, nunca un builder concreto, y no usa instanceof ni condicionales según el builder recibido. El GET no llama a setBody.
- Tipo de apoyo: HttpMethod, un enum con GET y POST. No es parte del patrón.
- Cliente: Main, que crea un Director y, para cada tipo de petición (GET y luego POST), crea un HttpRequestBuilder y un ApiDocBuilder nuevos (no se reutilizan, porque acumulan estado). Le pasa cada uno al Director por separado, usando el mismo método del Director para ese tipo de petición, y obtiene los resultados con getResult. Muestra con System.out.println un título que identifica el tipo de petición, luego la petición y luego su documentación JSON.

Este caso no puede fallar: todos los datos son fijos y no hay entrada del usuario ni acceso a archivos, por lo que no se agrega manejo de errores ni try/catch.

Estructura de archivos:
- src/Main.java, src/Builder.java, src/HttpMethod.java, src/HttpRequest.java, src/ApiDocEntry.java, src/HttpRequestBuilder.java, src/ApiDocBuilder.java, src/Director.java

Para agregar un tipo de petición nuevo solo debe hacer falta un método nuevo en Director (y el valor correspondiente en HttpMethod) y su llamada en Main. Para agregar una representación nueva del resultado solo debe hacer falta un producto nuevo y un builder concreto nuevo que implemente Builder.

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
* [X]	**Polimorfismo:** el director arma cada variante del objeto a construir (en este caso, las peticiones GET y POST) invocando los pasos de construcción en el orden correcto a través de la interfaz, sin crear productos, sin conocer su estructura interna y sin condicionales según el constructor concreto recibido. De esta manera, el mismo director produce distintos productos según el constructor concreto recibido (en este caso, la petición armada o su documentación JSON). El producto se obtiene del constructor concreto y no del director.
* [X]	**Contrato y encapsulación:** existe una interfaz común con los pasos de construcción (en este caso, para asignar la URL, el método y el cuerpo, y para agregar los encabezados) y cada constructor concreto se encapsula en su propia clase. Cada producto tiene atributos `final`, no ofrece métodos para modificarlo y se crea en un solo paso, al llamar al método de obtención del resultado.
* [X]	**Acoplamiento a la abstracción:** el director solo referencia la interfaz, mientras que la creación de los constructores concretos, del director y la obtención de los productos se realizan en el cliente. Además, el cliente crea un constructor nuevo por cada objeto a construir (en este caso, cada petición y cada documentación) porque los constructores acumulan estado, entonces reutilizar uno arrastraría datos del objeto anterior al producto siguiente (como los encabezados o el cuerpo). 
* [X]	**Extensibilidad:** agregar una nueva variante del objeto a construir (por ejemplo, un nuevo método HTTP como PUT o DELETE) requiere un método nuevo en el director (y, en este caso, su valor en el *enum*) y su invocación en el cliente, sin modificar el armado de las variantes existentes ni los constructores concretos. Agregar una nueva representación del resultado requiere un producto y un constructor concreto nuevos, y su uso en el cliente, sin modificar el director.
* [X]	**Comportamiento esperado:** la ejecución del cliente produce el resultado esperado para cada variante y para cada representación (en este caso, la petición armada y su documentación JSON, para GET y para POST), y cada producto refleja únicamente los datos de su variante, sin restos de otras construcciones (en este caso, el GET no muestra encabezados ni cuerpo del POST).

## 4. Salida por consola
Resultado de ejecutar `java -cp out Main`:
```bash
=== Petición GET ===
GET https://api.example.com/users
Headers: {Accept=application/json}
Body: sin cuerpo
{"endpoint":"https://api.example.com/users","method":"GET","requiredHeaders":["Accept"],"bodyExample":null}
=== Petición POST ===
POST https://api.example.com/users
Headers: {Content-Type=application/json}
Body: {"name": "Camila", "age": 24, "city": "Mar del Plata"}
{"endpoint":"https://api.example.com/users","method":"POST","requiredHeaders":["Content-Type"],"bodyExample":"{\"name\": \"Camila\", \"age\": 24, \"city\": \"Mar del Plata\"}"}
```

## 5. Diagrama UML

![Diagrama UML Strategy](./docs/uml-builder.png)

## 6. Desviaciones respecto de lo pedido
**Empeoramientos**
*	En la clase `ApiDocEntry` se creó un método `escapeJson` con un `switch` de siete casos, mucho más de lo pedido. Además, se aplica al atributo `endpoint`, a cada encabezado y al cuerpo de la documentación. El plan solo pedía escapar las comillas dobles del cuerpo y dejar el resto de los valores sin escapar. Esto contradice la regla 5 de la constitución ("anti-sobrediseño").

**Mejoras**
*	Los constructores de `HttpRequest` y `ApiDocEntry` copian las colecciones de encabezados y las envuelven en colecciones no modificables. Aunque no se pidió, refuerza la inmutabilidad.
*	En el atributo de encabezados de `HttpRequestBuilder` se usó `LinkedHashMap` en lugar del `HashMap` indicado. Es una mejora porque así conserva el orden de inserción al iterar, de modo que la salida mantiene siempre el mismo orden.

