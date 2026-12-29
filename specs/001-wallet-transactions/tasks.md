# Tareas: Billetera y eventos de transacción

**Entrada**: Documentos de diseño en `specs/001-wallet-transactions/`

**Prerequisitos**: `plan.md`, `spec.md`, `research.md`, `data-model.md` y `contracts/`

**Alcance de tareas**: Por pedido, esta lista no incluye tareas de pruebas automatizadas ni tareas para README, guías u otra documentación externa. Los comentarios de rol en cada clase fuente sí se incluyen.

**Formato**: `[ID] [P?] [Historia?] Descripción con ruta`

- **[P]**: Puede realizarse en paralelo con tareas en otros archivos que no estén bloqueadas.
- **[US#]**: Historia de usuario a la que pertenece la tarea.
- Todas las tareas incluyen la ruta exacta del archivo o directorio que deben crear o modificar.

## Fase 1: Preparación

**Propósito**: Crear la carpeta fuente requerida por el plan.

- [ ] T001 Crear el directorio de fuentes Java `src/`.

---

## Fase 2: Fundamentos compartidos

**Propósito**: Crear el contrato Observer y los estados compartidos que necesitan las historias.

- [ ] T002 [P] Crear `TransactionStatus` con `PENDING`, `CONFIRMED`, `REJECTED` y `EXPIRED`, sus etiquetas en español y un comentario breve de rol en `src/TransactionStatus.java`.
- [ ] T003 [P] Crear la clase abstracta `Subject`, que solo conoce una lista de `TransactionObserver`, con `public void attach(TransactionObserver observer)` y `protected void notifyObservers()` que invoca `update()` en orden de asociación; incluir su comentario de rol en `src/Subject.java`.
- [ ] T004 [P] Crear la clase abstracta `TransactionObserver` con la referencia a un `TransactionSubject`, `observerState` nulo antes del registro y `abstract void update()`; incluir su comentario de rol en `src/TransactionObserver.java`.

**Punto de control**: Las abstracciones y el enum están definidos; la notificación conoce únicamente a `TransactionObserver`.

---

## Fase 3: Historia de usuario 1 - Registrar y procesar transacciones (Prioridad: P1)

**Meta**: Registrar transacciones en pendiente y producir las acciones observables para creaciones y transiciones permitidas.

**Criterio independiente de aceptación**: El flujo válido muestra una creación pendiente y una transición a estado final; por cada evento aparecen primero `[EMAIL]` con identificador, email, monto y estado, y luego `[LOG]` con el evento correspondiente.

### Implementación

- [ ] T005 [P] [US1] Crear `TransactionSubject` con identificador, email, monto `BigDecimal`, estado y getters; implementar `register()` una sola vez (establece `PENDING`) y `changeStatus()` solo desde `PENDING` a `CONFIRMED`, `REJECTED` o `EXPIRED`; validar antes de mutar o notificar, y lanzar `IllegalStateException` con identificador y motivo ante registro repetido, cambio antes del registro o cualquier transición no permitida, sin modificar estado ni notificar, en `src/TransactionSubject.java`.
- [ ] T006 [P] [US1] Crear `EmailNotificationObserver` que consulte el estado actual, simule cada email con prefijo `[EMAIL]`, incluya identificador, email del usuario, monto y estado en español, actualice `observerState` e incluya comentario de rol en `src/EmailNotificationObserver.java`.
- [ ] T007 [P] [US1] Crear `TransactionLogObserver` que incluya el identificador y use `observerState` nulo para registrar la creación en pendiente; en actualizaciones posteriores mostrar estados anterior y nuevo, imprimir con prefijo `[LOG]`, actualizar `observerState` e incluir comentario de rol en `src/TransactionLogObserver.java`.
- [ ] T008 [US1] Crear `Main` con un único auxiliar que construya cada transacción y sus propios observadores, asocie email antes que log, registre y ejecute las operaciones válidas: crear/confirmar TX-001 (`ana@example.com`, `1250.00`), crear/rechazar TX-002 (`bruno@example.com`, `800.50`) y crear/expirar TX-003 (`carla@example.com`, `99.99`); imprimir qué se hace antes de cada operación e incluir comentario de rol en `src/Main.java`.

**Punto de control**: Las creaciones y cambios permitidos muestran los dos observadores en el orden requerido.

---

## Fase 4: Historia de usuario 2 - Manejar cambios no permitidos (Prioridad: P2)

**Meta**: Informar los intentos inválidos sin alterar la transacción ni interrumpir el ejemplo.

**Criterio independiente de aceptación**: El intento de expirar TX-001 después de confirmarla muestra su identificador y motivo, no produce líneas `[EMAIL]` ni `[LOG]`, y la operación posterior de TX-003 se ejecuta.

### Implementación

- [ ] T009 [US2] Añadir en `Main` el auxiliar de cambio de estado que capture solo `IllegalStateException`, imprima el mensaje sin stack trace y continúe; incorporar el intento de expiración de TX-001 entre el rechazo de TX-002 y la creación/expiración de TX-003, en `src/Main.java`.

**Punto de control**: El escenario final conserva el estado de TX-001 y continúa hasta completar TX-003.

---

## Fase 5: Historia de usuario 3 - Incorporar acciones para eventos (Prioridad: P3)

**Meta**: Permitir sumar acciones sin modificar la transacción ni los observadores existentes.

**Criterio independiente de aceptación**: La colección y el despacho de `Subject` operan contra la abstracción `TransactionObserver`, y `Main` concentra la asociación en un único auxiliar; una nueva acción puede extender esa abstracción y asociarse con una llamada `attach`.

**Implementación**: No requiere una tarea de código adicional. La extensión queda habilitada por T003 y T004, y el punto único de asociación por T008. No se agrega una acción SMS, excluida del alcance.

---

## Fase 6: Cierre transversal

**Propósito**: No se agregan tareas de pruebas ni de documentación externa, según lo solicitado. Los comentarios de rol se realizan junto con la creación de cada clase. La compilación y ejecución de `Main` se conservan como criterio de entrega del plan, no como una tarea de pruebas.

---

## Dependencias y orden de ejecución

### Dependencias entre fases

- **Preparación (Fase 1)**: No tiene dependencias.
- **Fundamentos (Fase 2)**: Depende de T001 y bloquea la implementación de historias.
- **US1 (Fase 3)**: Depende de la Fase 2. T005, T006 y T007 pueden avanzar en paralelo; T008 requiere que estén definidos.
- **US2 (Fase 4)**: Depende de US1 porque añade el intento inválido al escenario de `Main`.
- **US3 (Fase 5)**: Su capacidad se establece en la Fase 2 y su punto de asociación se concreta en US1; no requiere cambios de las acciones existentes.
- **Cierre transversal (Fase 6)**: No agrega tareas por las exclusiones solicitadas.

### Dependencias de historias de usuario

- **US1 (P1)**: Independiente una vez completos los fundamentos compartidos; es el incremento MVP.
- **US2 (P2)**: Depende de US1 para integrar la operación inválida en el escenario completo.
- **US3 (P3)**: Se satisface con el diseño abstracto y el punto de asociación construidos para US1; sumar una acción nueva queda fuera de esta implementación y no requiere una clase SMS.

### Oportunidades de paralelismo

- Fase 2: T002, T003 y T004 modifican archivos distintos.
- US1: T005, T006 y T007 modifican archivos distintos; T008 integra esos componentes después.
- US2: T009 depende de la integración de US1 y no tiene tareas paralelas en su fase.
- US3: No tiene cambios de código adicionales a los fundamentos y punto de asociación ya implementados.

### Ejemplos de ejecución en paralelo

**Fundamentos**:

```text
T002: src/TransactionStatus.java
T003: src/Subject.java
T004: src/TransactionObserver.java
```

**Historia de usuario 1** (después de completar la Fase 2):

```text
T005: src/TransactionSubject.java
T006: src/EmailNotificationObserver.java
T007: src/TransactionLogObserver.java
```

`T008` integra los resultados anteriores en `src/Main.java`.

---

## Estrategia de implementación

1. Crear la estructura fuente y completar las abstracciones comunes.
2. Entregar primero US1 como MVP, implementando transacción, observadores y operaciones válidas.
3. Agregar US2 para el manejo observable del intento inválido y el orden exacto del escenario final.
4. Considerar US3 satisfecho por el despacho polimórfico y el auxiliar de asociación; no implementar SMS.
5. Al completar el código, seguir el criterio del plan y ejecutar desde la raíz: `javac -d out src/*.java` y `java -cp out Main`. Esta comprobación manual no se lista como tarea de test.

## Resumen de tareas

- **Total**: 9 tareas.
- **Setup**: 1.
- **Fundamentos**: 3.
- **US1**: 4.
- **US2**: 1.
- **US3**: 0 tareas independientes; capacidad cubierta por T003, T004 y T008.
- **Cierre transversal**: 0.
