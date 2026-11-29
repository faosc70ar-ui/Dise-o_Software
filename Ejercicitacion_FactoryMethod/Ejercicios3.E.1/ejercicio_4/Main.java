package ejercicio_4;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Reporte reporte = new Reporte(
                "Ventas del mes",
                Arrays.asList("Producto A,1200", "Producto B,950", "Producto C,1800")
        );

        CreadorExportador creadorPDF = new CreadorPDF();
        CreadorExportador creadorCSV = new CreadorCSV();

        creadorPDF.generarReporte(reporte);
        creadorCSV.generarReporte(reporte);
    }
}
