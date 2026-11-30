package observer.ejercicio05;

public class CentralAlarmas implements ObservadorEmergencia {
    @Override
    public void recibirAlerta(String ubicacion) {
        System.out.println("Central de alarmas: activar alarma en " + ubicacion);
    }
}
