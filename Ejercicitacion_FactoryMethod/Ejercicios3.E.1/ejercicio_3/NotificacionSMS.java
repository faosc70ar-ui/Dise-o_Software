package ejercicio_3;

public class NotificacionSMS implements Notificacion {
    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando mensaje SMS: " + mensaje);
    }
}
