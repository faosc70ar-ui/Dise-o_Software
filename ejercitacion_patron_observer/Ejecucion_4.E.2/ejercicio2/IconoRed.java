package ejercicios.ejercicio2;

public class IconoRed implements RedObserver {
    @Override public void actualizar(EstadoRed estado) {
        System.out.println("Icono de red: " + estado);
    }
}
