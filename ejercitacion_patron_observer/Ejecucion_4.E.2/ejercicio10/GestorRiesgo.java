package ejercicios.ejercicio10;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GestorRiesgo {
    private final List<RiesgoObserver> observadores = new ArrayList<>();
    private final List<ResultadoAuditoria> auditoria = new ArrayList<>();

    public synchronized void agregarObservador(RiesgoObserver o) { observadores.add(o); }
    public synchronized void quitarObservador(RiesgoObserver o) { observadores.remove(o); }

    public void cambiarRiesgo(Cuenta cuenta, NivelRiesgo nuevoNivel) {
        NivelRiesgo anterior;
        List<RiesgoObserver> copia;
        synchronized (this) {
            anterior = cuenta.getNivelRiesgo();
            cuenta.setNivelRiesgo(nuevoNivel);
            copia = new ArrayList<>(observadores);
        }
        // Ejecución secuencial: cada observador termina antes de comenzar el siguiente.
        for (RiesgoObserver o : copia) {
            try {
                o.actualizar(cuenta, anterior, nuevoNivel);
                registrar(new ResultadoAuditoria(o.getNombre(), true, "Notificación procesada"));
            } catch (Exception e) {
                registrar(new ResultadoAuditoria(o.getNombre(), false, e.getMessage()));
            }
        }
    }

    private synchronized void registrar(ResultadoAuditoria resultado) { auditoria.add(resultado); }
    public synchronized List<ResultadoAuditoria> obtenerAuditoria() {
        return Collections.unmodifiableList(new ArrayList<>(auditoria));
    }
}
