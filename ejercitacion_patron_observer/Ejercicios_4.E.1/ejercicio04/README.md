# Ejercicio 4 - Alertas de stock bajo

## Objetivo
Notificar a Compras y Marketing cuando una venta deja el stock en el umbral mínimo o por debajo de él.

## Clases
- `ObservadorStock`: interfaz para los departamentos interesados.
- `Producto`: sujeto observable. Encapsula nombre, stock y umbral; el stock solo cambia mediante `vender`.
- `DepartamentoCompras`: propone reponer el producto.
- `DepartamentoMarketing`: propone evaluar una promoción.
- `Main`: registra los departamentos y simula ventas.

## Ejecución
```bash
javac -d out src/observer/ejercicio04/*.java
java -cp out observer.ejercicio04.Main
```

Las ventas inválidas o superiores al stock disponible se rechazan. Cuando el stock queda en el umbral o por debajo, se notifica a los observadores.
