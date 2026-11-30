package ejercicios.ejercicio3;

public class RegistroRecords implements PuntuacionObserver {
    private int mejorPuntuacion;
    @Override public void actualizarPuntuacion(int puntuacion) {
        if (puntuacion > mejorPuntuacion) mejorPuntuacion = puntuacion;
        System.out.println("Récord actual: " + mejorPuntuacion);
    }
}
