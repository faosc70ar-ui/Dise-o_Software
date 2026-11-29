package ejercicio_5;

public class Arquero implements Personaje {
    private int vida = 110;
    private int ataque = 30;
    private int defensa = 12;
    private String arma = "Arco";

    @Override
    public void mostrarInformacion() {
        System.out.println("Arquero | Vida: " + vida + " | Ataque: " + ataque
                + " | Defensa: " + defensa + " | Arma: " + arma);
    }
}
