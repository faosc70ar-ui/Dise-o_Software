package ejercicio_9;

public class Main {

    public static void main(String[] args) {

        // Se obtiene la única instancia del monitor.
        MonitorMetricas monitor = MonitorMetricas.INSTANCE;

        // Se registran operaciones de diferentes componentes de la aplicación.
        monitor.registrarOperacion("peticiones_http", 120);
        monitor.registrarOperacion("peticiones_http", 85);
        monitor.registrarOperacion("consultas_bd", 40);

        // También se pueden incrementar contadores sin registrar latencia.
        monitor.incrementarContador("errores");

        // Se muestra el resumen de las métricas acumuladas.
        System.out.println(monitor.exportarResumen());

        // Se comprueba la cantidad de métricas almacenadas.
        System.out.println("Cantidad de métricas: " + monitor.cantidadMetricas());

        // Se vuelve a solicitar el Singleton para comprobar que es la misma instancia.
        MonitorMetricas monitor2 = MonitorMetricas.INSTANCE;
        System.out.println("¿Es la misma instancia? " + (monitor == monitor2));
    }
}
