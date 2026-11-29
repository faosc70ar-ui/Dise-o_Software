# Ejercicio 7 - Generador central de números de atención

## Objetivo
Evitar números repetidos haciendo que las tres terminales utilicen un contador centralizado.

## Clases
- `NumeroAtencion`: representa el número entregado y la terminal que lo solicitó.
- `GeneradorNumeros`: Singleton con contador e historial.
- `Main`: realiza veinte solicitudes alternadas.

## Funcionamiento
El contador es privado. El cliente solo puede pedir un número mediante `generarNumero()`. El historial conserva el número y la terminal correspondiente. `getUltimoNumero()` consulta el valor sin incrementarlo.

## Ejecutar
```bash
javac ejercicio_7/*.java
java ejercicio_7.Main
```

La consigna pide solicitudes secuenciales, por eso no se usan hilos ni sincronización.
