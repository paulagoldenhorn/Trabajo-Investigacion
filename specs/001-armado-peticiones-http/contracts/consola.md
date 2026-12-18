# Contrato de salida por consola

## Comportamiento

Al ejecutar `Main`, la salida estándar presenta primero GET y luego POST. Cada bloque contiene, en este orden:

1. Un título que identifica el método.
2. La representación legible de la petición.
3. La documentación de esa petición como un único objeto JSON válido.

No se aceptan argumentos ni datos de entrada. La ejecución no establece conexiones de red ni envía peticiones.

## Representación de petición

La primera línea contiene método y URL. La segunda comienza con `Headers: ` y presenta el mapa de encabezados. La tercera comienza con `Body: `; para GET muestra `sin cuerpo` y para POST muestra el contenido indicado en la especificación.

## Documentación JSON

Cada bloque JSON contiene estos campos, en este orden de salida:

| Campo | Tipo JSON | Significado |
|---|---|---|
| `endpoint` | cadena | URL de la petición |
| `method` | cadena | Método HTTP |
| `requiredHeaders` | arreglo de cadenas | Nombres de los encabezados requeridos, sin sus valores |
| `bodyExample` | cadena o `null` | Texto JSON del cuerpo para POST; `null` para GET |

Ejemplo GET:

```json
{"endpoint":"https://api.example.com/users","method":"GET","requiredHeaders":["Accept"],"bodyExample":null}
```

Ejemplo POST:

```json
{"endpoint":"https://api.example.com/users","method":"POST","requiredHeaders":["Content-Type"],"bodyExample":"{\"name\": \"Camila\", \"age\": 24, \"city\": \"Mar del Plata\"}"}
```

Las comillas del cuerpo POST se escapan en el documento JSON exterior. Al interpretar `bodyExample`, el valor debe coincidir con el texto JSON del cuerpo POST original.
