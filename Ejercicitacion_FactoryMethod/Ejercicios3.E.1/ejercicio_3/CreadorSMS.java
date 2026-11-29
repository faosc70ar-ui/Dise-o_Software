package ejercicio_3;

public class CreadorSMS extends CreadorNotificacion {
    @Override
    public Notificacion crearNotificacion() {
        return new NotificacionSMS();
    }
}
