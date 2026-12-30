# Patrón *Observer*
![Static Badge](https://img.shields.io/badge/Categor%C3%ADa-Comportamiento-orange) 

## 1. Descripción del caso de uso

**Problema:** Considerar un sistema de billeteras virtuales donde, cuando se crea una transacción y se registra como "pendiente", se debe notificar al usuario por email y registrar el evento en un log. Cuando la transacción cambie de estado (por ejemplo, a "confirmada", "rechazada" o “expirada”), se debe notificar nuevamente por email y registrar en el log el paso del estado anterior al nuevo. En el futuro podrían agregarse otras acciones, como notificar los cambios de estado por SMS, por lo que estas no deben estar fuertemente acopladas a la transacción.

**Solución:** Aplicando el patrón `Observer`, la transacción es el sujeto concreto y hereda de la clase abstracta del sujeto, mientras que el notificador por email y el registrador de eventos son los observadores concretos, que heredan de la clase abstracta del observador. Estos últimos mantienen una referencia a la transacción y almacenan su último estado conocido, que actualizan al ser notificados.

## 2. Registro de ejecución

| Fase SDD | Modelo de lenguaje | Tiempo de ejecución | Créditos consumidos
| :--- | :--- | :--- | :--- |
| **Specify** | Copilot Fusion (gpt-6-luna) | 00m 46s | 1,3 
| **Plan** | Copilot Fusion (gpt-6-luna) | 01m 21s | 1,7 
| **Tasks** | Copilot Fusion (gpt-6-luna) | 01m 50s | 1,8 
| **Implement** | Copilot Fusion (mai-code-2-flash) | 01m 11s | 1,3 
| **Total** | - | **05m 08s** | **6,1**

### Prompt `Specify`

```text
/speckit-specify Quiero un módulo de billetera virtual que permita registrar transacciones y cambiar su estado, notificando al usuario y dejando registro de cada evento.

Estados soportados: pendiente, confirmada, rechazada y expirada. Acciones soportadas inicialmente ante cada evento: notificación por email y registro en un log. Se espera que en el futuro se agreguen más acciones (por ejemplo, notificación por SMS), por lo que agregar una acción nueva no debe obligar a modificar la lógica de la transacción ni las acciones existentes.

Usuarios:
- Persona que ejecuta el programa de ejemplo: quiere ver por consola qué ocurre cuando una transacción se crea y cambia de estado.
- Persona desarrolladora que mantiene el módulo: quiere poder sumar nuevas acciones ante los eventos de una transacción.

Historias de usuario:
1. Como persona que ejecuta el ejemplo, quiero que al crear una transacción quede en estado pendiente, se notifique al usuario por email y se registre el evento en el log.
2. Como persona que ejecuta el ejemplo, quiero que cuando una transacción pendiente pase a confirmada, rechazada o expirada, se notifique nuevamente al usuario por email.
3. Como persona que ejecuta el ejemplo, quiero que cada cambio de estado quede registrado en el log con el estado anterior y el nuevo.
4. Como persona desarrolladora que mantiene el módulo, quiero poder sumar una nueva acción sin tocar el código de la transacción ni de las acciones ya existentes.
5. Como persona que ejecuta el ejemplo, quiero recibir un mensaje claro si intento un cambio de estado no permitido.

Contexto: el envío de email y el log son sistemas externos simulados, cuya actividad se ve por consola y se distingue claramente. Cada transacción tiene un identificador, el email del usuario y un monto. Solo se permite pasar de pendiente a confirmada, rechazada o expirada; estos tres estados son finales. Un cambio no permitido no modifica la transacción, no envía emails y no registra eventos en el log. Cada transacción se registra una sola vez; las acciones simuladas no fallan. Cada mensaje de email y de log incluye el identificador de la transacción, y el de email incluye además el email del usuario y el monto. Ante cada evento se muestra primero el email y después el log.

El programa principal ejecuta en este orden, con datos de ejemplo definidos en el propio programa:
1. Crea la transacción TX-001 y la confirma.
2. Crea la transacción TX-002 y la rechaza.
3. Intenta expirar TX-001, que ya está confirmada.
4. Crea la transacción TX-003 y la expira.

Para cada operación muestra por consola qué se está haciendo y la evidencia de las acciones ejecutadas. Si el cambio de estado no está permitido, muestra un mensaje claro que indica la transacción y el motivo, y continúa con la siguiente operación sin interrumpirse.

Fuera de alcance: endpoints, APIs, interfaz gráfica, base de datos, envío real de emails, escritura del log en archivos, implementación de SMS, movimientos de saldo, expiración automática por tiempo, validación de los datos de la transacción, concurrencia, reintentos ante fallas de las acciones, tests automatizados.

Criterios de éxito:
- Al crear cada transacción se ven en consola un email y un registro de log que indican que está pendiente.
- Cada cambio de estado permitido produce un email con el estado nuevo y un registro de log con el estado anterior y el nuevo.
- Un cambio de estado no permitido produce un mensaje claro que indica la transacción y el motivo, y el programa no se rompe.
- Sumar una acción nueva requiere solo agregar código para esa acción e incorporarla en el programa principal, sin cambiar la transacción ni las acciones existentes.

No dejes marcas [NEEDS CLARIFICATION]: si algo no está definido, asume la opción más simple y documenta la suposición.
```

### Prompt `Plan`

```text
/speckit-plan Stack técnico: Java 17+, sin paquetes (sin declaración package), sin dependencias externas ni herramientas de build. Se compila con javac y se ejecuta con java desde la raíz del proyecto. Montos con java.math.BigDecimal.

Patrón de diseño obligatorio: Observer. Roles:
- Estado: TransactionStatus (enum): PENDING, CONFIRMED, REJECTED, EXPIRED, cada uno con su nombre en español para mostrar por consola.
- Subject (clase abstracta): Subject, con una lista de TransactionObserver y los métodos "public void attach(TransactionObserver observer)" y "protected void notifyObservers()", que llama a update() en cada observador en el orden en que fueron asociados. Solo conoce la clase abstracta TransactionObserver.
- Subject concreto: TransactionSubject extends Subject, con id, email del usuario, monto y estado actual. Métodos: "void register()" (establece PENDING y notifica), "void changeStatus(TransactionStatus newStatus)" (actualiza el estado y notifica) y los getters necesarios. register() solo se permite una vez y changeStatus() solo desde PENDING hacia CONFIRMED, REJECTED o EXPIRED; en otro caso lanzan IllegalStateException sin modificar el estado ni notificar, con un mensaje que incluya el id y el motivo. Si changeStatus() se llama antes de register(), lanza IllegalStateException indicando que la transacción no fue registrada, sin usar el estado nulo para armar el mensaje. No captura excepciones.
- Observer (clase abstracta): TransactionObserver, con una referencia a la TransactionSubject observada, un atributo "observerState" con el último estado conocido (null antes del registro) y un método "abstract void update()". Cada observador consulta el estado al Subject (modelo pull).
- Observadores concretos, cada uno en su propio archivo: EmailNotificationObserver (simula el envío de un email al usuario informando el estado actual) y TransactionLogObserver (simula el log: si observerState es null registra la creación en pendiente; si no, registra el estado anterior y el nuevo). Ambos actualizan observerState en cada update(), imprimen por consola con los prefijos [EMAIL] y [LOG] y no capturan excepciones. Todos los mensajes incluyen el id de la transacción; el de email incluye además el email del usuario y el monto. Ellos mismos son la simulación de los sistemas externos: no se crean clases de servicio adicionales.
- Cliente: Main, que crea cada TransactionSubject, le asocia con attach una instancia propia de cada observador (porque cada observador guarda el estado de una sola transacción), la registra y ejecuta el escenario de la spec en el orden indicado. La creación y asociación de observadores se hace en un único método auxiliar. Es el único lugar con try/catch: en un método auxiliar para cambiar el estado captura específicamente IllegalStateException, muestra el mensaje y continúa con la siguiente operación, sin stack trace. Antes de cada operación imprime qué se está haciendo. Asocia primero EmailNotificationObserver y después TransactionLogObserver.

Estructura de archivos:
- src/Main.java, src/Subject.java, src/TransactionSubject.java, src/TransactionStatus.java, src/TransactionObserver.java, src/EmailNotificationObserver.java, src/TransactionLogObserver.java

Cada clase lleva un comentario breve en español que indica su rol en el patrón.

Para agregar una acción nueva (por ejemplo, SMS) solo debe hacer falta una clase nueva que extienda TransactionObserver y una línea de attach en el método auxiliar de Main.

Al finalizar la implementación, compilar y ejecutar Main para comprobar que funciona.
```

### Prompt `Tasks`

```text
/speckit-tasks Generá la lista de tareas para implementar el plan completo. No incluyas tareas de tests ni de documentación externa (README, guías); los comentarios en el código sí se incluyen, según la constitution.
```

### Prompt `Implement`
```text
/speckit-implement Implementá todas las tareas de tasks.md.
```

## 3. Puntos de verificación 
Se verificó que el código generado cumpla con los siguientes criterios:
* [X]	**Polimorfismo:** el sujeto no contiene condicionales por tipo para decidir cómo reaccionar ante un evento; notifica de manera uniforme a todos los observadores registrados y cada uno resuelve su propia reacción (en este caso, enviar un email o registrar en el log).
* [X]	**Contrato y encapsulación:** existen una abstracción de sujeto, que administra y notifica a los observadores, y una abstracción de observador con la operación común de actualización. Cada observador concreto se encapsula en su propia clase, y el estado del sujeto concreto solo cambia mediante operaciones que validan la transición antes de notificar.
* [X]	**Acoplamiento a la abstracción:** el sujeto solo referencia la abstracción de observador (nunca clases concretas), y la creación y asociación de los observadores se realizan en el cliente. Cada observador concreto referencia al sujeto concreto para consultar su estado y conserva el último conocido.
* [X]	**Extensibilidad:** agregar una nueva reacción (en este caso, una notificación por SMS) requiere crear una nueva clase de observador concreto y asociarla en el cliente, sin alterar el sujeto ni los observadores existentes.
* [X]	**Comportamiento esperado:** la ejecución del cliente produce el resultado esperado para los casos válidos y maneja de forma controlada y legible los casos inválidos (en este caso, un email y un registro de log ante cada creación y cada cambio de estado permitido, con el estado anterior y el nuevo en el log de los cambios; y un mensaje claro, sin notificaciones, al intentar expirar una transacción ya confirmada).

## 4. Salida por consola
Resultado de ejecutar `java -cp out Main`:
```text
Crear TX-001
[EMAIL] TX-001 | ana@example.com | 1250.00 | pendiente
[LOG] TX-001 | creación | estado: pendiente
Confirmar TX-001
[EMAIL] TX-001 | ana@example.com | 1250.00 | confirmada
[LOG] TX-001 | estado anterior: pendiente | estado nuevo: confirmada
Crear TX-002
[EMAIL] TX-002 | bruno@example.com | 800.50 | pendiente
[LOG] TX-002 | creación | estado: pendiente
Rechazar TX-002
[EMAIL] TX-002 | bruno@example.com | 800.50 | rechazada
[LOG] TX-002 | estado anterior: pendiente | estado nuevo: rechazada
Intentar expirar TX-001
TX-001: no se puede cambiar una transacción que ya está confirmada
Crear TX-003
[EMAIL] TX-003 | carla@example.com | 99.99 | pendiente
[LOG] TX-003 | creación | estado: pendiente
Expirar TX-003
[EMAIL] TX-003 | carla@example.com | 99.99 | expirada
[LOG] TX-003 | estado anterior: pendiente | estado nuevo: expirada
```

## 5. Diagrama UML

![Diagrama UML Observer](./docs/uml-observer.png)

## 6. Desviaciones respecto de lo pedido
*	Salvo `TransactionSubject`, los comentarios no identifican claramente el rol de cada clase en el patrón. Describen bien lo que hace cada una, pero no indican si es el sujeto abstracto, el observador abstracto, un observador concreto o el cliente.
*	En el *enum* `TransactionStatus`, los métodos `getLabel()` y `toString()` devuelven lo mismo. De hecho, `getLabel()` no se usa, ya que los mensajes recurren a `toString()`, por lo que es código innecesario.

