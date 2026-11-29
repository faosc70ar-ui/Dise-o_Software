package ejercicio_3;

public class Main {
    public static void main(String[] args) {
        ServicioNotificaciones servicio = new ServicioNotificaciones();

        CreadorNotificacion correo = new CreadorCorreo();
        CreadorNotificacion sms = new CreadorSMS();

        servicio.notificar(correo, "Tu compra fue confirmada.");
        servicio.notificar(sms, "Tu código de verificación es 4582.");
    }
}
