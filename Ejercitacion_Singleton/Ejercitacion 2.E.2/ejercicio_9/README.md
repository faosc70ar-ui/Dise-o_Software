# Ejercicio 9 - Cola compartida de impresión administrativa

## Objetivo
Recibir documentos desde diez hilos y procesar cada documento una sola vez.

## Clases
- `DocumentoImpresion`: contiene ID, nombre, sector y páginas.
- `GestorImpresion`: Singleton con cola, historial de procesados y control de IDs repetidos.
- `Main`: inicia diez hilos, cada uno envía tres documentos.

## Concurrencia
`getInstancia()` es `static synchronized` para proteger la creación del Singleton. `encolarDocumento()` es `synchronized` para proteger la validación del ID y la incorporación a la cola como una sola operación.

Después de que los diez hilos terminan (`join()`), se procesa la cola. `poll()` obtiene y elimina el primer documento, por lo que no vuelve a quedar en la cola para procesarlo otra vez.

El orden depende del orden real en que los hilos ingresen al método sincronizado; la cola respeta ese orden de incorporación.

## Ejecutar
```bash
javac ejercicio_9/*.java
java ejercicio_9.Main
```

Deben procesarse 30 documentos. La impresión se simula con mensajes por consola.
