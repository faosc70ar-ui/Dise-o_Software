package ejercicio_4;

public class CreadorPDF extends CreadorExportador {
    @Override
    protected ExportadorReporte crearExportador() {
        return new ExportadorPDF();
    }
}
