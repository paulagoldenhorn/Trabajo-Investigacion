# Modelo de datos: Armado de peticiones HTTP

## `HttpMethod`

Enum de apoyo que identifica el método de la petición.

| Valor | Uso inicial |
|---|---|
| `GET` | Consulta de usuarios sin cuerpo |
| `POST` | Creación de usuario con cuerpo JSON de ejemplo |

## `HttpRequest`

Producto que representa la petición HTTP construida y que se presenta como texto legible.

| Campo | Tipo | Regla |
|---|---|---|
| `url` | `String` | Para ambos ejemplos: `https://api.example.com/users`. |
| `method` | `HttpMethod` | `GET` o `POST`. |
| `headers` | `Map<String, String>` | Nombre y valor de encabezado; GET contiene `Accept` y POST `Content-Type`. El producto conserva una copia no modificable del mapa recibido. |
| `body` | `String` o `null` | GET es `null`; POST es `{"name": "Camila", "age": 24, "city": "Mar del Plata"}`. |

El constructor recibe los cuatro campos. El producto no ofrece operaciones para cambiar sus valores. Su presentación contiene método y URL, encabezados y cuerpo; cuando el cuerpo es nulo, muestra `sin cuerpo`.

## `ApiDocEntry`

Producto que representa la documentación JSON de una petición.

| Campo | Tipo | Regla |
|---|---|---|
| `endpoint` | `String` | Igual a la URL de `HttpRequest`. |
| `method` | `HttpMethod` | Igual al método de `HttpRequest`; se representa en JSON con su nombre (`GET` o `POST`). |
| `requiredHeaders` | `List<String>` | Solo nombres: `["Accept"]` para GET y `["Content-Type"]` para POST. El producto conserva una copia no modificable de la lista recibida. |
| `bodyExample` | `String` o `null` | GET es `null`; POST contiene el texto JSON del cuerpo especificado. El campo JSON es una cadena para POST y el valor JSON nulo para GET. |

El constructor recibe los cuatro campos. El producto no ofrece operaciones para cambiar sus valores. `toString()` produce un objeto JSON válido con los mismos nombres de campo; escapa caracteres reservados de JSON en los valores de texto.

## Builders y relaciones

- `Builder` define los cuatro pasos comunes: URL, método, encabezado y cuerpo opcional. No define una operación para obtener un resultado.
- `HttpRequestBuilder` implementa `Builder`; acumula el nombre y valor de encabezado en un mapa y produce `HttpRequest` mediante `getResult()`.
- `ApiDocBuilder` implementa `Builder`; acumula únicamente los nombres de encabezado en una lista, trata la URL como endpoint y produce `ApiDocEntry` mediante `getResult()`.
- `Director` usa únicamente `Builder`. Sus operaciones GET y POST aplican los valores específicos del ejemplo y no inspeccionan la clase concreta.
- `Main` crea un `Director` y builders nuevos para cada producto de cada método; obtiene y presenta GET antes de POST.

## Reglas y estados

- GET no recibe una llamada a `setBody`; su cuerpo y ejemplo de cuerpo permanecen `null`.
- POST recibe el cuerpo de ejemplo especificado.
- Cada builder representa una sola construcción; no se reutiliza entre GET, POST ni entre productos.
- Ambos productos corresponden a los mismos pasos de construcción y datos del tipo que se armó.
- No se valida contenido de URL o cuerpo, ni se envía la petición.

No hay persistencia, relaciones entre registros ni transiciones de estado persistidas.
