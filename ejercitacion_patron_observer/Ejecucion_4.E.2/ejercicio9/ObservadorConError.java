package ejercicios.ejercicio9;

public class ObservadorConError implements EventoObserver {
    @Override public void recibir(EventoServidor evento) {
        throw new RuntimeException("Fallo simulado del servicio");
    }
}
