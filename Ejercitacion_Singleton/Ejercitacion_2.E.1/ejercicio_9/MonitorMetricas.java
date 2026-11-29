package ejercicio_9;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.LongAdder;

// Enum Singleton: la JVM garantiza una única instancia y su inicialización segura.
public enum MonitorMetricas {

    INSTANCE;

    // Cantidad máxima de nombres de métricas que se conservarán simultáneamente.
    private static final int CAPACIDAD_MAXIMA = 100;

    // Mapa concurrente para permitir accesos desde distintos hilos.
    private final ConcurrentHashMap<String, Metrica> metricas = new ConcurrentHashMap<>();

    // Cola que conserva el orden de registro para poder retirar métricas antiguas.
    private final ConcurrentLinkedQueue<String> ordenMetricas = new ConcurrentLinkedQueue<>();

    // Registra una operación y acumula su latencia expresada en milisegundos.
    public void registrarOperacion(String nombre, long latenciaMs) {

        // Se validan los datos antes de registrar la métrica.
        validarNombre(nombre);

        if (latenciaMs < 0) {
            throw new IllegalArgumentException("La latencia no puede ser negativa.");
        }

        // Se obtiene o crea la métrica correspondiente.
        Metrica metrica = obtenerMetrica(nombre);

        // LongAdder permite incrementar contadores concurrentemente con poca contención.
        metrica.cantidad.increment();

        // Se acumula el tiempo total de latencia.
        metrica.latenciaTotal.add(latenciaMs);
        metrica.cantidadLatencias.increment();

        // Se actualiza la latencia máxima observada.
        metrica.latenciaMaxima.accumulateAndGet(latenciaMs, Math::max);
    }

    // Registra un incremento de un contador sin agregar latencia.
    public void incrementarContador(String nombre) {

        validarNombre(nombre);

        Metrica metrica = obtenerMetrica(nombre);
        metrica.cantidad.increment();
    }

    // Obtiene una métrica existente o crea una nueva si todavía no está registrada.
    private Metrica obtenerMetrica(String nombre) {

        // Primero se consulta el mapa sin bloquear.
        Metrica metrica = metricas.get(nombre);

        if (metrica != null) {
            return metrica;
        }

        // La sección sincronizada se utiliza solamente al registrar nombres nuevos.
        synchronized (this) {

            // Se vuelve a comprobar porque otro hilo pudo crearla mientras esperábamos.
            metrica = metricas.get(nombre);

            if (metrica == null) {

                // Si se alcanzó el límite, se elimina la métrica más antigua.
                if (metricas.size() >= CAPACIDAD_MAXIMA) {
                    eliminarMetricaAntigua();
                }

                metrica = new Metrica();
                metricas.put(nombre, metrica);
                ordenMetricas.add(nombre);
            }
        }

        return metrica;
    }

    // Retira una métrica antigua para mantener acotado el uso de memoria.
    private void eliminarMetricaAntigua() {

        String nombreAntiguo = ordenMetricas.poll();

        if (nombreAntiguo != null) {
            metricas.remove(nombreAntiguo);
            System.out.println("Se retiró la métrica antigua: " + nombreAntiguo);
        }
    }

    // Comprueba que el nombre de la métrica no sea null ni esté vacío.
    private void validarNombre(String nombre) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la métrica no puede estar vacío.");
        }
    }

    // Devuelve un resumen de todas las métricas que continúan almacenadas.
    public String exportarResumen() {

        StringBuilder resumen = new StringBuilder();

        resumen.append("===== RESUMEN DE MÉTRICAS =====\n");

        // Se recorren las métricas para construir el resumen consolidado.
        metricas.forEach((nombre, metrica) -> {

            long cantidad = metrica.cantidad.sum();
            long latenciaTotal = metrica.latenciaTotal.sum();
            long cantidadLatencias = metrica.cantidadLatencias.sum();
            long latenciaMaxima = metrica.latenciaMaxima.get();

            // El promedio considera solamente operaciones que registraron una latencia.
            double promedio = cantidadLatencias == 0 ? 0 : (double) latenciaTotal / cantidadLatencias;

            resumen.append("Métrica: ").append(nombre).append("\n");
            resumen.append("Operaciones: ").append(cantidad).append("\n");
            resumen.append("Latencia total: ").append(latenciaTotal).append(" ms\n");
            resumen.append("Latencia promedio: ").append(promedio).append(" ms\n");
            resumen.append("Latencia máxima: ").append(latenciaMaxima).append(" ms\n");
            resumen.append("--------------------------------\n");
        });

        resumen.append("Métricas almacenadas: ").append(metricas.size()).append("\n");

        return resumen.toString();
    }

    // Devuelve cuántos nombres de métricas están almacenados actualmente.
    public int cantidadMetricas() {
        return metricas.size();
    }

    // Cada métrica guarda contadores concurrentes y valores de latencia.
    private static class Metrica {

        private final LongAdder cantidad = new LongAdder();
        private final LongAdder latenciaTotal = new LongAdder();
        private final LongAdder cantidadLatencias = new LongAdder();
        private final AtomicLong latenciaMaxima = new AtomicLong(0);
    }
}
