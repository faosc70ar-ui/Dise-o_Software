package ejercicios.ejercicio1;

public class Main {
    public static void main(String[] args) {
        Boton boton = new Boton();
        boton.agregarObservador(new VentanaPrincipal());
        boton.agregarObservador(() -> System.out.println("Otro componente recibió el clic."));
        boton.hacerClic();
    }
}
