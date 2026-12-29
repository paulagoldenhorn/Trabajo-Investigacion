# Contrato de salida por consola

La aplicación no expone endpoints ni acepta comandos o datos de entrada. La salida de consola es el contrato observable para la persona que ejecuta la demostración.

## Operaciones

Antes de cada operación se muestra una descripción clara. El programa las ejecuta en este orden:

1. Crear y confirmar `TX-001`.
2. Crear y rechazar `TX-002`.
3. Intentar expirar `TX-001`, ya confirmada.
4. Crear y expirar `TX-003`.

## Eventos válidos

Cada creación o cambio de estado permitido genera exactamente dos mensajes, en este orden:

1. Una línea distinguible con el prefijo `[EMAIL]`, identificador, email del usuario, monto y estado vigente.
2. Una línea distinguible con el prefijo `[LOG]` e identificador. Para la creación indica el estado pendiente; para un cambio incluye el estado anterior y el nuevo.

Los nombres de estado se presentan en español: pendiente, confirmada, rechazada y expirada. La salida no representa envío de email real ni escritura a un archivo.

## Transición no permitida

Para el intento de expirar `TX-001`, se muestra un mensaje claro que incluye el identificador y el motivo. No se emite ninguna línea `[EMAIL]` ni `[LOG]` para ese intento, no se modifica el estado y la ejecución continúa con la siguiente operación.
