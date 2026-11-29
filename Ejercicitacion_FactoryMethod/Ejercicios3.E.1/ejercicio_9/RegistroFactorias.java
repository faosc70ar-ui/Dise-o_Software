package ejercicio_9;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// Permite registrar y consultar creadores durante la ejecución.
public class RegistroFactorias {
    private Map<String, CreadorConectorIoT> factorias = new ConcurrentHashMap<>();

    public void registrar(String protocolo, CreadorConectorIoT creador) {
        if (protocolo == null || protocolo.isBlank() || creador == null) {
            throw new IllegalArgumentException("El protocolo y el creador son obligatorios.");
        }

        factorias.put(protocolo.toUpperCase(), creador);
    }

    public ConectorIoT iniciarConector(String protocolo, ConfiguracionIoT configuracion) {
        if (protocolo == null || protocolo.isBlank()) {
            throw new IllegalArgumentException("Debe indicar un protocolo.");
        }

        CreadorConectorIoT creador = factorias.get(protocolo.toUpperCase());

        if (creador == null) {
            throw new IllegalArgumentException("No hay una factoría registrada para " + protocolo);
        }

        try {
            return creador.iniciarConector(configuracion);
        } catch (RuntimeException e) {
            throw new IllegalStateException("No se pudo iniciar " + protocolo + ": " + e.getMessage(), e);
        }
    }
}
