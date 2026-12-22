# Investigación

## Decisión: Usar Adapter de objetos para WhatsApp

- **Decisión**: Implementar `WhatsAppAdapter` como composición de `WhatsAppSdk`, exponiendo `Notifier.send(Customer, String)`.
- **Rationale**: WhatsApp usa una interfaz diferente basada en teléfono numérico, identificador de plantilla y parámetros. El adaptador puede traducirla sin modificar `ShippingService`, `Notifier` ni `WhatsAppSdk`.
- **Alternativas consideradas**: Cambiar `ShippingService` para conocer WhatsApp fue descartado por acoplar la lógica central al canal; modificar `WhatsAppSdk` fue descartado por violar el límite entre proveedor externo simulado y aplicación.

## Decisión: Mantener el manejo de errores solo en Main

- **Decisión**: `WhatsAppAdapter` no captura excepciones y lanza `IllegalStateException` con el código recibido distinto de 200. `Main` captura `IllegalArgumentException` e `IllegalStateException` en cada canal.
- **Rationale**: Separa la conversión/traducción del tratamiento de errores y permite que el flujo continúe.
- **Alternativas consideradas**: Capturar errores dentro del adapter o dentro de `ShippingService` fue descartado por dispersar la política de errores y romper la responsabilidad definida.

## Decisión: Simular WhatsApp en consola

- **Decisión**: `WhatsAppSdk.sendTemplate` valida el número, imprime por consola los datos recibidos para teléfonos válidos y devuelve 200 o 400.
- **Rationale**: Satisface el escenario demostrable sin integración externa ni credenciales.
- **Alternativas consideradas**: Redirigir a una API o usar logging como framework fue descartado por estar fuera de alcance y agregar dependencias.
