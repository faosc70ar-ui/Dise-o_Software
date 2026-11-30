package ejercicios.ejercicio5;

public class Main {
    public static void main(String[] args) {
        SensorLuz sensor = new SensorLuz();
        sensor.agregarObservador(new Persianas());
        sensor.agregarObservador(new LucesInteriores());
        sensor.medir(85);
        sensor.medir(30);
    }
}
