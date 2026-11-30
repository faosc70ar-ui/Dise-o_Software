package observer.ejercicio05;

public class Main {
    public static void main(String[] args) {
        SensorHumo sensorPlanta1 = new SensorHumo("Planta 1, pasillo norte");
        SensorHumo sensorPlanta2 = new SensorHumo("Planta 2, cocina");

        ObservadorEmergencia central = new CentralAlarmas();
        ObservadorEmergencia rociadores = new Rociadores();
        ObservadorEmergencia conserjeria = new Conserjeria();

        sensorPlanta1.agregarObservador(central);
        sensorPlanta1.agregarObservador(rociadores);
        sensorPlanta1.agregarObservador(conserjeria);

        sensorPlanta2.agregarObservador(central);
        sensorPlanta2.agregarObservador(rociadores);
        sensorPlanta2.agregarObservador(conserjeria);

        sensorPlanta1.detectarHumo();
    }
}
