package ejercicio_8;

public class Main {
    public static void main(String[] args) {
        ServicioCompresion servicio = new ServicioCompresion();

        servicio.comprimirArchivo(new CreadorZIP(), "documentos");
        servicio.comprimirArchivo(new CreadorTAR(), "respaldo");
        servicio.comprimirArchivo(new CreadorGZ(), "registro");
    }
}
