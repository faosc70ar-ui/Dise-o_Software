# Ejercicio 8 – Refactorización hacia Factory Method

## Objetivo
Reemplazar la creación directa y los condicionales de compresores por creadores especializados.

## Clases
- `Compresor`: interfaz común.
- `CompresorZIP`, `CompresorTAR` y `CompresorGZ`: productos concretos.
- `CreadorCompresor`: declara el método de fábrica.
- `CreadorZIP`, `CreadorTAR` y `CreadorGZ`: construyen cada compresor.
- `ServicioCompresion`: recibe un creador y ejecuta la compresión.
- `Main`: prueba los formatos.

## Responsabilidad única
Los creadores deciden qué producto construir. El servicio utiliza el producto. Para incorporar otro formato, se agrega su compresor y su creador sin modificar el servicio.

## Qué sucede al ejecutar
Se simulan compresiones ZIP, TAR y GZ. No se crean archivos comprimidos reales.

## Captura de ejecución

En la carpeta `capturas` se incluye `ejecucion_terminal.png`, una imagen de la salida del programa al ejecutar `Main.java` desde la terminal.
