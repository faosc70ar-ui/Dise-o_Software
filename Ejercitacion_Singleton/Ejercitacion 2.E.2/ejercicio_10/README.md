# Ejercicio 10 - Administrador concurrente de turnos

## Objetivo
Evitar que veinte solicitudes simultáneas reserven el mismo horario de un profesional.

## Clases
- `Turno`: representa la reserva de un paciente.
- `AdministradorTurnos`: Singleton que administra horarios y turnos.
- `Main`: carga un horario y crea veinte hilos que compiten por reservarlo.

## Funcionamiento
La agenda guarda las combinaciones de profesional, fecha y horario. Un `HashMap` relaciona cada combinación con el turno reservado.

`reservarTurno()` es `synchronized`: la comprobación de que el horario existe, la comprobación de que no esté ocupado y la asignación se ejecutan como una sola operación respecto de otros hilos que usan esta instancia. Por eso solo una solicitud puede confirmarse.

La cancelación elimina la reserva, pero conserva el horario en la lista de horarios disponibles para que pueda reservarse nuevamente.

## Ejecutar
```bash
javac ejercicio_10/*.java
java ejercicio_10.Main
```

De las veinte solicitudes simultáneas al mismo horario, solo una debe confirmarse. El orden de los mensajes puede variar.
