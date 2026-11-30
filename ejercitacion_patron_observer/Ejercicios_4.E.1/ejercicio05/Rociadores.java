package observer.ejercicio05;

public class Rociadores implements ObservadorEmergencia {
    @Override
    public void recibirAlerta(String ubicacion) {
        System.out.println("Rociadores: activar sistema en " + ubicacion);
    }
}
