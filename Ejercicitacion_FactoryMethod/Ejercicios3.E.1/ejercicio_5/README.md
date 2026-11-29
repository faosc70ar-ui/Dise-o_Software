# Ejercicio 5 – Generador de personajes para videojuego de rol

## Objetivo
Crear personajes de distintas clases con estadísticas y equipamiento inicial propio.

## Clases
- `Personaje`: interfaz común.
- `Guerrero`, `Mago` y `Arquero`: productos con vida, ataque, defensa y arma inicial.
- `CreadorPersonaje`: declara el método de fábrica y permite presentar el personaje.
- `CreadorGuerrero`, `CreadorMago` y `CreadorArquero`: construyen cada tipo.
- `Main`: prueba la creación de los tres personajes.

## Qué sucede al ejecutar
Se muestran las estadísticas iniciales de cada personaje. La asignación de atributos se encuentra en las clases concretas y no en grandes condicionales dentro del cliente.

## Captura de ejecución

En la carpeta `capturas` se incluye `ejecucion_terminal.png`, una imagen de la salida del programa al ejecutar `Main.java` desde la terminal.
