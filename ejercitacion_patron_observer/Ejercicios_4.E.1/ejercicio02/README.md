# Ejercicio 2 - Sincronizador de interfaz multimedia

## Objetivo
Mantener sincronizadas tres vistas cuando cambia la canción o el estado del reproductor.

## Clases
- `ObservadorReproductor`: interfaz que recibe canción y estado.
- `Reproductor`: sujeto que mantiene la canción, el estado y la lista de vistas suscritas.
- `VistaReproductor`: vista concreta que imprime los datos recibidos.
- `Main`: registra las tres vistas y cambia la canción y el estado.

## Ejecución
```bash
javac -d out src/observer/ejercicio02/*.java
java -cp out observer.ejercicio02.Main
```

No hay consultas periódicas: cada vista se actualiza cuando el reproductor llama a sus observadores.
