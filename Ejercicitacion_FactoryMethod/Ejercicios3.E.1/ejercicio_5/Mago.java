package ejercicio_5;

public class Mago implements Personaje {
    private int vida = 80;
    private int ataque = 40;
    private int defensa = 8;
    private String arma = "Bastón mágico";

    @Override
    public void mostrarInformacion() {
        System.out.println("Mago | Vida: " + vida + " | Ataque: " + ataque
                + " | Defensa: " + defensa + " | Arma: " + arma);
    }
}
