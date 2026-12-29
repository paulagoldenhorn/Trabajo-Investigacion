# Modelo de datos: Billetera y eventos de transacción

## TransactionStatus

Enumera los estados posibles de una transacción y el nombre en español que se presenta a quien ejecuta el programa.

| Valor | Nombre mostrado | Tipo |
|---|---|---|
| `PENDING` | pendiente | Inicial |
| `CONFIRMED` | confirmada | Final |
| `REJECTED` | rechazada | Final |
| `EXPIRED` | expirada | Final |

Solo se permite la transición desde `PENDING` a uno de los tres estados finales. Los estados finales no tienen transiciones salientes permitidas.

## TransactionSubject

Representa una transacción y es el sujeto concreto observado.

| Campo | Tipo | Regla |
|---|---|---|
| `id` | Texto | Identifica la transacción y aparece en todos sus mensajes. |
| `userEmail` | Texto | Destinatario que se incluye en cada mensaje de email. |
| `amount` | `BigDecimal` | Monto incluido en cada mensaje de email. |
| `status` | `TransactionStatus` | Nulo hasta el registro; después refleja el único estado actual. |
| Observadores asociados | Lista de `TransactionObserver` | Se notifican en el orden en que se asocian. |

### Reglas del ciclo de vida

1. Al construirse, la transacción todavía no está registrada.
2. `register()` se acepta una sola vez: establece `PENDING` y notifica a los observadores.
3. `register()` en una transacción ya registrada lanza `IllegalStateException` con el identificador y el motivo; no modifica el estado ni notifica.
4. `changeStatus(newStatus)` solo se acepta luego del registro y si `newStatus` es `CONFIRMED`, `REJECTED` o `EXPIRED`.
5. Si se intenta cambiar antes del registro, el método lanza `IllegalStateException` con el identificador y el motivo de no estar registrada, sin formar el mensaje a partir de un estado nulo.
6. Cualquier otro cambio no permitido lanza `IllegalStateException` con el identificador y el motivo. El estado se conserva y no se notifica a los observadores.
7. El método que aplica una transición válida cambia el estado antes de notificar, para que los observadores consulten el valor nuevo.

## TransactionObserver

Abstracción de un observador que consulta (`pull`) el `TransactionSubject` al recibir `update()`.

| Campo | Tipo | Regla |
|---|---|---|
| Sujeto observado | `TransactionSubject` | Referencia a una sola transacción. |
| `observerState` | `TransactionStatus` anulable | Empieza nulo; después de cada actualización guarda el último estado que observó. |

Cada instancia de observador pertenece a una transacción y actualiza `observerState` al procesar cada notificación.

## Observadores concretos

- **EmailNotificationObserver**: en cada evento simula el email; incluye identificador, email, monto y estado actual.
- **TransactionLogObserver**: con `observerState` nulo registra la creación en pendiente; en actualizaciones posteriores registra el identificador, el estado anterior y el nuevo.

Ambos muestran sus mensajes con prefijos `[EMAIL]` y `[LOG]`, respectivamente. `Main` asocia el observador de email antes que el del log.
