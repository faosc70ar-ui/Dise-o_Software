package ejercicio_4;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        AdministradorPrestamos mostrador1 = AdministradorPrestamos.getInstancia();
        AdministradorPrestamos mostrador2 = AdministradorPrestamos.getInstancia();

        mostrador1.registrarPrestamo("EJ-100", "Axel", LocalDate.now());
        // El segundo mostrador consulta el mismo estado y no puede prestar otra vez el ejemplar.
        mostrador2.registrarPrestamo("EJ-100", "Martin", LocalDate.now());

        System.out.println("\nPrestamos de Axel:");
        mostrador2.mostrarPrestamosSocio("Axel");

        mostrador2.registrarDevolucion("EJ-100");
        mostrador1.registrarPrestamo("EJ-100", "Martin", LocalDate.now());

        System.out.println("\n¿Ambos mostradores usan el mismo administrador? " + (mostrador1 == mostrador2));
    }
}
