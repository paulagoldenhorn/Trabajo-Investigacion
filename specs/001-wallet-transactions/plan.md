# Plan de implementación: Billetera y eventos de transacción

**Rama**: `observer` | **Fecha**: 2026-12-29 | **Especificación**: [spec.md](./spec.md)

**Entrada**: Funcionalidad descrita en `specs/001-wallet-transactions/spec.md` y decisiones técnicas aportadas para esta fase.

## Resumen

Implementar el ciclo de vida de transacciones y la notificación de eventos con el patrón Observer obligatorio. Cada transacción concreta permite únicamente el registro inicial en pendiente y una transición a un estado final; ante eventos válidos notifica, en orden, a los observadores de email y log. El programa de consola ejecuta el escenario especificado, muestra los rechazos de transición y continúa.

## Contexto técnico

**Lenguaje/versión**: Java 17 o superior, sin declaración `package`.

**Dependencias principales**: Solo el JDK; `java.math.BigDecimal` para montos.

**Almacenamiento**: En memoria durante la ejecución; no hay persistencia.

**Verificación**: Compilación con `javac` y ejecución de `Main` desde la raíz. No se agregan pruebas automatizadas.

**Plataforma objetivo**: Entorno con JDK 17 o superior y consola.

**Tipo de proyecto**: Aplicación de consola autónoma.

**Metas de rendimiento**: No aplican a una demostración secuencial con tres transacciones de ejemplo.

**Restricciones**: Sin dependencias externas, herramientas de build, paquetes, servicios de email/log reales, almacenamiento en archivos ni clases de servicio adicionales. Los estados de dominio se representan con `TransactionStatus`; las transiciones inválidas no actualizan estado ni notifican. Cada clase incluye un comentario breve en español sobre su rol en el patrón.

**Escala/alcance**: Tres transacciones de ejemplo y dos observadores iniciales; el diseño permite sumar una acción nueva extendiendo `TransactionObserver` y asociándola en el método auxiliar de `Main`.

## Revisión de constitución

- **Simplicidad primero y anti-sobrediseño**: Cumple. Solo se crearán las siete clases solicitadas y no se agregarán abstracciones auxiliares.
- **Alcance**: Cumple. La interacción es por consola y los sistemas externos son simulados; no hay API, UI ni base de datos.
- **Un patrón protagonista**: Cumple. `Subject`/`TransactionSubject` y `TransactionObserver`/observadores concretos implementan exclusivamente Observer.
- **Lenguaje y herramientas**: Cumple. Java 17+, JDK estándar, compilación directa, nombres de código en inglés y comentarios/documentación en español.
- **Sin tests automatizados**: Cumple. La verificación final compila y ejecuta el programa.
- **Manejo de errores**: Cumple. Las reglas de dominio lanzan `IllegalStateException`; solo `Main` captura específicamente esa excepción al intentar cambiar estados, informa sin stack trace y continúa.
- **Roles visibles y demostración observable**: Cumple. Los comentarios de rol y la salida de consola hacen visible el patrón y el escenario.

**Resultado de la puerta inicial**: aprobada; no hay excepciones a la constitución ni aclaraciones pendientes.

## Estructura del proyecto

### Documentación de esta funcionalidad

```text
specs/001-wallet-transactions/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
└── contracts/
    └── console-output.md
```

### Código fuente

```text
src/
├── Main.java
├── Subject.java
├── TransactionSubject.java
├── TransactionStatus.java
├── TransactionObserver.java
├── EmailNotificationObserver.java
└── TransactionLogObserver.java
```

**Decisión de estructura**: Aplicación Java de consola de un único directorio fuente. Todos los archivos permanecen en el paquete sin nombre, según lo requerido. La compilación de verificación coloca las clases en `out/`, directorio ya ignorado por Git.

## Responsabilidades del diseño

- **`TransactionStatus`**: Enum con `PENDING`, `CONFIRMED`, `REJECTED` y `EXPIRED`; cada valor ofrece su etiqueta en español para la salida.
- **`Subject`**: Clase abstracta que solo conoce `TransactionObserver`, conserva la lista de observadores y define `public void attach(TransactionObserver observer)` y `protected void notifyObservers()`. La notificación llama a `update()` en orden de asociación.
- **`TransactionSubject`**: Sujeto concreto con identificador, email, `BigDecimal` y estado actual. `register()` establece `PENDING` una sola vez. `changeStatus(TransactionStatus newStatus)` valida primero el ciclo de vida y solo admite una transición desde `PENDING` a un estado final; después de validar actualiza el estado y notifica. Las operaciones inválidas lanzan `IllegalStateException` con identificador y motivo, sin modificar ni notificar. Incluye los getters requeridos por los observadores.
- **`TransactionObserver`**: Clase abstracta que conserva una referencia a su `TransactionSubject`, el último `observerState` (nulo antes de recibir el primer evento) y declara `abstract void update()`. Los observadores consultan el sujeto al actualizarse.
- **`EmailNotificationObserver`**: Observador concreto que simula cada email con el prefijo `[EMAIL]`; informa identificador, email del usuario, monto y estado actual, y actualiza `observerState`.
- **`TransactionLogObserver`**: Observador concreto que simula cada registro con el prefijo `[LOG]`; si el estado previo del observador es nulo registra creación en pendiente, y en los eventos siguientes registra estado anterior y nuevo. Actualiza `observerState`.
- **`Main`**: Crea cada sujeto y sus dos observadores desde un único método auxiliar, asociando email antes que log. Registra cada transacción y realiza el escenario exacto de la especificación. Un auxiliar de cambio de estado captura solo `IllegalStateException`, muestra el mensaje sin stack trace y permite continuar; no hay otros bloques `try/catch`.

## Puerta de constitución posterior al diseño

- El modelo mantiene un único patrón protagonista, Observer; no se introducen patrones colaboradores.
- Los contratos describen la salida observable, no agregan APIs ni integraciones.
- El modelo no agrega persistencia, validación de datos ni mecanismos de concurrencia excluidos del alcance.
- La guía de ejecución usa solo `javac` y `java`; no agrega dependencias ni pruebas automatizadas.
- Cada una de las siete clases tiene un rol explícito; sumar una acción requiere solo una clase que extienda `TransactionObserver` y asociarla en el método auxiliar de `Main`.

**Resultado de la puerta posterior al diseño**: aprobada.
