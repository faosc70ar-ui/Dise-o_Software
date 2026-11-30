package observer.ejercicio08;

public class Estadisticas implements ObservadorTarea {
    @Override
    public void actualizar(String nombreTarea, String nuevoEstado) {
        System.out.println("Estadisticas: se registro el estado "
                + nuevoEstado + " para '" + nombreTarea + "'");
    }
}
