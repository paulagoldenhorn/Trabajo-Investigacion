# Contrato del SDK simulado de WhatsApp

## Interfaz externa

```text
int sendTemplate(long phone, String templateId, Map<String, String> params)
```

## Entradas

- `phone`: teléfono convertido desde `Customer.phone`.
- `templateId`: siempre `package_status`.
- `params`: debe contener una única entrada `message` con el texto construido por `ShippingService`.

## Resultados

- `200`: teléfono válido de al menos diez dígitos; el SDK imprime teléfono, plantilla y parámetros recibidos.
- `400`: teléfono con menos de diez dígitos; no se imprime envío exitoso y se devuelve el código.

## Comportamiento del adaptador

`WhatsAppAdapter.send` convierte el teléfono de `String` a `long`, construye los parámetros y llama al SDK. Si el código no es `200`, lanza `IllegalStateException` con el código. No captura excepciones.
