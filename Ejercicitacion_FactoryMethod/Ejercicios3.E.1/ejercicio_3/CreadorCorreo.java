package ejercicio_3;

public class CreadorCorreo extends CreadorNotificacion {
    @Override
    public Notificacion crearNotificacion() {
        return new NotificacionCorreo();
    }
}
