# Ejercicio 6 - Panel de cotizaciones bursátiles

## Objetivo
Distribuir el nuevo precio y su variación porcentual a todos los paneles suscritos.

## Clases
- `ObservadorCotizacion`: interfaz de los paneles.
- `Cotizacion`: objeto sencillo que contiene activo, precio y variación.
- `Mercado`: sujeto observable; calcula la variación y notifica.
- `PanelInversor`: observador que muestra la cotización.
- `Main`: registra tres paneles y actualiza el precio.

## Ejecución
```bash
javac -d out src/observer/ejercicio06/*.java
java -cp out observer.ejercicio06.Main
```

El cálculo es `(precioNuevo - precioAnterior) / precioAnterior * 100`. Los métodos de suscripción y actualización están sincronizados; la notificación usa una copia de la lista para evitar recorrer la lista original mientras se modifica.
