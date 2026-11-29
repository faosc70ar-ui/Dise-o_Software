package ejercicio_4;

public class ExportadorCSV implements ExportadorReporte {
    @Override
    public void exportar(Reporte reporte) {
        System.out.println("=== REPORTE CSV ===");
        System.out.println(reporte.getEncabezado());

        for (String dato : reporte.getDatos()) {
            System.out.println(dato.replace(",", ";"));
        }

        System.out.println("Exportación CSV simulada correctamente.");
    }
}
