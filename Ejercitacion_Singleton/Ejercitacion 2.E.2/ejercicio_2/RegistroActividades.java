package ejercicio_2;

import java.util.LinkedList;

public class RegistroActividades {
    private static RegistroActividades instancia;
    private LinkedList<Actividad> actividades;

    private RegistroActividades() {
        actividades = new LinkedList<>();
    }

    public static RegistroActividades getInstancia() {
        if (instancia == null) {
            instancia = new RegistroActividades();
        }
        return instancia;
    }

    public void registrarActividad(Actividad actividad) {
        if (actividad != null) {
            actividades.add(actividad);
        }
    }

    public void mostrarHistorial() {
        if (actividades.isEmpty()) {
            System.out.println("No hay actividades registradas");
            return;
        }

        for (Actividad actividad : actividades) {
            System.out.println(actividad.mostrarDatos());
        }
    }

    public void mostrarPorSector(String sectorBuscado) {
        boolean encontrado = false;

        for (Actividad actividad : actividades) {
            if (actividad.getSector().equalsIgnoreCase(sectorBuscado)) {
                System.out.println(actividad.mostrarDatos());
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No hay actividades para ese sector");
        }
    }

    public int getCantidadActividades() {
        return actividades.size();
    }
}
