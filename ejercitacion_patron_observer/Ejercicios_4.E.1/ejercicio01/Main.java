package observer.ejercicio01;

public class Main {
    public static void main(String[] args) {
        SensorTemperatura sensor = new SensorTemperatura();

        Pantalla pantalla1 = new Pantalla("Pantalla del hall");
        Pantalla pantalla2 = new Pantalla("Pantalla del primer piso");

        sensor.agregarObservador(pantalla1);
        sensor.agregarObservador(pantalla2);

        sensor.cambiarTemperatura(24.5);

        sensor.eliminarObservador(pantalla2);
        sensor.cambiarTemperatura(26.0);
    }
}
