# Investigación: Armado de peticiones HTTP

## Construcción manual de cadenas JSON

**Decisión**: Generar el objeto JSON en `ApiDocEntry.toString()` mediante concatenación de texto, según el requisito, y escapar cada valor de texto antes de insertarlo entre comillas JSON. El escape cubre comillas dobles, barra inversa y caracteres de control U+0000 a U+001F; no se agrega una biblioteca JSON ni validación de URL o cuerpo.

**Fundamento**: La sección 7 de [RFC 8259](https://www.rfc-editor.org/rfc/rfc8259#section-7) establece que las comillas dobles, la barra inversa y los caracteres de control deben escaparse en una cadena JSON. El cuerpo fijo POST contiene comillas dobles alrededor de los nombres y el valor `Camila`; estas deben aparecer escapadas en el texto JSON exterior, de modo que al interpretarlo se recupere el texto original del cuerpo. No requiere escapar caracteres Unicode como los de una ciudad escrita en español.

**Alternativas consideradas**:

- **Usar una biblioteca de serialización**: descartada porque el alcance prohíbe dependencias externas y exige construir JSON manualmente.
- **Escapar únicamente comillas dobles**: bastaría para los valores constantes actuales, pero no preservaría JSON válido si un cuerpo futuro contuviera una barra inversa o un carácter de control. El escape manual completo descrito por el estándar mantiene el alcance acotado y no implica validar el contenido.

## Decisiones técnicas confirmadas

- **Lenguaje y ejecución**: Java 17 o superior, sin `package`, compilación con `javac` y ejecución con `java` desde la raíz. Es una elección explícita del usuario; no requiere investigación de alternativas.
- **Patrón**: Builder con Director, interfaz compartida de pasos y builders concretos con productos distintos. Es obligatorio y está descrito por el usuario; no se evalúan patrones alternativos.
- **Pruebas**: no se agregan pruebas automatizadas; la aceptación consiste en compilar y ejecutar `Main`, y revisar a mano el orden y los valores impresos.
- **Interfaces**: no hay endpoints ni interfaces de integración de máquina. El contrato de consola sí se documenta para la persona que ejecuta el programa.
