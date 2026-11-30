package observer.ejercicio05;

public class Conserjeria implements ObservadorEmergencia {
    @Override
    public void recibirAlerta(String ubicacion) {
        System.out.println("Conserjeria: enviar personal a " + ubicacion);
    }
}
