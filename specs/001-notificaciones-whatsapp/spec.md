# Feature Specification: Notificaciones multicanal de paquetes

**Feature Branch**: `001-notificaciones-whatsapp`

**Created**: `2026-12-22`

**Status**: Draft

**Input**: Incorporar el envío por WhatsApp del estado de paquetes a un módulo existente de notificaciones por email, con soporte para agregar canales sin modificar la lógica central ni los canales actuales.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Continuar recibiendo información por email (Priority: P1)

Como cliente, quiero seguir recibiendo por email mi nombre, el código de mi paquete y su estado para no perder el funcionamiento actual de las notificaciones.

**Why this priority**: El email es el canal existente y debe conservarse sin cambios mientras se incorpora WhatsApp.

**Independent Test**: Ejecutar el escenario de Pablo y verificar que el canal de email recibe el nombre, el código del paquete y el estado; también puede probarse con un destinatario cuyo email falle para verificar el manejo aislado del error.

**Acceptance Scenarios**:

1. **Given** un cliente con email válido y datos de paquete, **When** se ejecuta la notificación, **Then** el email recibe el nombre del cliente, el código del paquete y el estado.
2. **Given** un cliente cuyo email no puede entregarse, **When** falla ese envío, **Then** el programa muestra un mensaje claro con el cliente, el canal email y el motivo, y continúa con WhatsApp y el siguiente cliente.

---

### User Story 2 - Recibir el estado del paquete por WhatsApp (Priority: P1)

Como cliente, quiero recibir por WhatsApp la misma información que recibo por email para seguir el estado de mi paquete desde ese canal.

**Why this priority**: Es la nueva capacidad principal solicitada.

**Independent Test**: Ejecutar el escenario de Pablo y comparar la información mostrada por email y WhatsApp; ejecutar el escenario de Catalina para verificar que un número inválido produce un error claro.

**Acceptance Scenarios**:

1. **Given** un cliente con un número de WhatsApp válido y datos de paquete, **When** se ejecuta la notificación, **Then** WhatsApp recibe el nombre del cliente, el código del paquete y el estado.
2. **Given** un cliente cuyo número tiene menos de diez dígitos, **When** se intenta el envío por WhatsApp, **Then** el programa muestra un mensaje claro con el cliente, el canal WhatsApp y el motivo, sin detener los demás envíos.

---

### User Story 3 - Incorporar canales nuevos sin alterar canales existentes (Priority: P2)

Como persona desarrolladora que mantiene el módulo, quiero incorporar un canal nuevo sin modificar la lógica de notificación, los canales existentes ni la interfaz del proveedor externo.

**Why this priority**: Permite que el diseño crezca hacia otros canales, como SMS, sin aumentar el costo de mantenimiento.

**Independent Test**: Agregar un canal de demostración nuevo y registrarlo junto a email y WhatsApp; verificar que el flujo central sigue enviando a todos los canales y que email, WhatsApp y sus proveedores no requieren cambios.

**Acceptance Scenarios**:

1. **Given** un canal adicional implementado por separado, **When** se registra en el programa principal, **Then** el canal participa en las notificaciones sin modificar la lógica central ni los canales existentes.
2. **Given** el canal adicional no pertenece a la interfaz del proveedor existente, **When** se realiza el envío, **Then** solo el adaptador nuevo traduce los datos y resultados del canal sin modificar proveedores ya existentes.

---

### User Story 4 - Ejecutar un ejemplo resiliente por consola (Priority: P2)

Como persona que ejecuta el ejemplo, quiero ver por consola qué envíos se realizaron y entender claramente cuándo uno falla para comprobar el funcionamiento completo sin interrupciones.

**Why this priority**: La salida observable es la interfaz principal de esta demostración y debe distinguir resultados exitosos y fallidos.

**Independent Test**: Ejecutar el programa completo con los tres clientes definidos y revisar que se procesen los seis intentos en el orden correcto y que los fallos no interrumpan el flujo.

**Acceptance Scenarios**:

1. **Given** Pablo, Bautista y Catalina configurados en ese orden, **When** se ejecuta el programa, **Then** cada cliente recibe primero el intento por email y después el intento por WhatsApp.
2. **Given** un envío fallido, **When** ocurre el fallo, **Then** la consola identifica al cliente, el canal y el motivo, y el siguiente envío se realiza.

### Edge Cases

- El email de Bautista es inválido y el intento por ese canal debe fallar sin impedir su intento por WhatsApp.
- El número de WhatsApp de Catalina tiene cinco dígitos y debe producir un código de error de validación, no una excepción.
- Si un canal falla, el siguiente canal del mismo cliente y el siguiente cliente deben continuar procesándose.
- Un canal nuevo puede retornar o registrar distintos resultados internos, pero no debe cambiar el flujo ni la presentación de los errores de los canales existentes.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: El sistema debe enviar a cada cliente el nombre del cliente, el código del paquete y el estado mediante el canal de email.
- **FR-002**: El sistema debe enviar la misma información de nombre, código de paquete y estado mediante WhatsApp.
- **FR-003**: El programa principal debe procesar los clientes en este orden: Pablo, Bautista y Catalina.
- **FR-004**: Para cada cliente, el sistema debe intentar primero el envío por email y luego el envío por WhatsApp.
- **FR-005**: Cuando email falle, el sistema debe informar por consola el cliente, el canal y el motivo, y continuar con el envío por WhatsApp.
- **FR-006**: Cuando WhatsApp falle, el sistema debe informar por consola el cliente, el canal y el motivo, y continuar con el siguiente cliente.
- **FR-007**: El proveedor simulado de WhatsApp debe recibir el teléfono como número y mostrar por consola los datos que recibe.
- **FR-008**: El proveedor simulado de WhatsApp debe devolver un resultado de error en lugar de interrumpir el flujo cuando el teléfono tenga menos de diez dígitos.
- **FR-009**: El módulo debe permitir registrar canales adicionales sin exigir cambios en la lógica central de notificación ni en los canales ya registrados.
- **FR-010**: Incorporar un canal adicional no debe requerir cambios en el código del proveedor de otro canal.
- **FR-011**: El envío por email debe conservar el comportamiento existente al ejecutar el ejemplo.
- **FR-012**: La consola debe mostrar de forma visible los datos enviados por cada canal exitoso y los fallos ocurridos.

### Key Entities *(include if feature involves data)*

- **Cliente**: Persona destinataria de la notificación; tiene nombre, email y teléfono.
- **Paquete**: Entidad asociada al cliente; tiene código y estado de envío.
- **Mensaje de notificación**: Información común que contiene el nombre del cliente, el código del paquete y el estado.
- **Resultado de envío**: Resultado observable de un intento; indica éxito o error y su motivo.
- **Canal de notificación**: Medio por el cual se entrega el mensaje; puede aumentar sin modificar la lógica central.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: Al ejecutar el ejemplo, Pablo observa evidencia visible de que el mismo mensaje fue entregado a ambos canales.
- **SC-002**: El 100 % de los fallos preconfigurados —email de Bautista y WhatsApp de Catalina— produce una línea clara en consola con cliente, canal y motivo.
- **SC-003**: Después de cualquier fallo preconfigurado, el programa procesa el cliente o envío restante sin detenerse.
- **SC-004**: El escenario completo conserva el orden definido y presenta exactamente seis intentos: tres clientes por email y tres por WhatsApp.
- **SC-005**: Para una incorporación futura, registrar un canal nuevo requiere únicamente agregar su implementación y registrarla en el programa principal, sin modificar ni la lógica central ni los canales existentes.

## Assumptions

- La aplicación se demuestra con un programa ejecutable y salida por consola; no existen interfaces gráficas ni servicios web.
- El email conservará su comportamiento actual y solo se observará su éxito o fallo desde el ejemplo.
- El email de Bautista, `bauti.gmail.com`, se considera inválido para provocar el fallo definido.
- Un número de WhatsApp con menos de diez dígitos se considera inválido; el número de cinco dígitos de Catalina activa el error simulado.
- Los proveedores externos reales están fuera de alcance y WhatsApp se representa mediante una simulación local.
- No se exige persistencia, autenticación, credenciales, reintentos, colas ni pruebas automatizadas.
