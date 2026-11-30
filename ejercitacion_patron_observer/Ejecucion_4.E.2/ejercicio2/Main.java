package ejercicios.ejercicio2;

public class Main {
    public static void main(String[] args) {
        MonitorRed monitor = new MonitorRed();
        monitor.agregarObservador(new IconoRed());
        monitor.agregarObservador(new TextoEstado());
        monitor.cambiarEstado(EstadoRed.CONECTADO);
        monitor.cambiarEstado(EstadoRed.INTERMITENTE);
        monitor.cambiarEstado(EstadoRed.DESCONECTADO);
    }
}
