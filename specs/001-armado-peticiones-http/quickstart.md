# Guía de verificación manual

## Requisito previo

Disponer de un JDK 17 o superior y ejecutar los comandos desde la raíz del proyecto.

## Compilar

```sh
mkdir -p out
javac -d out src/Main.java src/Builder.java src/HttpMethod.java src/HttpRequest.java src/ApiDocEntry.java src/HttpRequestBuilder.java src/ApiDocBuilder.java src/Director.java
```

La compilación debe finalizar sin errores.

## Ejecutar

```sh
java -cp out Main
```

## Resultado esperado

La salida debe contener GET antes de POST. Cada bloque debe mostrar el título, la petición y un objeto JSON, en ese orden. Un resultado representativo es:

```text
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

Comprobar visualmente que GET no tiene cuerpo, que el cuerpo de POST conserva sus valores y que el JSON de POST muestra las comillas internas escapadas. Revisar que ningún bloque contenga información distinta a la de la petición correspondiente. Esta versión no añade tests automatizados; la ejecución solo presenta datos de ejemplo y no contacta con ningún servidor.
