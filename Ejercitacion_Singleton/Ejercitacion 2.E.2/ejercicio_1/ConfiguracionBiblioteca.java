package ejercicio_1;

public class ConfiguracionBiblioteca {
    private static ConfiguracionBiblioteca instancia;

    private String nombreBiblioteca;
    private int maximoLibros;
    private int plazoDevolucion;

    private ConfiguracionBiblioteca() {
        nombreBiblioteca = "Biblioteca Central";
        maximoLibros = 5;
        plazoDevolucion = 14;
    }

    public static ConfiguracionBiblioteca getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionBiblioteca();
        }
        return instancia;
    }

    public String getNombreBiblioteca() {
        return nombreBiblioteca;
    }

    public void setNombreBiblioteca(String nombreBiblioteca) {
        if (nombreBiblioteca != null && !nombreBiblioteca.isBlank()) {
            this.nombreBiblioteca = nombreBiblioteca;
        } else {
            System.out.println("El nombre de la biblioteca no puede estar vacio");
        }
    }

    public int getMaximoLibros() {
        return maximoLibros;
    }

    public void setMaximoLibros(int maximoLibros) {
        if (maximoLibros > 0) {
            this.maximoLibros = maximoLibros;
        } else {
            System.out.println("El maximo de libros debe ser mayor a cero");
        }
    }



    public int getPlazoDevolucion() {
        return plazoDevolucion;
    }

    public void setPlazoDevolucion(int plazoDevolucion) {
        if (plazoDevolucion > 0) {
            this.plazoDevolucion = plazoDevolucion;
        } else {
            System.out.println("El plazo de devolucion debe ser mayor a cero");
        }
    }
}
