package ejercicio_1;

public class Main {
    public static void main(String[] args) {
        // Simulamos dos modulos diferentes de la biblioteca.
        ConfiguracionBiblioteca moduloPrestamos = ConfiguracionBiblioteca.getInstancia();
        ConfiguracionBiblioteca moduloConsultas = ConfiguracionBiblioteca.getInstancia();

        System.out.println("¿Usan el mismo objeto? " + (moduloPrestamos == moduloConsultas));

        // Un cambio realizado desde prestamos se ve desde consultas.
        moduloPrestamos.setNombreBiblioteca("Biblioteca Municipal");
        moduloPrestamos.setMaximoLibros(7);
        moduloPrestamos.setPlazoDevolucion(21);

        System.out.println("\nDatos vistos desde el modulo de consultas:");
        System.out.println("Biblioteca: " + moduloConsultas.getNombreBiblioteca());
        System.out.println("Maximo de libros: " + moduloConsultas.getMaximoLibros());
        System.out.println("Plazo: " + moduloConsultas.getPlazoDevolucion() + " dias");
    }
}
