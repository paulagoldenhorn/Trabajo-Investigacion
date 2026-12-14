<!--
SYNC IMPACT REPORT
- Version change: placeholder → 1.0.0
- Modified principles: no prior principles (resolved template placeholders)
- Added sections: diez principios, restricciones adicionales, proceso de desarrollo y gobernanza
- Removed sections: plantillas de ejemplo
- Follow-up TODOs: RATIFICATION_DATE no está definido en el historial disponible
-->

# Constitución de Trabajo de Investigación

## Core Principles

### I. Simplicidad primero

El código DEBE ser fácil de leer: las clases se mantienen cortas, los nombres son
descriptivos y no se introducen abstracciones innecesarias. La estructura más simple
que cumpla la especificación tiene prioridad sobre soluciones elaboradas.

### II. Restricciones de alcance

NO se implementan endpoints, servidores web, interfaces gráficas ni bases de datos.
Los sistemas externos requeridos por el caso se simulan con clases propias, y toda
la interacción con el usuario se realiza exclusivamente por consola.

### III. Un solo patrón protagonista

Se aplica únicamente el patrón indicado en el plan, sin otros patrones salvo que el
plan los declare como colaboradores imprescindibles. El proyecto NO usa frameworks.

### IV. Lenguaje y herramientas

El código usa Java 17 o superior. NO se incorporan dependencias externas ni
herramientas de build, salvo que el plan lo justifique explícitamente. NO se usan
clases ni métodos obsoletos de la biblioteca estándar.

### V. Anti-sobrediseño

NO se agregan clases, interfaces, utilidades ni configuración que no sean estrictamente
necesarias para cumplir la especificación.

### VI. Sin tests automatizados en esta versión

Esta versión NO escribe tests automatizados ni agrega frameworks de testing. La
verificación se realiza ejecutando el programa y revisando la salida por consola.

### VII. Idioma y nombres

Todos los artefactos —constitución, especificación, plan y tareas— y los comentarios
del código se redactan en español. Las clases, métodos y variables se nombran en inglés.

### VIII. Manejo de errores

Si el caso de uso puede fallar, los errores se señalan con excepciones estándar de Java
sin crear clases personalizadas. Se capturan de forma específica en un único lugar:
el programa principal, que muestra un mensaje claro por consola y continúa con la
siguiente operación. NO hay catch vacíos, NO se captura `Exception` de forma genérica
y NO se muestran stack traces. Si el caso no puede fallar, NO se agrega manejo de errores.

### IX. Roles visibles

Cada clase tiene un nombre que refleja su rol en el patrón y un comentario breve en
español que lo explica. Esta identificación permite ubicar el patrón sin leer todo el
código.

### X. Demostración observable

El programa principal ejecuta un escenario corto y muestra por consola evidencia visible
de que el patrón indicado funciona.

## Restricciones adicionales

- La implementación se limita a los requisitos de la especificación aprobada.
- La salida de consola debe permitir verificar el comportamiento del escenario demostrado.
- Cualquier excepción al uso de Java, a las herramientas o a los patrones debe estar
  justificada explícitamente en el plan correspondiente.

## Proceso de desarrollo

- La especificación describe comportamiento observable antes de proponer la implementación.
- El plan selecciona el patrón protagonista y declara expresamente cualquier colaborador
  imprescindible.
- Las tareas deben ser pequeñas, verificables y limitadas a archivos necesarios.
- La revisión final ejecuta el programa y confirma la evidencia visible por consola.

## Governance

Esta constitución prevalece sobre prácticas, planes y tareas no compatibles. Toda
enmienda DEBE documentar los principios modificados, actualizar la versión y conservar
una razón verificable del cambio.

- Los cambios que eliminan o redefinen principios constitutivos requieren un incremento MAJOR.
- Las adiciones de principios o secciones, y las ampliaciones materiales de reglas,
  requieren un incremento MINOR.
- Las aclaraciones y correcciones sin cambios semánticos requieren un incremento PATCH.
- Antes de aprobar una implementación, se revisa su cumplimiento con estos principios.

**Version**: 1.0.0 | **Ratified**: TODO(RATIFICATION_DATE): completar con la fecha original de adopción | **Last Amended**: 2026-12-14
