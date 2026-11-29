package ejercicio_9;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.LongAdder;

// Cuenta los inicios de conexión de cada protocolo.
public class MonitorIoT {
    private Map<String, LongAdder> conexiones = new ConcurrentHashMap<>();

    public void registrarInicio(String protocolo) {
        conexiones.computeIfAbsent(protocolo, clave -> new LongAdder()).increment();
    }

    public void mostrarMetricas() {
        System.out.println("=== Métricas IoT ===");

        conexiones.forEach((protocolo, cantidad) ->
                System.out.println(protocolo + ": " + cantidad.sum() + " inicio(s)"));
    }
}
