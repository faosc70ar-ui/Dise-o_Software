package observer.ejercicio09;

public class ServicioUsuarios implements ObservadorEvento {
    @Override
    public void recibirEvento(Evento evento) {
        System.out.println("Servicio de usuarios: " + evento.getDatos());
    }
}
