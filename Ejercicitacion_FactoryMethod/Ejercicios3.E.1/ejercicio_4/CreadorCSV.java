package ejercicio_4;

public class CreadorCSV extends CreadorExportador {
    @Override
    protected ExportadorReporte crearExportador() {
        return new ExportadorCSV();
    }
}
