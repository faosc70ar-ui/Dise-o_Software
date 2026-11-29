# Ejercicio 6 - Configuración general de un hospital

## Objetivo
Compartir los parámetros generales entre recepción y consultorios mediante Singleton con inicialización diferida.

## Clases
- `ConfiguracionHospital`: guarda nombre, apertura, cierre y duración del turno.
- `Main`: simula recepción y consultorios.

## Validaciones
El nombre no puede estar vacío, la duración debe ser positiva y el horario de cierre debe ser posterior al de apertura. Se usan objetos `LocalTime` para representar horarios.

## Ejecutar
```bash
javac ejercicio_6/*.java
java ejercicio_6.Main
```

La instancia se crea en la primera llamada a `getInstancia()`. Las llamadas posteriores devuelven ese mismo objeto.
