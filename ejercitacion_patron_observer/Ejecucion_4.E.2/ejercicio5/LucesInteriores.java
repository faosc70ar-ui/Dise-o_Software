package ejercicios.ejercicio5;

public class LucesInteriores implements LuzObserver {
    @Override public void actualizar(double intensidad) {
        if (intensidad >= 70) System.out.println("Luces interiores: atenuar iluminación.");
        else System.out.println("Luces interiores: aumentar iluminación.");
    }
}
