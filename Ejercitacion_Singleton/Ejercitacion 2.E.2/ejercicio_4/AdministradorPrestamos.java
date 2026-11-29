package ejercicio_4;

import java.time.LocalDate;
import java.util.HashMap;

public class AdministradorPrestamos {
    private static AdministradorPrestamos instancia;
    // La clave es el identificador del ejemplar físico actualmente prestado.
    private HashMap<String, Prestamo> prestamosActivos;

    private AdministradorPrestamos() {
        prestamosActivos = new HashMap<>();
    }

    public static AdministradorPrestamos getInstancia() {
        if (instancia == null) {
            instancia = new AdministradorPrestamos();
        }
        return instancia;
    }

    public void registrarPrestamo(String idEjemplar, String socio, LocalDate fecha) {
        if (idEjemplar == null || idEjemplar.isBlank() || socio == null || socio.isBlank() || fecha == null) {
            System.out.println("Los datos del prestamo son invalidos");
            return;
        }

        if (prestamosActivos.containsKey(idEjemplar)) {
            System.out.println("El ejemplar ya se encuentra prestado");
            return;
        }

        prestamosActivos.put(idEjemplar, new Prestamo(idEjemplar, socio, fecha));
        System.out.println("Prestamo registrado correctamente");
    }

    public void registrarDevolucion(String idEjemplar) {
        if (prestamosActivos.remove(idEjemplar) != null) {
            System.out.println("Devolucion registrada. Ejemplar disponible");
        } else {
            System.out.println("No hay un prestamo activo para ese ejemplar");
        }
    }

    public void mostrarPrestamosSocio(String socio) {
        boolean encontrado = false;
        for (Prestamo prestamo : prestamosActivos.values()) {
            if (prestamo.getSocio().equalsIgnoreCase(socio)) {
                prestamo.mostrarDatos();
                encontrado = true;
            }
        }
        if (!encontrado) System.out.println("El socio no tiene prestamos activos");
    }
}
