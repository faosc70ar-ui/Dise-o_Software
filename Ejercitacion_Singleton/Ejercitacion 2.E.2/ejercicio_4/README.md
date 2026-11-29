# Ejercicio 4 - Administrador único de préstamos

## Objetivo
Evitar que dos mostradores presten el mismo ejemplar físico a socios diferentes.

## Clases
- `Prestamo`: representa un préstamo activo.
- `AdministradorPrestamos`: Singleton que administra los préstamos activos en un `HashMap`.
- `Main`: simula dos mostradores.

## Funcionamiento
La clave del `HashMap` es el identificador del ejemplar. Antes de registrar un préstamo se comprueba si esa clave ya existe. La devolución elimina el préstamo activo; si no existía, no modifica nada.

Las operaciones son secuenciales, como pide la consigna, por eso no se agrega sincronización.

## Ejecutar
```bash
javac ejercicio_4/*.java
java ejercicio_4.Main
```
