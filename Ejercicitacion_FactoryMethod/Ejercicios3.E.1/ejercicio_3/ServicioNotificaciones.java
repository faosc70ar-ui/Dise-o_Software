package ejercicio_3;

// El servicio utiliza el creador abstracto y no conoce los canales concretos.
public class ServicioNotificaciones {
    public void notificar(CreadorNotificacion creador, String mensaje) {
        creador.enviarNotificacion(mensaje);
    }
}
