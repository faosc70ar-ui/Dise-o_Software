package observer.ejercicio03;

import java.util.ArrayList;

public class SistemaEmpleados {
    private ArrayList<ObservadorAuditoria> observadores =
            new ArrayList<ObservadorAuditoria>();

    public void agregarAuditor(ObservadorAuditoria observador) {
        observadores.add(observador);
    }

    public void quitarAuditor(ObservadorAuditoria observador) {
        observadores.remove(observador);
    }

    public void modificarEmpleado(String nombre, String nuevoPuesto) {
        System.out.println("Empleado actualizado: " + nombre);
        String mensaje = "Se modifico el puesto de " + nombre
                + ". Nuevo puesto: " + nuevoPuesto;

        for (ObservadorAuditoria observador : observadores) {
            observador.registrar(mensaje);
        }
    }
}
