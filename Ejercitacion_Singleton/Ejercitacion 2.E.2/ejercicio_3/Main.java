package ejercicio_3;

public class Main {
    public static void main(String[] args) {
        Catalogo pantallaPersonal = Catalogo.getInstancia();
        Catalogo pantallaConsulta = Catalogo.getInstancia();

        pantallaPersonal.agregarLibro(new Libro("L001", "Java desde cero", "Juan Perez", 4));
        pantallaPersonal.agregarLibro(new Libro("L002", "Bases de datos", "Maria Lopez", 3));

        System.out.println("\nCatalogo desde la pantalla de consulta:");
        pantallaConsulta.mostrarCatalogo();

        System.out.println("\nBusqueda por autor:");
        pantallaConsulta.buscarPorAutor("Maria");

        pantallaPersonal.actualizarEjemplares("L001", 8);
        System.out.println("\n¿Las pantallas comparten el catalogo? "
                + (pantallaPersonal == pantallaConsulta));
    }
}
