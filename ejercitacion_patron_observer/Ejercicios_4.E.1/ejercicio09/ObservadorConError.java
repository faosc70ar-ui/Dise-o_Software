package observer.ejercicio09;

public class ObservadorConError implements ObservadorEvento {
    @Override
    public void recibirEvento(Evento evento) {
        throw new RuntimeException("Error simulado en el servicio.");
    }
}
