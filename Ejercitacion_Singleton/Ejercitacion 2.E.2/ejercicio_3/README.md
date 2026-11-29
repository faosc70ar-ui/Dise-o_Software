# Ejercicio 3 - Catálogo compartido de libros

## Objetivo
Compartir un catálogo entre la pantalla del personal y la pantalla de consulta.

## Clases
- `Libro`: guarda código, título, autor y cantidad de ejemplares.
- `Catalogo`: Singleton que administra la lista y ofrece búsquedas y actualizaciones.
- `Main`: demuestra que ambas pantallas ven los mismos datos.

## Validaciones
No se agregan códigos repetidos, títulos vacíos ni cantidades negativas. La lista es privada y no se entrega directamente al código cliente.

## Ejecutar
```bash
javac ejercicio_3/*.java
java ejercicio_3.Main
```
