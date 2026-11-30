package observer.ejercicio10;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PerfilRiesgo {
    private String cliente;
    private String nivelRiesgo;
    private ArrayList<ObservadorRiesgo> observadores =
            new ArrayList<ObservadorRiesgo>();
    private ArrayList<RegistroAuditoria> auditoria =
            new ArrayList<RegistroAuditoria>();

    public PerfilRiesgo(String cliente, String nivelRiesgo) {
        this.cliente = cliente;
        this.nivelRiesgo = nivelRiesgo;
    }

    public synchronized void agregarObservador(ObservadorRiesgo observador) {
        observadores.add(observador);
    }

    public synchronized void cambiarRiesgo(String nuevoNivel) {
        nivelRiesgo = nuevoNivel;
        System.out.println("\nCambio de riesgo de " + cliente
                + ": " + nivelRiesgo);

        ArrayList<ObservadorRiesgo> copia =
                new ArrayList<ObservadorRiesgo>(observadores);

        for (ObservadorRiesgo observador : copia) {
            try {
                observador.procesar(cliente, nivelRiesgo);
                auditoria.add(new RegistroAuditoria(
                        observador.getNombre(), true, "Procesamiento completado"));
            } catch (Exception e) {
                auditoria.add(new RegistroAuditoria(
                        observador.getNombre(), false, e.getMessage()));
                System.out.println(observador.getNombre()
                        + " informo un error: " + e.getMessage());
            }
        }
    }

    public synchronized List<RegistroAuditoria> obtenerAuditoria() {
        return Collections.unmodifiableList(
                new ArrayList<RegistroAuditoria>(auditoria));
    }
}
