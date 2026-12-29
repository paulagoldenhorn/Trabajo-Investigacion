# Verificación rápida: Billetera y eventos de transacción

## Requisitos

- JDK 17 o superior disponible en `PATH`.
- Ejecutar los comandos desde la raíz del proyecto.

## Compilar y ejecutar

```sh
javac -d out src/*.java
java -cp out Main
```

## Resultado esperado

- El programa describe, en orden, la creación y confirmación de `TX-001`, la creación y rechazo de `TX-002`, el intento no permitido de expirar `TX-001` y la creación y expiración de `TX-003`.
- Se muestran seis eventos válidos; cada uno emite primero una línea `[EMAIL]` y después una `[LOG]`.
- Los mensajes de email contienen identificador, email del usuario, monto y estado en español. Los registros muestran el identificador y la creación o el estado anterior y el nuevo.
- El intento no permitido identifica `TX-001` y el motivo, no emite líneas de acción y no impide la operación posterior de `TX-003`.

Para las entidades, estados y precondiciones, consultar [data-model.md](./data-model.md). Para el orden y contenido de mensajes, consultar [contracts/console-output.md](./contracts/console-output.md).
