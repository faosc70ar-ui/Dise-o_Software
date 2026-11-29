# Ejercicio 1 - Configuración general de una biblioteca

## Objetivo
Centralizar los parámetros de la biblioteca en una única instancia Singleton.

## Clases
- `ConfiguracionBiblioteca`: contiene los datos y sus métodos de consulta/modificación.
- `Main`: simula los módulos de préstamos y consultas.

## Funcionamiento
El constructor es `private`, por lo que el código cliente no puede crear objetos directamente. `getInstancia()` crea el objeto la primera vez y luego devuelve siempre la misma referencia.

Los setters validan que el nombre no esté vacío y que los valores numéricos sean mayores que cero.

## Ejecutar
Desde la carpeta que contiene la carpeta `ejercicio_1`:

```bash
javac ejercicio_1/*.java
java ejercicio_1.Main
```

La comparación `moduloPrestamos == moduloConsultas` debe mostrar `true`.
