# Tasks: Notificaciones multicanal de paquetes

**Input**: Design documents from `/specs/001-notificaciones-whatsapp/`

**Prerequisites**: [plan.md](./plan.md), [spec.md](./spec.md), [research.md](./research.md), [data-model.md](./data-model.md), [contracts/whatsapp-sdk.md](./contracts/whatsapp-sdk.md)

**Tests**: No se generan tareas de tests automatizados. La verificación se realiza compilando y ejecutando el programa por consola.

**Organization**: Las tareas están agrupadas por historia de usuario para permitir implementación y validación independientes.

## Formato: `[ID] [P?] [Story] Descripción`

- **[P]**: Puede ejecutarse en paralelo con otras tareas sin compartir archivos ni dependencias pendientes.
- **[Story]**: Identifica la historia de usuario: US1, US2, US3 o US4.
- Toda tarea incluye la ruta exacta del archivo afectado.

## Phase 1: Setup

**Purpose**: Preparar la implementación y confirmar el estado existente.

- [ ] T001 Confirmar que la estructura Java existente usa el patrón requerido y conserva los archivos `src/Customer.java`, `src/Notifier.java`, `src/EmailNotifier.java` y `src/ShippingService.java` sin cambios.
- [ ] T002 [P] Crear el directorio de salida `out/` si no existe y comprobar el punto de partida compilando `javac -d out src/*.java` desde la raíz.

---

## Phase 2: Foundational

**Purpose**: Preparar los componentes compartidos necesarios antes de integrar los canales.

**CRITICAL**: Esta fase completa las interfaces existentes que mantienen compatible a cualquier canal futuro.

- [ ] T003 Revisar y, si no está presente, conservar la interfaz común `Notifier` con `void send(Customer customer, String message)` en `src/Notifier.java` sin modificar su firma.
- [ ] T004 Confirmar que `ShippingService` construye el mismo texto de notificación para cualquier canal y conserva su dependencia exclusivamente de `Notifier` en `src/ShippingService.java`.
- [ ] T005 [P] Confirmar que `Customer` expone `name`, `email` y `phone` como datos comunes para los canales en `src/Customer.java`.

**Checkpoint**: Foundation ready: `Notifier`, `Customer` y `ShippingService` están listos para registrar canales sin cambios.

---

## Phase 3: User Story 1 - Continuar recibiendo información por email (Priority: P1) 🎯 MVP

**Goal**: Conservar el envío por email existente sin alterar `EmailNotifier` ni `ShippingService`.

**Independent Test**: Ejecutar el programa y comprobar que Pablo recibe por email el nombre, el código `PK-001` y el estado `En camino`.

- [ ] T006 [US1] Mantener el comportamiento existente de `EmailNotifier`: validar que el email contiene `@`, lanzar `IllegalArgumentException` con un motivo claro si no es válido y mostrar el envío por consola en `src/EmailNotifier.java`.
- [ ] T007 [US1] Registrar el email como canal de envío dentro de su propio try/catch y conservar el orden email antes de WhatsApp en `src/Main.java`.
- [ ] T008 [US1] Agregar un breve comentario en español que identifique a `EmailNotifier` como el canal existente que implementa `Notifier` en `src/EmailNotifier.java`.

**Checkpoint**: El canal email sigue funcionando con la misma información y conserva el comportamiento actual.

---

## Phase 4: User Story 2 - Recibir el estado por WhatsApp (Priority: P1)

**Goal**: Incorporar WhatsApp mediante un Adapter que traduce `Notifier` a la interfaz incompatible de `WhatsAppSdk`.

**Independent Test**: Ejecutar el programa y comparar el mensaje de Pablo por email y WhatsApp; comprobar que el teléfono `12345` produce un código 400 y un error claro.

- [ ] T009 [US2] Crear `WhatsAppSdk` con el método `int sendTemplate(long phone, String templateId, Map<String, String> params)` y el comentario en español que lo identifica como Adaptee simulado en `src/WhatsAppSdk.java`.
- [ ] T010 [US2] Implementar en `WhatsAppSdk` la validación de teléfonos con menos de diez dígitos: devolver `400` sin lanzar una excepción y devolver `200` para teléfonos válidos en `src/WhatsAppSdk.java` (depende de T009).
- [ ] T011 [US2] Implementar en `WhatsAppSdk` la salida por consola de teléfono, plantilla y parámetros recibidos únicamente para teléfonos válidos en `src/WhatsAppSdk.java` (depende de T009).
- [ ] T012 [US2] Crear `WhatsAppAdapter` con composición de `WhatsAppSdk`, implementar `Notifier` y agregar el comentario en español que identifica su rol de Adapter en `src/WhatsAppAdapter.java` (depende de T009).
- [ ] T013 [US2] Implementar en `WhatsAppAdapter.send` la conversión de `Customer.phone` de `String` a `long`, el uso de la plantilla `package_status` y el único parámetro `message` con el texto recibido en `src/WhatsAppAdapter.java` (depende de T012).
- [ ] T014 [US2] Implementar en `WhatsAppAdapter` el lanzamiento de `IllegalStateException` con el código si `WhatsAppSdk.sendTemplate` devuelve distinto de `200`, sin capturar excepciones en `src/WhatsAppAdapter.java` (depende de T013).

**Checkpoint**: WhatsApp entrega el mismo texto para teléfonos válidos y convierte errores del SDK en excepciones estándar no capturadas por el Adapter.

---

## Phase 5: User Story 3 - Incorporar canales nuevos sin alterar canales existentes (Priority: P2)

**Goal**: Permitir sumar canales mediante una implementación de `Notifier` y su registro en `Main`, sin modificar `ShippingService` ni proveedores existentes.

**Independent Test**: Revisar que el diseño registra `EmailNotifier` y `WhatsAppAdapter` mediante `Notifier` y que agregar una tercera clase compatible no requiere modificar los canales existentes.

- [ ] T015 [US3] Instanciar el SDK y registrar `WhatsAppAdapter` como implementación de `Notifier` en `src/Main.java` sin modificar `EmailNotifier`, `Notifier` ni `WhatsAppSdk`.
- [ ] T016 [US3] Mantener que cada envío use `ShippingService.notifyStatus` con el canal correspondiente y el mismo mensaje construido una sola vez por cliente en `src/Main.java`.
- [ ] T017 [US3] Verificar por estructura que un canal nuevo pueda implementarse como `Notifier` o adapter propio y agregarse como registro separado en `src/Main.java`, sin cambios en `ShippingService`.

**Checkpoint**: Email y WhatsApp están integrados a través de la misma interfaz y el registro de nuevos canales no exige cambios en la lógica central.

---

## Phase 6: User Story 4 - Ejecutar un ejemplo resiliente por consola (Priority: P2)

**Goal**: Procesar los tres clientes en orden, con email primero y WhatsApp después, mostrando fallos claros y continuando el flujo.

**Independent Test**: Ejecutar el programa completo y verificar los clientes Pablo, Bautista y Catalina, sus seis intentos y los dos fallos preconfigurados.

- [ ] T018 [US4] Configurar en `src/Main.java` el escenario en orden Pablo, Bautista y Catalina, con los datos y estados `PK-001/En camino`, `PK-002/Preparando` y `PK-003/Entregado`.
- [ ] T019 [US4] Crear en `src/Main.java` el procesamiento por cliente que llama primero a email y luego a WhatsApp, manteniendo ambos intentos independientes.
- [ ] T020 [US4] Capturar específicamente `IllegalArgumentException` alrededor del envío por email y mostrar `cliente, canal, motivo` sin mostrar stack trace en `src/Main.java`.
- [ ] T021 [US4] Capturar específicamente `IllegalArgumentException` e `IllegalStateException` alrededor del envío por WhatsApp y mostrar `cliente, canal, motivo` sin mostrar stack trace en `src/Main.java`.
- [ ] T022 [US4] Confirmar que ningún catch detenga el siguiente canal del mismo cliente ni el siguiente cliente en `src/Main.java`.

**Checkpoint**: El ejemplo muestra éxitos y fallos por consola y continúa después de cada error.

---

## Phase 7: Polish & Cross-Cutting

**Purpose**: Verificar compilación, ejecución y coherencia final del programa.

- [ ] T023 [P] Revisar que `src/WhatsAppSdk.java` y `src/WhatsAppAdapter.java` tengan comentarios breves en español sobre sus roles Adaptee y Adapter.
- [ ] T024 [P] Revisar que no existan catch genéricos ni clases personalizadas de excepción en `src/`.
- [ ] T025 [P] Compilar el proyecto completo con `javac -d out src/*.java` desde la raíz.
- [ ] T026 Ejecutar `java -cp out Main` desde la raíz y comprobar el escenario completo por consola.

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: Sin dependencias.
- **Foundational (Phase 2)**: Depende de Setup y bloquea las historias.
- **User Stories (Phases 3-6)**: Dependen de Foundational.
- **Polish (Phase 7)**: Depende de completar todas las historias deseadas.

### User Story Dependencies

- **US1 (P1)**: Puede comenzar después de Foundational; no depende de WhatsApp.
- **US2 (P1)**: Puede comenzar después de Foundational; no modifica el canal email.
- **US3 (P2)**: Integra ambos canales en `Main`, pero debe mantener independencia de implementación.
- **US4 (P2)**: Depende de US1 y US2 para mostrar el flujo resiliente completo.

### Within Each User Story

- Las tareas US2 crean primero el SDK y luego el Adapter.
- Las tareas US4 separan el manejo de errores de email y WhatsApp.
- Cada historia termina con un checkpoint observable.

### Parallel Opportunities

- T002 puede ejecutarse junto con la revisión inicial.
- T005 puede ejecutarse junto con las tareas independientes de estructura.
- T009 debe completarse antes de T010 y T011 dentro de `src/WhatsAppSdk.java`.
- T023 y T024 pueden ejecutarse en paralelo durante la revisión final.
- T025 debe ejecutarse después de las implementaciones y puede ir precedida por T023/T024.

---

## Implementation Strategy

### MVP

1. Completar Setup y Foundational.
2. Completar US1 para demostrar la conservación del email.
3. Detener y validar el MVP con ejecución por consola.
4. Continuar con US2, US3 y US4.

### Incremental Delivery

1. Completar la base compartida.
2. Agregar y validar el canal WhatsApp.
3. Integrar ambos canales en `Main`.
4. Incorporar el manejo resiliente del escenario completo.
5. Compilar y ejecutar el programa final.
