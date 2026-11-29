# Ejercicio 5 - Gestor concurrente de reservas

## Objetivo
Administrar diez lugares compartidos aunque treinta solicitudes lleguen desde hilos diferentes.

## Clases
- `GestorReservas`: Singleton que mantiene los socios reservados.
- `Main`: crea treinta hilos y espera a que terminen.

## Conceptos necesarios
- `Thread`: representa una tarea que puede ejecutarse en paralelo con otras.
- `start()`: inicia cada hilo.
- `join()`: espera a que un hilo termine.
- `synchronized`: permite que solo un hilo a la vez ejecute el método sobre esta instancia.

La reserva comprueba si el socio ya está registrado y si quedan lugares, y recién entonces lo agrega. Todo ocurre dentro del mismo método sincronizado: esa operación es atómica respecto de los demás hilos que usan el mismo objeto.

## Ejecutar
```bash
javac ejercicio_5/*.java
java ejercicio_5.Main
```

Al finalizar, las reservas activas nunca deben superar 10 y los lugares disponibles nunca deben ser negativos. El orden de los mensajes puede variar.
