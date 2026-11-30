package observer.ejercicio09;

public class Main {
    public static void main(String[] args) {
        BusEventos bus = new BusEventos();

        bus.suscribir("UsuarioRegistrado", new ServicioUsuarios());
        bus.suscribir("UsuarioRegistrado", new ObservadorConError());
        bus.suscribir("PagoAprobado", new ServicioPagos());

        bus.publicar(new Evento("UsuarioRegistrado", "Se registro el usuario 25"));
        bus.publicar(new Evento("PagoAprobado", "Pago de $1500 aprobado"));
    }
}
