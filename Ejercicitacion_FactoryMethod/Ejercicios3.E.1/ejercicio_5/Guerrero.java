package ejercicio_5;

public class Guerrero implements Personaje {
    private int vida = 150;
    private int ataque = 25;
    private int defensa = 20;
    private String arma = "Espada";

    @Override
    public void mostrarInformacion() {
        System.out.println("Guerrero | Vida: " + vida + " | Ataque: " + ataque
                + " | Defensa: " + defensa + " | Arma: " + arma);
    }
}
