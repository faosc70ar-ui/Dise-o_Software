package ejercicios.ejercicio2;

public class TextoEstado implements RedObserver {
    @Override public void actualizar(EstadoRed estado) {
        System.out.println("Barra de estado: " + estado);
    }
}
