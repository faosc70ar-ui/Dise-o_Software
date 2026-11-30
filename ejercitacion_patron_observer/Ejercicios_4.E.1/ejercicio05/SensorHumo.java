package observer.ejercicio05;

import java.util.ArrayList;

public class SensorHumo {
    private String ubicacion;
    private ArrayList<ObservadorEmergencia> observadores =
            new ArrayList<ObservadorEmergencia>();

    public SensorHumo(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public void agregarObservador(ObservadorEmergencia observador) {
        observadores.add(observador);
    }

    public void detectarHumo() {
        System.out.println("\nHUMO DETECTADO en " + ubicacion);
        for (ObservadorEmergencia observador : observadores) {
            observador.recibirAlerta(ubicacion);
        }
    }
}
