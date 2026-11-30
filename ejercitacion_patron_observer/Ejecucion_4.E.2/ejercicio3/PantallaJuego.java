package ejercicios.ejercicio3;

public class PantallaJuego implements PuntuacionObserver {
    @Override public void actualizarPuntuacion(int puntuacion) {
        System.out.println("Puntuación en pantalla: " + puntuacion);
    }
}
