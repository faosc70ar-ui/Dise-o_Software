package ejercicio_10;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

// Enum Singleton: evita instancias duplicadas y ofrece protección especial frente a serialización.
public enum AuditorSeguridad {

    INSTANCE;

    // El listado se mantiene privado para impedir modificaciones desde otras clases.
    private final List<EventoAuditoria> eventos = new ArrayList<>();

    // El bloqueo protege el registro y la lectura consistente de la traza.
    private final ReentrantLock bloqueo = new ReentrantLock();

    // Número secuencial que identifica el orden de cada evento registrado.
    private long siguienteId = 1;

    // Marca temporal del último evento para mantener una secuencia temporal creciente.
    private Instant ultimaMarcaTemporal = Instant.MIN;

    // Registra un evento crítico con operador, sesión, acción y detalle.
    public void registrarEvento(String idSesion, String operador, String accion, String detalle) {

        // Se validan los datos obligatorios antes de registrar el evento.
        if (idSesion == null || idSesion.isBlank()
                || operador == null || operador.isBlank()
                || accion == null || accion.isBlank()
                || detalle == null || detalle.isBlank()) {
            throw new IllegalArgumentException("Todos los datos del evento son obligatorios.");
        }

        // El bloqueo asegura que dos hilos no alteren el orden de registro.
        bloqueo.lock();

        try {

            // Se obtiene la hora actual del sistema.
            Instant marcaTemporal = Instant.now();

            // Si el reloj devuelve una hora igual o anterior, se avanza un nanosegundo.
            if (!marcaTemporal.isAfter(ultimaMarcaTemporal)) {
                marcaTemporal = ultimaMarcaTemporal.plusNanos(1);
            }

            // Se crea un evento nuevo con identificador y marca temporal.
            EventoAuditoria evento = new EventoAuditoria(
                    siguienteId,
                    idSesion,
                    operador,
                    accion,
                    detalle,
                    marcaTemporal
            );

            // Se agrega al final de la lista para conservar el orden.
            eventos.add(evento);

            // Se actualizan los datos del próximo registro.
            siguienteId++;
            ultimaMarcaTemporal = marcaTemporal;

            System.out.println("Evento de auditoría registrado. ID: " + evento.getId());

        } finally {

            // Se libera el bloqueo incluso si ocurre una excepción.
            bloqueo.unlock();
        }
    }

    // Devuelve la cantidad total de eventos almacenados.
    public int cantidadRegistros() {

        bloqueo.lock();

        try {
            return eventos.size();
        } finally {
            bloqueo.unlock();
        }
    }

    // Devuelve una copia no modificable de la traza completa.
    public List<EventoAuditoria> obtenerTrazaCompleta() {

        bloqueo.lock();

        try {

            // Se copia la lista para que el exterior no tenga acceso a la colección interna.
            List<EventoAuditoria> copia = new ArrayList<>(eventos);

            // La lista devuelta no permite agregar, eliminar ni reemplazar eventos.
            return Collections.unmodifiableList(copia);

        } finally {
            bloqueo.unlock();
        }
    }
}
