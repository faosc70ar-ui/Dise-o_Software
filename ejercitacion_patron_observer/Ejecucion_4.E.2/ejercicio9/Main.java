package ejercicios.ejercicio9;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        BusEventos bus = new BusEventos();
        bus.suscribir(CategoriaAlerta.CPU, new ServicioMonitoreo("Servicio de escalado"));
        bus.suscribir(CategoriaAlerta.CPU, new ObservadorConError());
        bus.suscribir(CategoriaAlerta.MEMORIA, new ServicioMonitoreo("Servicio de memoria"));
        bus.publicar(new EventoServidor(CategoriaAlerta.CPU, 3, "CPU al 90%"));
        bus.publicar(new EventoServidor(CategoriaAlerta.MEMORIA, 2, "Memoria insuficiente"));
        Thread.sleep(500); // Permite ver la salida de las tareas de ejemplo.
        bus.cerrar();
    }
}
