package observer.ejercicio08;

public class Main {
    public static void main(String[] args) {
        Tarea tarea = new Tarea("Crear informe");

        tarea.agregarObservador(new NotificadorCorreo());
        tarea.agregarObservador(new Estadisticas());

        tarea.cambiarEstado("En progreso");
        tarea.cambiarEstado("Finalizada");
    }
}
