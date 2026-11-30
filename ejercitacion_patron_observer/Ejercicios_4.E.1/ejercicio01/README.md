# Ejercicio 1 - Notificador de cambio de temperatura

## Objetivo
Un sensor de temperatura notifica a todas las pantallas suscritas cuando cambia la temperatura.

## Clases
- `Observador`: interfaz común que declara `actualizar`.
- `SensorTemperatura`: sujeto observable. Guarda una lista de observadores, permite agregarlos y quitarlos, y los notifica.
- `Pantalla`: observador concreto que muestra la temperatura recibida.
- `Main`: crea el sensor, registra dos pantallas, cambia la temperatura y luego elimina una pantalla.

## Ejecución
Desde la carpeta raíz `Observer_Java`:
```bash
javac -d out src/observer/ejercicio01/*.java
java -cp out observer.ejercicio01.Main
```

La primera actualización llega a las dos pantallas. Después se elimina una y la siguiente actualización llega solamente a la que sigue suscrita.
