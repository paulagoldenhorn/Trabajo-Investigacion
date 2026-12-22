# Implementation Plan: Notificaciones multicanal de paquetes

**Branch**: `001-notificaciones-whatsapp` | **Date**: `2026-12-22` | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/001-notificaciones-whatsapp/spec.md`

## Summary

Agregar WhatsApp como canal de notificaciones mediante el patrón Adapter de objetos. Se conserva `Notifier` como Target, `ShippingService` como Client y `EmailNotifier` como canal existente. `WhatsAppSdk` actúa como Adaptee incompatible y `WhatsAppAdapter` traduce la interfaz común de la aplicación a la interfaz externa simulada.

`Main` registra los canales y ejecuta email antes que WhatsApp para cada cliente. Los errores de conversión o envío se capturan únicamente en `Main`, por canal y por cliente, permitiendo que el procesamiento continúe.

## Technical Context

**Language/Version**: Java 17 o superior

**Primary Dependencies**: Sin dependencias externas

**Storage**: No aplica

**Testing**: Sin tests automatizados; validación mediante ejecución por consola

**Target Platform**: Programa CLI ejecutado desde la raíz del proyecto

**Project Type**: Aplicación Java de consola sin declaración `package`

**Performance Goals**: Procesamiento inmediato de los tres clientes definidos

**Constraints**: Compilación con `javac -d out src/*.java`; ejecución con `java -cp out Main`; sin frameworks ni herramientas de build

**Scale/Scope**: Tres clientes, dos canales y dos clases nuevas

## Constitution Check

*GATE: Debe pasar antes de la investigación y volver a verificarse después del diseño.*

- **Simplicidad y alcance**: Superado. Solo se agregan las dos clases requeridas y se modifica `Main`.
- **Patrón único protagonista**: Superado. Adapter de objetos es el patrón obligatorio y no se incorporan patrones adicionales.
- **Sin dependencias ni build**: Superado. Java estándar y compilación directa.
- **Sin tests automatizados**: Superado. La verificación será visual por consola.
- **Idioma y manejo de errores**: Superado. Artefactos en español y errores capturados específicamente por `Main`.
- **Demostración observable**: Superado. El ejemplo usará los tres clientes predefinidos.

## Project Structure

### Documentation (this feature)

```text
specs/001-notificaciones-whatsapp/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
├── contracts/
│   └── whatsapp-sdk.md
├── spec.md
└── checklists/
    └── requirements.md
```

### Source Code (repository root)

```text
src/
├── Customer.java
├── Notifier.java
├── EmailNotifier.java
├── ShippingService.java
├── Main.java
├── WhatsAppSdk.java
└── WhatsAppAdapter.java
```

**Structure Decision**: Se mantiene una aplicación Java monomódulo bajo `src/`, sin paquetes ni archivos adicionales de implementación. Los artefactos de diseño permanecen bajo `specs/001-notificaciones-whatsapp/`.

## Complexity Tracking

Ninguna violación constitutiva requiere justificación.
