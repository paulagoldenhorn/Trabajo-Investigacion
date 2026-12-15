# Guía de verificación manual

## Requisitos previos

- JDK 17 o superior disponible en `PATH`.
- Ejecutar los comandos desde la raíz del proyecto.
- Los archivos de muestra existentes bajo `data/`; no crear `data/inexistente.txt`.

## Compilar

```sh
mkdir -p out
javac -encoding UTF-8 -d out src/*.java
```

La compilación debe finalizar sin errores.

## Ejecutar

```sh
java -cp out Main
```

## Comprobar la salida

1. Verificar que se presentan las rutas en el orden descrito en [el contrato de consola](./contracts/consola.md).
2. Verificar que TXT aparece línea por línea, CSV usa ` | ` entre columnas y JSON se muestra como texto.
3. Verificar que `data/ejemplo.xyz` informa que la extensión no está soportada y que después se muestra CSV.
4. Verificar que `data/inexistente.txt` informa que el archivo no existe y que después se muestra JSON.
5. Verificar que los mensajes identifican cada archivo y su motivo, y que no aparecen stack traces.
6. Confirmar que `data/inexistente.txt` sigue sin existir y que los archivos bajo `data/` no fueron modificados.

Esta guía valida manualmente el escenario; no agrega ni requiere pruebas automatizadas.
