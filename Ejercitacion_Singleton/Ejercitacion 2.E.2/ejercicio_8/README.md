# Ejercicio 8 - Registro compartido de movimientos de insumos

## Objetivo
Mantener un historial único de entradas y salidas y calcular el saldo de cada insumo.

## Clases
- `Movimiento`: guarda código, tipo, cantidad, sector y fecha.
- `RegistroMovimientos`: Singleton que registra y consulta movimientos.
- `Main`: simula depósito, consultorios y laboratorio.

## Reglas
Las cantidades deben ser positivas. Una salida se acepta solo si el saldo calculado alcanza. El saldo inicial se registra mediante `registrarEntrada()`. No hay métodos para editar o eliminar movimientos y la colección permanece privada.

## Ejecutar
```bash
javac ejercicio_8/*.java
java ejercicio_8.Main
```
