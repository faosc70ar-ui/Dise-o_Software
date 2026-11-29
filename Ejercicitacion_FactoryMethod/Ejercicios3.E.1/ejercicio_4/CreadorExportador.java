package ejercicio_4;

public abstract class CreadorExportador {
    protected abstract ExportadorReporte crearExportador();

    // Valida los datos antes de crear y utilizar el exportador.
    public void generarReporte(Reporte reporte) {
        validarReporte(reporte);

        ExportadorReporte exportador = crearExportador();
        exportador.exportar(reporte);
    }

    private void validarReporte(Reporte reporte) {
        if (reporte == null) {
            throw new IllegalArgumentException("El reporte no puede ser null.");
        }

        if (reporte.getEncabezado() == null || reporte.getEncabezado().isBlank()) {
            throw new IllegalArgumentException("El encabezado es obligatorio.");
        }

        if (reporte.getDatos() == null || reporte.getDatos().isEmpty()) {
            throw new IllegalArgumentException("El reporte debe contener datos.");
        }

        for (String dato : reporte.getDatos()) {
            if (dato == null || dato.isBlank()) {
                throw new IllegalArgumentException("Los datos no pueden estar vacíos.");
            }
        }
    }
}
