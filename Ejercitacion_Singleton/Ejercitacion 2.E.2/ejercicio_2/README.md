# Ejercicio 2 - Registro centralizado de actividades

## Objetivo
Guardar en un único historial las actividades de préstamos, devoluciones y atención.

## Clases
- `Actividad`: representa un evento con fecha/hora, sector y descripción.
- `RegistroActividades`: Singleton que guarda y consulta los eventos.
- `Main`: simula los tres sectores.

## Decisiones
Se usa `LinkedList` para conservar el orden de incorporación. La colección es `private`; no se devuelve al exterior, así que otros módulos solo pueden consultarla mediante los métodos del registro.

La fecha y hora se guardan al crear cada actividad con `LocalDateTime.now()`.

## Ejecutar
```bash
javac ejercicio_2/*.java
java ejercicio_2.Main
```
