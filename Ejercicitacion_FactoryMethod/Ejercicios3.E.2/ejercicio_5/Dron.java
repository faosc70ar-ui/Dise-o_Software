package ejercicio_5;
public class Dron implements Enemigo {
 public String nombre(){return "Dron de combate";} public int salud(){return 80;}
 public int danio(){return 25;} public double velocidad(){return 6.0;}
 public String tactica(){return "Sobrevuela y realiza ataques rápidos";} public void atacar(){System.out.println("Dispara desde el aire.");}
}
