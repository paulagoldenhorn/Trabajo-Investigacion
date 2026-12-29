# Investigación: Billetera y eventos de transacción

No quedan decisiones técnicas abiertas: el stack y el patrón están fijados por el requerimiento de planificación.

## Monto de transacción

- **Decisión**: Representar el monto con `java.math.BigDecimal`; crear los datos de ejemplo desde texto decimal y mostrarlos sin conversión a tipos de punto flotante.
- **Justificación**: `BigDecimal` representa decimales inmutables de precisión arbitraria y evita introducir aproximaciones binarias al guardar el monto de ejemplo. Para mostrarlo puede usarse `toPlainString()` si se quiere conservar una representación decimal sin notación exponencial.
- **Alternativas consideradas**: `double` o `float` no son adecuados para representar directamente importes decimales; no se requiere una política de redondeo ni aritmética para esta demostración.
- **Referencia**: [Javadoc de BigDecimal, Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/math/BigDecimal.html).

## Orden de notificación

- **Decisión**: Mantener los observadores asociados en una lista y notificarlos mediante iteración en el orden de asociación.
- **Justificación**: La API `List` representa una secuencia ordenada; satisface el orden observable requerido sin sincronización ni infraestructura adicional en este ejemplo secuencial.
- **Alternativas consideradas**: Una colección sin orden no garantiza el orden email-antes-que-log. La concurrencia y la sincronización quedan fuera de alcance.
- **Referencia**: [Javadoc de ArrayList, Java 17](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/ArrayList.html).

## Patrón y estados

- **Decisión**: Aplicar el Observer pull especificado. El sujeto expone su estado actual a los observadores; cada observador retiene el último estado que recibió. El valor inicial nulo del estado del observador identifica el evento de registro inicial para el log.
- **Justificación**: Esto respeta la selección obligatoria del patrón, permite que los observadores consulten los datos que necesitan y conserva las reglas de transición en el sujeto concreto.
- **Alternativas consideradas**: No se introducen listeners de otra biblioteca, eventos persistidos ni servicios de notificación independientes, dado que contradicen el alcance y la estructura requerida.

## Dependencias

- **Decisión**: Usar exclusivamente el JDK 17 o superior y compilar desde la raíz con `javac`.
- **Justificación**: Todas las capacidades necesarias (enum, colecciones, excepciones estándar y `BigDecimal`) son parte de la biblioteca estándar.
- **Alternativas consideradas**: Frameworks, dependencias externas y herramientas de build no son necesarios para siete archivos fuente sin paquetes.
