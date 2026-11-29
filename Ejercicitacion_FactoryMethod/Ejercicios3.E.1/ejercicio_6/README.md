# Ejercicio 6 – Factoría de métodos de pago

## Objetivo
Procesar pagos con tarjeta, transferencia o monedero, aplicando las reglas de cada medio y devolviendo un comprobante.

## Clases
- `PasarelaPago`: interfaz común de cobro.
- `PagoTarjeta`, `PagoTransferencia` y `PagoMonedero`: implementan los cálculos de cada medio.
- `Comprobante`: representa el resultado del cobro.
- `CreadorPago`: valida el monto antes de crear la pasarela.
- `CreadorTarjeta`, `CreadorTransferencia` y `CreadorMonedero`: definen el producto y su monto mínimo.
- `Main`: realiza las pruebas.

## Reglas de ejemplo
Tarjeta agrega 5 %, transferencia no agrega recargo y monedero aplica un descuento del 2 %. Los mínimos son valores didácticos, no reglas comerciales reales.

## Qué sucede al ejecutar
Se procesan tres pagos simulados y se muestran sus comprobantes. No se mueve dinero real.

## Captura de ejecución

En la carpeta `capturas` se incluye `ejecucion_terminal.png`, una imagen de la salida del programa al ejecutar `Main.java` desde la terminal.
