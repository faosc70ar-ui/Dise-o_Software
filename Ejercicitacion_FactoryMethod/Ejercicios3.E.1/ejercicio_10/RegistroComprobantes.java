package ejercicio_10;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// Registro concurrente de creadores fiscales por país.
public class RegistroComprobantes {
    private Map<String, CreadorComprobanteFiscal> creadores = new ConcurrentHashMap<>();

    public void registrar(String pais, CreadorComprobanteFiscal creador) {
        if (pais == null || pais.isBlank() || creador == null) {
            throw new IllegalArgumentException("El país y el creador son obligatorios.");
        }

        creadores.put(pais.toUpperCase(), creador);
    }

    public ComprobanteFiscal emitir(SolicitudFiscal solicitud) {
        if (solicitud == null || solicitud.getPais() == null) {
            throw new IllegalArgumentException("La solicitud y el país son obligatorios.");
        }

        CreadorComprobanteFiscal creador = creadores.get(solicitud.getPais().toUpperCase());

        if (creador == null) {
            throw new IllegalArgumentException("No hay un creador registrado para ese país.");
        }

        return creador.emitir(solicitud);
    }
}
