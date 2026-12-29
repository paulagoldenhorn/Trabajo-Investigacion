# Trabajo de Investigación

Este repositorio documenta el procedimiento y reúne los resultados de un trabajo de investigación sobre el desarrollo de software asistido por inteligencia artificial aplicando la metodología *Spec-Driven Development* (SDD) y patrones de diseño orientados a objetos.

## Estructura de ramas del repositorio

La rama `main` contiene el proyecto base. Incluye la herramienta GitHub Spec Kit inicializada y la constitución del proyecto. A partir ella, se ramifica de forma aislada e independiente cada caso de uso. Se creó una rama por patrón implementado:

* **Patrones de comportamiento**
  * [Strategy](https://github.com/paulagoldenhorn/Trabajo-Investigacion/tree/strategy)
  * [Observer](https://github.com/paulagoldenhorn/Trabajo-Investigacion/tree/observer)
* **Patrones creacionales**
  * [Builder](https://github.com/paulagoldenhorn/Trabajo-Investigacion/tree/builder)
* **Patrones estructurales**
  * [Adapter](https://github.com/paulagoldenhorn/Trabajo-Investigacion/tree/adapter)

## Parámetros del entorno

* **Etorno:** GitHub Codespaces.
* **Herramienta SDD:** GitHub Spec Kit (`v1.2.2`)
* **Agente:** GitHub Copilot (modo `Auto`).
* **Modelo de lenguaje:** Selección automática en cada ejecución.

## Inicialización del proyecto base (`main`)

### 1. Inicializar GitHub Spec Kit

Ejecutar en la terminal los siguientes comandos:

```bash
# 1. Instalación del gestor de paquetes y herramientas uv
pip install uv

# 2. Instalación de GitHub Spec Kit (versión 1.2.2) mediante uv
uv tool install specify-cli --from git+https://github.com/github/spec-kit.git@v1.2.2

# 3. Inicialización de Spec Kit en el directorio actual (raíz del repositorio), configurado para GitHub Copilot y scripts de shell sh (POSIX Shell (bash/zsh))
specify init --here --integration co-pilot --script sh
```

### 2. Crear la constitución del proyecto

Ejecutar en la pestaña de chat el siguiente prompt:

```text
/speckit-constitution Crea los principios del proyecto con estas reglas:

1. Simplicidad primero: el código debe ser fácil de leer, con clases cortas, nombres descriptivos y sin abstracciones innecesarias.

2. Restricciones: no se implementan endpoints, servidores web, interfaces gráficas ni bases de datos, los sistemas externos que el caso requiera se simulan con clases propias y la interacción con el usuario es solo por consola.

3. Un solo patrón protagonista: se aplica únicamente el patrón indicado en el plan, sin otros patrones salvo que el plan los declare como colaboradores imprescindibles y sin frameworks.

4. Lenguaje y herramientas: Java 17 o superior, sin dependencias externas ni herramientas de build, salvo que el plan lo justifique explícitamente, y sin usar clases ni métodos obsoletos de la biblioteca estándar.

5. Anti-sobrediseño: no agregar clases, interfaces, utilidades ni configuración que no sean estrictamente necesarias para cumplir la especificación.

6. Tests: en esta versión no se escriben tests automatizados ni se agregan frameworks de testing, y la verificación se hace ejecutando el programa y revisando la salida por consola.

7. Idioma: todos los artefactos (constitution, spec, plan, tasks) y los comentarios del código se redactan en español, y los nombres de clases, métodos y variables se escriben en inglés.

8. Manejo de errores: si el caso de uso puede fallar, los errores se señalan con excepciones estándar de Java (sin crear clases personalizadas) y se capturan de forma específica en un único lugar, el programa principal, que muestra un mensaje claro por consola y continúa con la siguiente operación, sin catch vacíos, sin capturar Exception genérica y sin mostrar stack traces, y si el caso no puede fallar no se agrega manejo de errores.

9. Roles visibles: cada clase tiene un nombre que refleja su rol en el patrón y un comentario breve que lo explica, para poder ubicar el patrón sin leer todo el código.

10. Demostración observable: el programa principal ejecuta un escenario corto y muestra por consola evidencia visible de que el patrón funciona.
```
> **Detalle sobre la ejecución:** **Modelo de lenguaje** `Copilot Fusion (mai-code-2-flash)` • **Tiempo de ejecución** 57s • **Créditos consumidos** 0,7.
