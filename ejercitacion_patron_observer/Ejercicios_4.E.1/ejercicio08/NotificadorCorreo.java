package observer.ejercicio08;

public class NotificadorCorreo implements ObservadorTarea {
    @Override
    public void actualizar(String nombreTarea, String nuevoEstado) {
        System.out.println("Correo: la tarea '" + nombreTarea
                + "' ahora esta " + nuevoEstado);
    }
}
