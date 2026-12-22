# Modelo de datos

## Customer

- **Campos**:
  - `name`: nombre del cliente.
  - `email`: dirección usada por `EmailNotifier`.
  - `phone`: teléfono usado por `WhatsAppAdapter`; se convierte a `long`.
- **Validación**: El email debe contener `@` para el canal existente. El teléfono debe tener al menos diez dígitos para WhatsApp.

## Package notification

- **Campos**:
  - `packageCode`: código del paquete.
  - `status`: estado actual.
- **Representación**: `ShippingService` arma el texto común usado por todos los canales.

## Resultado de envío

- **Estado**: éxito o error.
- **Motivo**: texto de excepción o código recibido del proveedor.
- **Observabilidad**: Cada canal imprime éxito o `Main` imprime un error claro.

## Relaciones

- Un cliente tiene asociado un paquete durante el envío.
- `ShippingService` recibe un `Notifier` y usa el mensaje común.
- `WhatsAppAdapter` contiene un `WhatsAppSdk`.
- `Main` registra `EmailNotifier` y `WhatsAppAdapter`.
