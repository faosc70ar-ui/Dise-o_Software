# Ejercicio 1 – Generador básico de documentos

## Objetivo
Crear documentos de texto plano y documentos enriquecidos mediante el patrón Factory Method.

## Clases
- `Documento`: interfaz común para todos los documentos.
- `DocumentoTexto` y `DocumentoEnriquecido`: implementan el comportamiento de cada tipo.
- `CreadorDocumento`: declara el método de fábrica `crearDocumento()`.
- `CreadorTexto` y `CreadorEnriquecido`: crean el documento que les corresponde.
- `Main`: prueba los dos creadores.

## Qué sucede al ejecutar
Se crean y abren ambos tipos de documentos. El `Main` no instancia directamente los productos concretos; solicita el trabajo a los creadores.

## Captura de ejecución

En la carpeta `capturas` se incluye `ejecucion_terminal.png`, una imagen de la salida del programa al ejecutar `Main.java` desde la terminal.
