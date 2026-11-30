package observer.ejercicio09;

public class ServicioPagos implements ObservadorEvento {
    @Override
    public void recibirEvento(Evento evento) {
        System.out.println("Servicio de pagos: " + evento.getDatos());
    }
}
