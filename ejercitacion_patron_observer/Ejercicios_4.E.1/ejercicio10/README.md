# Ejercicio 10 - Notificación de riesgos y cumplimiento

## Objetivo
Notificar ordenadamente los cambios de riesgo a tres controles regulatorios y conservar el resultado de cada procesamiento.

## Clases
- `ObservadorRiesgo`: interfaz de los subsistemas regulatorios.
- `PerfilRiesgo`: sujeto observable; administra el perfil, la lista de observadores y la auditoría.
- `CumplimientoLegal`, `PrevencionLavado` y `ReportesRegulatorios`: observadores concretos.
- `RegistroAuditoria`: registro inmutable de un resultado (campos `final`, sin métodos modificadores).
- `Main`: registra los subsistemas, cambia el riesgo y muestra la auditoría.

## Ejecución
```bash
javac -d out src/observer/ejercicio10/*.java
java -cp out observer.ejercicio10.Main
```

La notificación se realiza en orden y de manera secuencial. Cada observador tiene su propio `try-catch`: si uno falla, se registra el error y se continúa con el siguiente. Los métodos que modifican o consultan las listas están sincronizados. La lista de auditoría se entrega como una copia no modificable.

En este ejemplo, Prevención de Lavado genera un error simulado cuando el riesgo es `ALTO`, para demostrar que los otros observadores igualmente se ejecutan y que el resultado queda registrado.
