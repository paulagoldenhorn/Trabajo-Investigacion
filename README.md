# Patrón *Adapter*
![Static Badge](https://img.shields.io/badge/Categor%C3%ADa-Estructurales-238716)

## 1. Descripción del caso de uso

**Problema:** Un e-commerce cuenta con un módulo que notifica a sus clientes el estado del envío de sus paquetes. Actualmente, las notificaciones se envían por email, pero se desea sumar notificaciones por WhatsApp mediante un proveedor externo cuya interfaz es incompatible con la de la aplicación. Se busca incorporar el nuevo canal sin modificar la lógica de notificación existente ni el código del proveedor. El diseño también debe permitir agregar otros canales en el futuro, como SMS.

**Solución:** Con el patrón `Adapter`, la interfaz actual de notificaciones es el objetivo y el proveedor de WhatsApp es el adaptable. El adaptador de WhatsApp, entonces, implementa la interfaz objetivo y traduce cada solicitud al formato del proveedor, de modo que la aplicación puede usarlo sin modificar ninguno de los dos.

**Supuestos:** La aplicación ya cuenta con un módulo de notificaciones por email, compuesto por una interfaz de notificación, una clase que la implementa para enviar notificaciones por email y un servicio de envíos, que arma el mensaje y actúa como cliente de la interfaz:

**`src/Customer.java`**
```java
// Dato de apoyo: representa al cliente que recibe las notificaciones.
public record Customer(String name, String email, String phone) {}
```
**`src/Notifier.java`**
```java
// Target: interfaz que la aplicación usa para enviar notificaciones.
public interface Notifier {
    void send(Customer customer, String message);
}
```
**`src/EmailNotifier.java`**
```java
// Canal existente: implementa Notifier y envía por email (simulado por consola).
public class EmailNotifier implements Notifier {
    @Override
    public void send(Customer customer, String message) {
        if (!customer.email().contains("@")) {
            throw new IllegalArgumentException("Dirección de email inválida: " + customer.email());
        }
        System.out.println("[EMAIL] Para: " + customer.email() + " | " + message);
    }
}
```
**`src/ShippingService.java`**
```java
// Client: arma el mensaje y lo envía a través de Notifier, sin conocer el canal.
public class ShippingService {
    public void notifyStatus(Notifier notifier, Customer customer, String packageCode, String status) {
        notifier.send(customer, "Hola " + customer.name() + ", tu paquete " + packageCode + " está: " + status);
    }
}
```
**`src/Main.java`**
```java
// Programa principal: ejecuta la demostración y es el único lugar donde se capturan excepciones.
public class Main {
    public static void main(String[] args) {
        notifyCustomer(new Customer("Pablo", "pablo@hotmail.com", "5491155550001"), "PK-001", "En camino");
        notifyCustomer(new Customer("Bautista", "bauti.gmail.com", "5491155550002"), "PK-002", "Preparando");
        notifyCustomer(new Customer("Catalina", "cata@outlook.com", "12345"), "PK-003", "Entregado");
    }

    private static void notifyCustomer(Customer customer, String packageCode, String status) {
        try {
            new ShippingService().notifyStatus(new EmailNotifier(), customer, packageCode, status);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + customer.name() + " por email: " + e.getMessage());
        }
    }
}
```

## 2. Registro de ejecución

| Fase SDD | Modelo de lenguaje | Tiempo de ejecución | Créditos consumidos
| :--- | :--- | :--- | :--- |
| **Specify** | Copilot Fusion (mai-code-2-flash) | 01m 38s | 1,3 
| **Plan** | Copilot Fusion (mai-code-2-flash) | 01m 00s | 0,8 
| **Tasks** | Copilot Fusion (mai-code-2-flash) | 01m 05s | 1,3 
| **Implement** | Copilot Fusion (mai-code-2-flash) | 01m 08s | 2,0 
| **Total** | - | **04m 51s** | **5,4**

### Prompt `Specify`

```text
/speckit-specify Quiero sumar a un módulo de notificaciones de un e-commerce el envío por WhatsApp del estado de los paquetes. Actualmente, las notificaciones se envían por email, y el proveedor externo de WhatsApp tiene una interfaz incompatible con la de la aplicación.

Se espera que en el futuro se agreguen más canales (por ejemplo SMS), por lo que agregar un canal nuevo no debe obligar a modificar la lógica de notificación ni los canales existentes.

Usuarios:
- Persona que ejecuta el programa de ejemplo: quiere ver por consola qué se envió por cada canal.
- Persona desarrolladora que mantiene el módulo: quiere poder sumar nuevos canales.

Historias de usuario:
1. Como cliente, quiero seguir recibiendo por email mi nombre, el código de mi paquete y su estado.
2. Como cliente, quiero recibir esa misma información por WhatsApp.
3. Como persona desarrolladora que mantiene el módulo, quiero incorporar un canal nuevo sin modificar la lógica de notificación, los canales existentes ni el código del proveedor.
4. Como persona que ejecuta el ejemplo, quiero recibir un mensaje claro si un envío falla, y que los demás envíos se realicen igual.

Contexto: el proyecto ya cuenta con el envío por email funcionando, cuyo comportamiento no debe cambiar. El proveedor de WhatsApp todavía no existe en el proyecto y se simula: muestra por consola los datos que recibe, recibe el teléfono como número y devuelve un código de error, en lugar de una excepción, si tiene menos de 10 dígitos.

El programa principal notifica en este orden, a cada cliente primero por email y después por WhatsApp:
- Pablo, pablo@hotmail.com, 5491155550001, paquete PK-001, "En camino" (ambos envíos funcionan).
- Bautista, bauti.gmail.com, 5491155550002, paquete PK-002, "Preparando" (falla el email).
- Catalina, cata@outlook.com, 12345, paquete PK-003, "Entregado" (falla el WhatsApp).

Si un envío falla, muestra un mensaje claro que indica el cliente, el canal y el motivo, y continúa con el siguiente sin interrumpirse.

Fuera de alcance: endpoints, APIs, interfaz gráfica, bases de datos, envío real, credenciales, reintentos, colas, tests automatizados.

Criterios de éxito:
- Al ejecutar el programa se ve que ambos canales reciben el mismo mensaje.
- Un envío fallido produce un mensaje claro y el programa no se rompe.
- El envío por email funciona igual que antes.
- Sumar un canal requiere solo agregar código nuevo para ese canal y registrarlo en el programa principal.

No dejes marcas [NEEDS CLARIFICATION]: si algo no está definido, asume la opción más simple y documenta la suposición.
```

### Prompt `Plan`

```text
/speckit-plan Antes de planificar, lee el código existente en src/. Stack técnico: Java 17+, sin paquetes (sin declaración package), sin dependencias externas ni herramientas de build. Se compila con "javac -d out src/*.java" y se ejecuta con "java -cp out Main" desde la raíz del proyecto.

Patrón de diseño obligatorio: Adapter (adaptador de objetos, por composición). Roles:
- Target (interfaz existente): Notifier, con el método "void send(Customer customer, String message)".
- Client (existente): ShippingService, que arma el mensaje y solo conoce Notifier.
- Canal existente: EmailNotifier, que ya implementa Notifier y no necesita adapter.
- Adaptee (nuevo): WhatsAppSdk, simula la librería externa con "int sendTemplate(long phone, String templateId, Map<String, String> params)". Devuelve 400 si el teléfono tiene menos de 10 dígitos; si no, imprime los datos y devuelve 200.
- Adapter (nuevo): WhatsAppAdapter, implementa Notifier, recibe un WhatsAppSdk, convierte el teléfono de String a long, arma los parámetros de la plantilla y, si el código no es 200, lanza IllegalStateException con el código. No captura excepciones. La plantilla se llama "package_status" y recibe un único parámetro "message" con el texto de la notificación.
- Programa principal (existente): Main, que suma el envío por WhatsApp después del email. Sigue siendo el único lugar con try/catch: captura de forma específica IllegalArgumentException e IllegalStateException, muestra cliente, canal y motivo, y continúa con el siguiente envío. Cada canal se envía dentro de su propio try/catch, de modo que el fallo de uno no impida el envío por el otro.

Estructura de archivos:
- Sin cambios: src/Customer.java, src/Notifier.java, src/EmailNotifier.java, src/ShippingService.java
- Modificado: src/Main.java
- Nuevos: src/WhatsAppSdk.java, src/WhatsAppAdapter.java

Para agregar un canal nuevo solo debe hacer falta una clase que implemente Notifier (un adapter, si su proveedor es incompatible) y su registro en Main.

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
* [X]	**Polimorfismo:** el cliente invoca siempre la operación de la interfaz objetivo, sin condicionales por tipo de servicio. Cada implementación de la interfaz, sea una clase ya compatible o un adaptador, resuelve la operación a su manera (en este caso, el notificador por email y el adaptador de WhatsApp resuelven el envío de la notificación).
* [X]	**Contrato y encapsulación:** existe una interfaz objetivo común con la operación principal (en este caso, el envío de la notificación), y toda la traducción hacia el adaptable queda encapsulada en el adaptador, sin modificar al adaptable (como la conversión del teléfono a número, el armado de los parámetros de la plantilla y la conversión del código de error en excepción).
* [X]	**Acoplamiento a la abstracción:** el cliente solo referencia la interfaz objetivo (nunca adaptadores ni adaptables), el adaptable es utilizado únicamente por su adaptador, y la creación y composición de los objetos se realizan en el programa principal.
* [X]	**Extensibilidad:** incorporar un nuevo servicio con interfaz incompatible requiere crear un adaptador que implemente la interfaz objetivo y registrarlo en el programa principal, sin alterar el cliente, la interfaz objetivo, las implementaciones y adaptadores existentes, ni los adaptables.
* [X]	**Comportamiento esperado:** la ejecución del programa principal produce el resultado esperado para los casos válidos y maneja de forma controlada y legible los casos inválidos, continuando siempre con el siguiente envío (en este caso, salida coherente por email y WhatsApp para el escenario correcto, mensaje claro por email inválido y mensaje claro por teléfono rechazado por WhatsApp).


## 4. Salida por consola
Resultado de ejecutar `java -cp out Main`:
```bash
[EMAIL] Para: pablo@hotmail.com | Hola Pablo, tu paquete PK-001 está: En camino
[WHATSAPP] Teléfono: 5491155550001 | Plantilla: package_status | Parámetros: {message=Hola Pablo, tu paquete PK-001 está: En camino}
[ERROR] Bautista por canal email: Dirección de email inválida: bauti.gmail.com
[WHATSAPP] Teléfono: 5491155550002 | Plantilla: package_status | Parámetros: {message=Hola Bautista, tu paquete PK-002 está: Preparando}
[EMAIL] Para: cata@outlook.com | Hola Catalina, tu paquete PK-003 está: Entregado
[ERROR] Catalina por canal WhatsApp: Código de error del proveedor: 400
```

## 5. Diagrama UML

![Diagrama UML Adapter](./docs/uml-adapter.png)

## 6. Desviaciones respecto de lo pedido
* El comentario del rol del adaptador tiene la dirección invertida. En  `WhatsAppAdapter`, el comentario dice *"convierte la interfaz Notifier a la interfaz del WhatsAppSdk"*, pero el adaptador hace lo contrario, adapta la interfaz del `WhatsAppSdk` a `Notifier`. El comentario correcto es  *"Adapter: adapta la interfaz del WhatsAppSdk a la interfaz Notifier"*. Aunque no afecta al funcionamiento, describe mal el rol del patrón.
* El mensaje de error del email fue modificado. En el `catch` de `Main`, el mensaje decía *"por email: "* y ahora dice *"por canal email: "*. Uno de los criterios de éxito de la especificación indica que el envío por email debe funcionar igual que antes, por lo que ahora la salida ya no es idéntica a la del código base. La desviación no afecta al comportamiento, pero incumple ese criterio.
