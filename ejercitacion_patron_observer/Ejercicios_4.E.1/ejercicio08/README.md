# Ejercicio 8 - Refactorización hacia Observer

## Objetivo
Separar la clase `Tarea` de los servicios de correo y estadísticas.

## Clases
- `ObservadorTarea`: interfaz que reciben los módulos externos.
- `Tarea`: sujeto observable; solo administra su estado y notifica a la lista abstracta.
- `NotificadorCorreo`: observador que simula el envío de un correo.
- `Estadisticas`: observador que registra el cambio.
- `Main`: registra los dos módulos y cambia el estado de la tarea.

## Ejecución
```bash
javac -d out src/observer/ejercicio08/*.java
java -cp out observer.ejercicio08.Main
```

`Tarea` no crea ni llama directamente a `NotificadorCorreo` o `Estadisticas`. Solo conoce la interfaz `ObservadorTarea`, por lo que se pueden agregar otros receptores sin modificar la clase.
