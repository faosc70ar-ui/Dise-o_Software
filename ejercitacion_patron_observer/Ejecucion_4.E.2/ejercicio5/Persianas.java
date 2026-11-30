package ejercicios.ejercicio5;

public class Persianas implements LuzObserver {
    @Override public void actualizar(double intensidad) {
        if (intensidad >= 70) System.out.println("Persianas: cerrar parcialmente para reducir el sol.");
        else System.out.println("Persianas: abrir para permitir el ingreso de luz.");
    }
}
