# Guía rápida de validación

## Prerrequisitos

- Java 17 o superior.
- Ejecutar desde la raíz del proyecto.

## Compilar

```bash
javac -d out src/*.java
```

## Ejecutar

```bash
java -cp out Main
```

## Validación del escenario

Confirmar en la salida:

1. Pablo usa `pablo@hotmail.com`, paquete `PK-001` y estado `En camino`.
2. El email y WhatsApp reciben el mismo texto de notificación para Pablo.
3. El email de Bautista falla y se muestra el cliente, el canal y el motivo.
4. WhatsApp de Bautista sigue ejecutándose después del fallo de email.
5. WhatsApp de Catalina falla porque `12345` tiene menos de diez dígitos.
6. El fallo de WhatsApp se muestra claramente y el programa termina sin excepción ni stack trace.
7. Los clientes se procesan en el orden Pablo, Bautista y Catalina.
