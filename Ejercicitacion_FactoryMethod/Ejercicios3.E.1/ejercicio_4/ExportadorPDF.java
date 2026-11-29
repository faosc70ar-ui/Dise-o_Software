package ejercicio_4;

public class ExportadorPDF implements ExportadorReporte {
    @Override
    public void exportar(Reporte reporte) {
        System.out.println("=== REPORTE PDF ===");
        System.out.println(reporte.getEncabezado());

        for (String dato : reporte.getDatos()) {
            System.out.println("| " + dato + " |");
        }

        System.out.println("Exportación PDF simulada correctamente.");
    }
}
