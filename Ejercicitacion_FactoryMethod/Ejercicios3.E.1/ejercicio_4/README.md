# Ejercicio 4 – Fábrica de exportadores de reportes financieros

## Objetivo
Exportar reportes en formato PDF y CSV, validando los datos antes de realizar la exportación.

## Clases
- `Reporte`: contiene encabezado y datos.
- `ExportadorReporte`: interfaz común.
- `ExportadorPDF` y `ExportadorCSV`: implementan las salidas concretas.
- `CreadorExportador`: valida el reporte y llama al método de fábrica.
- `CreadorPDF` y `CreadorCSV`: crean el exportador correspondiente.
- `Main`: prepara el reporte y prueba ambos formatos.

## Método plantilla
`generarReporte()` establece el orden: primero valida, después crea el exportador y finalmente exporta.

## Qué sucede al ejecutar
Se muestran dos representaciones del mismo reporte. La exportación es simulada por consola; no se crean archivos PDF o CSV reales.

## Captura de ejecución

En la carpeta `capturas` se incluye `ejecucion_terminal.png`, una imagen de la salida del programa al ejecutar `Main.java` desde la terminal.
