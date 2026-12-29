# Especificación de funcionalidad: Billetera y eventos de transacción

**Rama de funcionalidad**: `observer`

**Creada**: 2026-12-29

**Estado**: Borrador

**Entrada**: Descripción de usuario: módulo de billetera virtual para registrar transacciones, permitir cambios de estado válidos y mostrar notificaciones y registros simulados ante cada evento.

## Escenarios de usuario y pruebas

### Historia de usuario 1 - Registrar y procesar transacciones (Prioridad: P1)

Como persona que ejecuta el ejemplo, quiero registrar transacciones y ver una notificación al usuario y un registro del evento para cada creación y cambio de estado permitido.

**Por qué esta prioridad**: Es el flujo principal que permite observar el ciclo de vida de una transacción y la evidencia asociada a sus eventos.

**Prueba independiente**: Crear una transacción y cambiarla desde pendiente a un estado final; comprobar sus datos, las dos acciones visibles y su orden.

**Escenarios de aceptación**:

1. **Dado** que se crea una transacción con identificador, email y monto, **cuando** se registra, **entonces** queda pendiente y se muestran una notificación por email y un registro que identifican la transacción y el estado pendiente.
2. **Dado** que una transacción está pendiente, **cuando** se confirma, rechaza o expira, **entonces** cambia al estado solicitado y se muestran una notificación con el estado nuevo y un registro con el estado anterior y el nuevo.
3. **Dado** cualquier evento de una transacción, **cuando** se muestran sus acciones, **entonces** la notificación por email aparece antes que el registro en el log; el email incluye el identificador, el email del usuario, el monto y el estado aplicable, y el log incluye el identificador y el evento.
4. **Dado** el escenario de demostración, **cuando** se ejecuta completo, **entonces** se muestran en orden las operaciones de crear y confirmar TX-001, crear y rechazar TX-002, intentar expirar TX-001, y crear y expirar TX-003, indicando qué se hace antes de cada operación.

### Historia de usuario 2 - Manejar cambios no permitidos (Prioridad: P2)

Como persona que ejecuta el ejemplo, quiero conocer claramente por qué se rechaza un cambio de estado no permitido y que el ejemplo continúe.

**Por qué esta prioridad**: Evita cambios inválidos sin ocultar el motivo ni interrumpir las operaciones posteriores.

**Prueba independiente**: Intentar cambiar una transacción ya finalizada; comprobar que no cambia, no genera acciones y que una operación posterior se ejecuta.

**Escenarios de aceptación**:

1. **Dado** que una transacción ya está confirmada, rechazada o expirada, **cuando** se intenta cambiarla a otro estado, **entonces** permanece sin cambios, se muestra un mensaje claro con su identificador y el motivo, y no se muestra email ni registro de evento.
2. **Dado** que una operación del ejemplo intenta un cambio no permitido, **cuando** se informa el error, **entonces** el programa continúa con la siguiente operación.

### Historia de usuario 3 - Incorporar acciones para eventos (Prioridad: P3)

Como persona desarrolladora que mantiene el módulo, quiero agregar una acción para los eventos sin cambiar las reglas de las transacciones ni las acciones existentes.

**Por qué esta prioridad**: Permite ampliar las respuestas a eventos en el futuro manteniendo aislados los comportamientos existentes.

**Prueba independiente**: Incorporar conceptualmente una acción adicional a la configuración del ejemplo y comprobar que las transacciones, el email y el log existentes no requieren cambios.

**Escenarios de aceptación**:

1. **Dado** un evento de transacción, **cuando** se incorpora una acción adicional, **entonces** puede ejecutarse junto a las acciones existentes sin modificar las reglas de estado ni el comportamiento de estas.

### Casos límite

- Intentar cambiar desde cualquiera de los tres estados finales: el intento se rechaza y no produce cambios ni acciones.
- Intentar pasar de pendiente a pendiente: el intento se rechaza porque solo se permiten transiciones de pendiente a un estado final.
- Un evento válido debe producir exactamente una notificación y un registro; el registro inicial de una transacción se realiza una sola vez.
- Una operación rechazada no debe producir salidas que parezcan acciones ejecutadas.

## Requisitos

### Requisitos funcionales

- **FR-001**: El sistema DEBE registrar cada transacción una sola vez, con identificador, email del usuario y monto, e iniciar su estado como pendiente.
- **FR-002**: Al registrar una transacción, el sistema DEBE emitir una notificación simulada por email y registrar el evento inicial en el log.
- **FR-003**: El sistema DEBE admitir únicamente transiciones desde pendiente hacia confirmada, rechazada o expirada.
- **FR-004**: Al aceptar un cambio de estado, el sistema DEBE actualizar el estado y emitir una notificación por email y un registro del cambio.
- **FR-005**: Cada notificación por email DEBE mostrar el identificador de la transacción, el email del usuario, el monto y el estado vigente tras el evento.
- **FR-006**: Cada registro en el log DEBE mostrar el identificador de la transacción; en un cambio de estado, DEBE indicar tanto el estado anterior como el nuevo.
- **FR-007**: Para cada evento, el sistema DEBE mostrar primero la notificación por email y después el registro en el log, distinguiendo claramente ambas acciones simuladas.
- **FR-008**: Si una transición no está permitida, el sistema DEBE conservar el estado actual, no emitir notificación ni registro, e informar claramente el identificador y el motivo.
- **FR-009**: El ejemplo DEBE ejecutar, en este orden, la creación y confirmación de TX-001, la creación y rechazo de TX-002, un intento de expiración de TX-001 ya confirmada, y la creación y expiración de TX-003.
- **FR-010**: El ejemplo DEBE mostrar qué operación se realiza y continuar con la siguiente operación después de un cambio no permitido.
- **FR-011**: El modelo de eventos DEBE permitir agregar acciones ante eventos sin modificar las reglas de transacción ni las acciones existentes.

### Fuera de alcance

- Endpoints, APIs, interfaz gráfica y base de datos.
- Envío real de emails, escritura del log en archivos e implementación de SMS.
- Movimientos de saldo y expiración automática por tiempo.
- Validación de los datos de la transacción, concurrencia y reintentos ante fallas de las acciones.
- Tests automatizados.

### Entidades clave

- **Transacción**: operación de billetera identificada de forma única en el ejemplo, asociada al email del usuario y a un monto, con uno de los estados admitidos.
- **Evento de transacción**: registro observable de la creación o de un cambio de estado; incluye la transacción y, para un cambio, los estados anterior y nuevo.
- **Acción ante evento**: respuesta observable a un evento. Las acciones iniciales son notificación simulada por email y registro simulado en el log.

## Criterios de éxito

### Resultados medibles

- **SC-001**: Al ejecutar el escenario completo, se observan exactamente tres creaciones, tres transiciones permitidas y seis pares de acciones: seis emails y seis registros en el log.
- **SC-002**: En los seis eventos válidos, el email aparece primero y contiene el identificador, el email del usuario, el monto y el estado correspondiente; cada registro muestra el identificador y los datos del evento.
- **SC-003**: El intento no permitido sobre TX-001 genera un mensaje que identifica la transacción y explica el motivo, no cambia su estado y no genera email ni registro; el escenario continúa con TX-003.
- **SC-004**: Una acción adicional puede incorporarse al ejemplo sin cambiar las reglas de estado ni las acciones de email y log existentes.

## Suposiciones

- Los sistemas de email y de log son simulaciones cuya actividad se presenta claramente por consola; no hay entrega externa ni persistencia en archivos.
- Los datos de ejemplo, incluidos email y monto, se definen en el propio programa; no se solicitan datos de entrada a quien lo ejecuta.
- Las acciones simuladas se completan sin fallar y se ejecutan en el orden indicado para cada evento.
- Las transacciones y sus eventos solo necesitan existir durante la ejecución de demostración; no se requiere persistencia entre ejecuciones.
- No se especifica un formato de moneda; el monto se presenta como fue definido para el dato de ejemplo.
